(ns learner.foundations
  "Executable examples for the introduction, chapters 1-5 and interludes 1-3."
  (:require [learner.lab :refer [lab fmt linspace points sq sum avg pct]]
            [clojure.string :as str]))

(def pie 3.14)
(defn area-of-circle [r] (* pie r r))
(defn area-of-rectangle [width] (fn [height] (* width height)))
(defn double-result-of-f [f] (fn [z] (* 2 (f z))))
(defn add3 [x] (+ x 3))
(defn silly-abs [x] (let [negative? (< x 0)] (cond negative? (- x) :else x)))
(defn remainder [x y]
  {:pre [(nat-int? x) (pos-int? y)]}
  (loop [x x] (if (< x y) x (recur (- x y)))))
(defn add [n m]
  {:pre [(nat-int? n) (nat-int? m)]}
  (loop [n n m m] (if (zero? m) n (recur (inc n) (dec m)))))

;; A directional dual number is a scalar leaf, including inside a tensor.
(defrecord Dual [v d])
(defn scalar? [x] (or (number? x) (instance? Dual x)))
(defn value [a] (if (instance? Dual a) (:v a) a))
(defn tangent [a] (if (instance? Dual a) (:d a) 0))
(defn- lift [a b val deriv]
  (if (or (instance? Dual a) (instance? Dual b)) (->Dual val deriv) val))
(defn- s+ [a b] (lift a b (+ (value a) (value b)) (+ (tangent a) (tangent b))))
(defn- s* [a b]
  (lift a b (* (value a) (value b))
        (+ (* (tangent a) (value b)) (* (value a) (tangent b)))))
(defn- sroot [x]
  (let [r (Math/sqrt (double (value x)))]
    (if (instance? Dual x) (->Dual r (/ (tangent x) (* 2 r))) r)))

(defn shape "Shape of a nonempty rectangular tensor. Scalars have shape []." [t]
  (cond
    (scalar? t) []
    (and (sequential? t) (seq t))
    (let [s (shape (first t))]
      (when-not (every? #(= s (shape %)) (rest t))
        (throw (ex-info "Tensor rows differ in shape" {:tensor t})))
      (into [(count t)] s))
    :else (throw (ex-info "Expected scalar or non-empty tensor" {:input t}))))
(defn tensor? [t]
  (try (shape t) true (catch clojure.lang.ExceptionInfo _ false)))
(defn tlen [t] (count t))
(defn tref [t i] (nth t i))
(defn rank "The first branch suffices for a known tensor." [t]
  (loop [t t acc 0]
    (cond (scalar? t) acc
          (and (sequential? t) (seq t)) (recur (tref t 0) (inc acc))
          :else (throw (ex-info "Invalid leaf" {:value t})))))
(defn ext1 [f r]
  (fn [x]
    (letfn [(go [x d]
              (cond (= d r) (f x)
                    (> d r) (mapv #(go % (dec d)) x)
                    :else (throw (ex-info "Argument rank too low" {:need r :rank d}))))]
      (go x (count (shape x))))))
(defn ext2 "Extend two argument slots to leading batch axes." [f r s]
  (fn [a b]
    (letfn [(go [x y dx dy]
              (cond
                (or (neg? dx) (neg? dy)) (throw (ex-info "Argument rank too low" {}))
                (= 0 dx dy) (f x y)
                (> dx dy) (mapv #(go % y (dec dx) dy) x)
                (< dx dy) (mapv #(go x % dx (dec dy)) y)
                (= (count x) (count y)) (mapv #(go %1 %2 (dec dx) (dec dy)) x y)
                :else (throw (ex-info "Incompatible batch axes" {:x x :y y}))))]
      (go a b (- (count (shape a)) r) (- (count (shape b)) s)))))
(def plus (ext2 s+ 0 0))
(def times (ext2 s* 0 0))
(def minus (ext2 (fn [a b] (s+ a (s* -1 b))) 0 0))
(def sqr (ext1 #(s* % %) 0))
(def sqrt (ext1 sroot 0))
(def sum-last (ext1 #(reduce s+ %) 1))
(defn dot [a b] (sum-last (times a b)))

(def line-xs [2.0 1.0 4.0 3.0])
(def line-ys [1.8 1.2 4.2 3.3])
(def quad-xs [-1.0 0.0 1.0 2.0 3.0])
(def quad-ys [2.55 2.1 4.35 10.2 18.25])
(def plane-xs [[1.0 2.05] [1.0 3.0] [2.0 2.0] [2.0 3.91] [3.0 6.13] [4.0 8.09]])
(def plane-ys [13.99 15.99 18.0 22.4 30.2 37.94])
(defn line [x] (fn [[w b]] (plus (times w x) b)))
(defn quad [x] (fn [[a b c]] (plus (plus (times a (sqr x)) (times b x)) c)))
(defn plane [x] (fn [[w b]] (plus (dot x w) b)))
(defn l2-loss [target]
  (fn [xs ys]
    (let [predict (target xs)]
      (fn [theta] (sum-last (sqr (minus ys (predict theta))))))))
(def line-loss ((l2-loss line) line-xs line-ys))
(def quad-loss ((l2-loss quad) quad-xs quad-ys))
(def plane-loss ((l2-loss plane) plane-xs plane-ys))

;; Parameters may be *heterogeneous* trees (e.g. [[wx wy] b]).
(defn- tree [f x]
  (letfn [(walk [v path]
            (if (scalar? v) (f v path)
                (mapv (fn [a i] (walk a (conj path i))) v (range))))]
    (walk x [])))
(defn gradient "Forward AD. Seed one coordinate per evaluation of the scalar objective." [f theta]
  (tree (fn [_ path]
          (let [result (f (tree (fn [v p] (->Dual v (if (= p path) 1 0))) theta))]
            (when-not (scalar? result) (throw (ex-info "Expected a scalar objective" {})))
            (tangent result))) theta))
(defn revise [f n theta]
  {:pre [(nat-int? n)]}
  (loop [n n t theta] (if (zero? n) t (recur (dec n) (f t)))))
(def ^:dynamic *alpha* 0.01)
(def ^:dynamic *revs* 1000)
(defmacro with-hypers [bindings & body]
  (list* 'clojure.core/binding (vec (mapcat identity bindings)) body))

;; For repeated fits derive the quadratic gradient G*t+g from dual evaluations
;; at zero and each unit vector. Restricted to these three known objectives.
(defn- affine-gradient [loss zero-theta]
  (let [g (gradient loss zero-theta)
        flat #(vec (flatten %))
        base (flat g)
        paths (flat (tree (fn [_ path] (pr-str path)) zero-theta))
        cols (mapv (fn [p]
                     (let [e (tree (fn [_ path] (if (= p (pr-str path)) 1.0 0.0)) zero-theta)]
                       (mapv - (flat (gradient loss e)) base))) paths)
        rows (apply mapv vector cols)]
    (fn [theta]
      (let [t (flat theta)
            gs (mapv (fn [b row] (reduce + b (map * t row))) base rows)
            shaped (if (vector? (first theta)) [(subvec gs 0 2) (peek gs)] gs)]
        shaped))))
(def ^:private fast-grad
  {line-loss (delay (affine-gradient line-loss [0.0 0.0]))
   quad-loss (delay (affine-gradient quad-loss [0.0 0.0 0.0]))
   plane-loss (delay (affine-gradient plane-loss [[0.0 0.0] 0.0]))})
(defn update-step [loss alpha]
  (let [grad (if-let [fast (get fast-grad loss)] @fast #(gradient loss %))]
    (fn [theta]
      (let [gs (grad theta)]
        (tree (fn [v p] (- v (* alpha (get-in gs p)))) theta)))))
(defn gradient-descent
  ([loss init] (gradient-descent loss init *alpha* *revs*))
  ([loss init alpha revs] (revise (update-step loss alpha) revs init)))

;; Small constructors keep each live example focused on one calculation.
(defn- result [graphic metrics & derivation]
  (assoc graphic :metrics metrics :steps (vec derivation)))
(defn- table [header rows] {:table (into [header] rows)})
(defn- bars [labels rows] {:legend labels :bars (vec rows)})
(defn- plot [x y & curves] {:axes [x y] :lines (vec curves)})
(defn- grid [cells mark]
  {:cells cells :legend ["其余" "选中"]
   :grid (mapv (fn [i row] (mapv #(if (mark i %) 1 0) (range (count row)))) (range) cells)})
(defn- show [v]
  (if (sequential? v) (str "[" (str/join " " (map show v)) "]") (fmt v)))
(defn- yes [b] (if b "是" "否"))
(defn- zipped [& xs] (apply mapv vector xs))
(defn- indices [x] (range (count x)))
(defn- xy [xs ys] (vec (sort-by first (zipped xs ys))))
(defn- line-plot [theta]
  (plot "x" "y" ["观测" (xy line-xs line-ys)]
        ["模型" (points [0 4.5] #((line %) theta))]))
(def ^:private w-slider ["斜率 w" -1.0 3.0 0.05 1.0])
(def ^:private b-slider ["截距 b" -3.0 3.0 0.05 0.0])
(def ^:private w0 (assoc w-slider 4 0.0))
(def ^:private line-params [w-slider b-slider])
(def ^:private start-params [w0 b-slider])
(def ^:private rate ["学习率 α" 0.0 0.029 0.001 0.01])
(def ^:private budget ["迭代次数" 0 2000 10 1000])
(defn- sample-rows [xs ys f] (mapv (fn [i x y] (f i x y)) (range) xs ys))

(def ^:private r-slide ["半径 r" 0.0 15.0 0.1 8.4])
(def ^:private add-slides [["n" 0 20 1 7] ["m" 0 7 1 2]])
(defn- wrap-inc [n v] (nth (iterate #(str "(inc " % ")") (str v)) n))
(def ^:private intro
  {:sections [[1 "名字与前缀表达式"] [9 "函数值和闭包"] [14 "高阶函数与代换"]
              [19 "条件分支和局部名"] [28 "反复做减法"] [37 "找到基础情形"]
              [43 "递归调用外的包装器"] [50 "展开, 返回与终止"]]
   :models
   [(lab 7 "先平方, 再乘圆周率" "拖动半径, 沿着最内层括号开始读." [r-slide]
         (fn [[r]]
           (result (table ["表达式" "求值"] [["r" r] ["(* r r)" (sq r)] ["(* pie (* r r))" (area-of-circle r)]])
                   [["半径" r] ["面积" (area-of-circle r)]]
                   ["内层" (str (fmt r) " × " (fmt r) " = " (fmt (sq r)))]
                   ["外层" (str "pie 取 " pie ", 面积为 " (fmt (area-of-circle r)) ".")])))
    (lab 10 "同一个函数, 不同半径" "把 r 翻倍试试. 近似圆周率造成的面积差会怎样变化?" [r-slide]
         (fn [[r]]
           (let [err #(* (- Math/PI pie) (sq %))]
             (result (plot "半径" "面积差" ["误差" (points (linspace 0 15 41) err)] ["当前" [[r (err r)]]])
                     [["3.14 × r²" (area-of-circle r)] ["π × r²" (* Math/PI r r)] ["差" (err r)]]
                     ["定义" "area-of-circle 每次都只接收 r, pie 在函数外已有定义."]
                     ["误差" (str "(π - 3.14) × r² = " (fmt (err r)) ". 半径加倍使差值扩大为四倍.")]))))
    (lab 13 "矩形怎样记住宽度" "固定宽度, 把同一个闭包用在三种高度上."
         [["宽度" 1 9 1 3] ["高度" 1 9 1 4]]
         (fn [[w h]]
           (let [area (area-of-rectangle w)]
             (result (table ["宽度" "高度" "面积"] (for [k (range (dec h) (+ h 2))] [w k (area k)]))
                     [["保存的宽度" w] ["当前面积" (area h)]]
                     ["第一次调用" (str "(area-of-rectangle " w ") 得到等待高度的函数.")]
                     ["第二次调用" (str "闭包把保存的 " w " 与 " h " 相乘, 得到 " (area h) ".")]))))
    (lab 17 "把结果翻倍还是把输入翻倍?" "用同一个 add3, 交换两步的顺序."
         [["输入 z" -6 12 1 4]]
         (fn [[z]]
           (let [a ((double-result-of-f add3) z) b (add3 (* 2 z))]
             (result (bars ["中间值" "最终值"] [["先加" (add3 z) a] ["先乘" (* 2 z) b]])
                     [["2f(z)" a] ["f(2z)" b] ["相差" (- a b)]]
                     ["传函数" "double-result-of-f 接收 add3, 返回一个接收 z 的函数."]
                     ["传数值" (str "2 × (" z " + 3) = " a ". 另一条路径只加了一次 3.")]))))
    (lab 18 "逐步做 β 代换" "滑动步号, 留意每个形参被谁替换."
         [["输入 z" -5 10 1 4] ["步号" 0 4 1 2]]
         (fn [[z i]]
           (let [states [(str "((double-result-of-f add3) " z ")") (str "(* 2 (add3 " z "))")
                         (str "(* 2 (+ 3 " z "))") (str "(* 2 " (add3 z) ")") (str (* 2 (add3 z)))]]
             (result (table ["步" "等价表达式"] (map-indexed vector (take (inc i) states)))
                     [["已走" i] ["待走" (- 4 i)]]
                     ["当前式子" (states i)] ["下一步" (get states (inc i) "结果已经是数值.")]))))
    (lab 23 "cond 只走第一个成功的分支" "试试 3.14, 4 和大于 4 的输入. 空过的分支不会求值."
         [["测试值" 3.0 5.0 0.01 3.14]]
         (fn [[x]]
           (let [i (cond (= x 4.0) 0 (< x 4) 1 :else 2) vals [28 33 17]]
             (result (table ["谓词" "状态" "候选"]
                            (map-indexed (fn [k p] [p (cond (< k i) "失败" (= k i) "命中" :else "跳过") (vals k)])
                                         ["(= x 4.0)" "(< x 4)" ":else"]))
                     [["执行测试" (inc i)] ["返回" (vals i)]]
                     ["按序判断" (str "第 " (inc i) " 个子句首先成立.")]
                     ["停止" (str "整个表达式取值 " (vals i) ", 后面的子句不会改写它.")]))))
    (lab 26 "用 let 命名一次判断" "把 x 从负数拖过零, 两个分支在何处衔接?"
         [["x" -10 10 1 -4]]
         (fn [[x]]
           (result (plot "x" "|x|" ["绝对值" (points [-10 0 10] silly-abs)] ["输入" [[x (silly-abs x)]]])
                   [["x 为负数" (yes (neg? x))] ["绝对值" (silly-abs x)]]
                   ["局部名" (str "negative? 在 let 内绑定为 " (neg? x) ".")]
                   ["选择" (if (neg? x) (str "返回 0 - (" x ").") "零和正数都直接返回 x.")])))
    (lab 33 "余数是一串减法的终点" "换一个除数, 找到第一个比它小的非负值."
         [["被除数" 0 30 1 13] ["除数" 1 10 1 4]]
         (fn [[x y]]
           (let [q (quot x y) r (remainder x y)]
             (result (plot "减法次数" "剩余" ["余量" (points (range (inc q)) #(- x (* % y)))]
                           ["除数" [[0 y] [(max 1 q) y]]])
                     [["减法次数" q] ["余数" r]]
                     ["每次减去同一数" (str x " - " y " × " q " = " r)]
                     ["停止条件" (str "0 ≤ " r " < " y ", 再减一次就会越过零.")]))))
    (lab 37 "为什么基础测试要用小于?" "让两个参数相等, 观察用 ≤ 提前停止的后果."
         [["x" 0 15 1 4] ["y" 1 8 1 4]]
         (fn [[x y]]
           (let [r (remainder x y) bad (if (and (pos? x) (zero? r)) y r)]
             (result (table ["测试" "余数" "小于 y?"] [["x < y" r (yes (< r y))] ["x ≤ y" bad (yes (< bad y))]])
                     [["正确余数" r] ["过早停止的差" (- bad r)]]
                     ["边界" "当剩余值恰好是除数时, 还能再减一次."]
                     ["检验" (str "余数只能落在 0 到 " (dec y) " 之间.")]))))
    (lab 41 "加法只需一个基础测试" "观察 n + 0 和 0 + n 递归深度的区别." [["n" 0 12 1 7]]
         (fn [[n]]
           (result (table ["调用" "递归次数" "结果"] [["(add n 0)" 0 (add n 0)] ["(add 0 n)" n (add 0 n)]])
                   [["n + 0" (add n 0)] ["0 + n" (add 0 n)]]
                   ["基础值" "当第二个参数为零, 返回第一个参数即可."]
                   ["交换参数" (str "和保持不变, 但第二种调用需递减 " n " 次.")])))
    (lab 46 "拆出最后一个单位" "先把 m 写成 k + 1, 再移动括号." [(first add-slides) ["m" 1 8 1 2]]
         (fn [[n m]]
           (let [k (dec m)]
             (result (table ["等值式" "值"] [["n + (k + 1)" (add n m)] ["(n + k) + 1" (inc (add n k))]])
                     [["k" k] ["内部和" (add n k)] ["外层增一" (inc (add n k))]]
                     ["缩小" (str "k = m - 1 = " k ".")]
                     ["补回" "对子问题的返回值使用 inc, 恢复拆走的一个单位."]))))
    (lab 52 "追踪 add 的去程和回程" "读左列的递归深度, 再从底部开始读返回值." add-slides
         (fn [[n m]]
           (result (table ["深度" "尚待求值" "返回值"]
                          (for [i (range (inc m))] [i (wrap-inc i (str "(add " n " " (- m i) ")")) (add n (- m i))]))
                   [["最深层" m] ["结果" (add n m)]]
                   ["去程" (str "每次递归保留一个 inc, 共 " m " 个.")]
                   ["回程" (str "从基础值 " n " 开始, 一层一层应用 inc. 实现用累加器避免堆栈增长.")])))
    (lab 55 "检查递归能否停止" "允许步长为零, 只展开有限步以安全观察停滞."
         [["起点" 1 20 1 13] ["每步减去" 0 6 1 4]]
         (fn [[n d]]
           (let [states (take 8 (iterate #(if (< % d) % (- % d)) n))]
             (result (table ["步" "值" "达到基础条件?"] (map-indexed (fn [i x] [i x (yes (< x d))]) states))
                     [["每步严格缩小" (yes (pos? d))] ["到达步数" (if (pos? d) (quot n d) "无法到达")]]
                     ["度量" "用非负整数作度量, 每次递归都要使它变小."]
                     ["判定" (if (zero? d) "减零后还是原问题, 递归不会停止." "到达基础情形后, 表格保留终值.")]))))]})

(def ^:private line-chapter
  {:sections [[1 "斜率, 原点和截距"] [9 "先接收输入的函数"] [17 "从观测到预测"]
              [24 "把未知量装进 θ"] [29 "从目测到学习"]]
   :models
   [(lab 6 "一条穿过原点的线" "改变 w, 观察两个横坐标相差 1 的点."
         [w-slider ["位置 x" -3 2 1 1]]
         (fn [[w x]]
           (let [f #(* w %)]
             (result (plot "x" "y" ["直线" (points [-3 3] f)] ["取样" (points [x (inc x)] f)])
                     [["原点高度" (f 0)] ["当前高度" (f x)] ["高度差" (- (f (inc x)) (f x))]]
                     ["原点" "x = 0 时, 无论 w 怎么选都有 wx = 0."]
                     ["斜率" (str "横坐标增加 1, 纵坐标增加 " (fmt w) ".")]))))
    (lab 8 "平移只改变截距" "固定 w 改 b, 对照两条直线的纵向距离."
         [w-slider (assoc b-slider 4 1.0)]
         (fn [[w b]]
           (result (plot "x" "y" ["过原点" (points [-2 3] #(* w %))]
                         ["平移后" (points [-2 3] #((line %) [w b]))] ["截距" [[0 b]]])
                   [["斜率" w] ["截距" b] ["纵向距离" (abs b)]]
                   ["代入零" (str "f(0) = " (fmt b) ".")]
                   ["相减" "在任意 x, (wx + b) - wx = b. b = 0 时两线重合."])))
    (lab 11 "消去只用一次的局部名" "比较引入 y 和直接返回表达式的两种写法."
         [["x" 0 10 1 8] ["w" -4 6 1 4] ["b" -6 9 1 6]]
         (fn [[x w b]]
           (let [a (let [y (+ (* w x) b)] y) b2 ((line x) [w b])]
             (result (table ["版本" "值"] [["let 绑定 y" a] ["内联" b2]])
                     [["wx" (* w x)] ["y" b2] ["结果相等" (yes (= a b2))]]
                     ["绑定" (str "y 临时指代 " a ".")]
                     ["内联" "直接返回同一个加法表达式, 不改变运算顺序."]))))
    (lab 14 "固定输入后还可以改参数" "把 x 交给 line, 重复调用返回的函数."
         [["x" -2 10 1 8] ["w" -3 7 1 4] ["b" -6 9 1 6]]
         (fn [[x w b]]
           (let [target (line x)]
             (result (table ["固定 x" "w" "b" "输出"] (for [u [(dec w) w (inc w)]] [x u b (target [u b])]))
                     [["输入" x] ["乘积" (* w x)] ["结果" (target [w b])]]
                     ["外层" (str "(line " x ") 保存了输入值.")]
                     ["内层" (str "参数 [" w " " b "] 给出 " (* w x) " + " b " = " (target [w b]) ".")]))))
    (lab 17 "同一个下标, 同一个样本" "选择一行. 作图时按 x 排序, 取样时仍沿用原来的次序."
         [["样本下标" 0 3 1 0]]
         (fn [[i]]
           (result (plot "x" "y" ["观测" (xy line-xs line-ys)] ["选择" [[(line-xs i) (line-ys i)]]])
                   [["下标" i] ["x" (line-xs i)] ["y" (line-ys i)]]
                   ["对齐" (str "xs = " (show line-xs) ", ys = " (show line-ys) ".")]
                   ["读取" (str "下标 " i " 在两个向量中取出 " (show [(line-xs i) (line-ys i)]) ".")])))
    (lab 21 "用眼睛拟合四个点" "微调斜率与截距, 试着让最大偏差小一些." line-params
         (fn [t]
           (let [r (minus line-ys ((line line-xs) t))]
             (result (line-plot t)
                     [["最大绝对偏差" (apply max (map abs r))] ["平均绝对偏差" (avg (map abs r))]]
                     ["算预测" (str "模型在四个输入给出 " (show ((line line-xs) t)) ".")]
                     ["看偏差" (str "观测减预测依次为 " (show r) ".")]))))
    (lab 22 "预测一个未观测的位置" "将 x 移出 [1, 4], 区分插值与外推."
         [["待预测 x" 0.0 6.0 0.01 3.79] w-slider b-slider]
         (fn [[x w b]]
           (let [f #((line %) [w b])]
             (result (plot "x" "y" ["模型" (points [0 6] f)] ["观测" (xy line-xs line-ys)] ["预测" [[x (f x)]]])
                     [["x" x] ["预测" (f x)] ["位置" (cond (some #{x} line-xs) "训练输入" (<= 1 x 4) "区间内" :else "外推")]]
                     ["计算" (str (fmt w) " × " (fmt x) " + " (fmt b) " = " (fmt (f x)))]
                     ["解释" "模型能在观测区间外求值, 那里的准确度还需要新数据检验."]))))
    (lab 25 "参数顺序不能互换" "交换 θ 的两个槽位. 试试 x = 1 这个特殊点."
         [w-slider b-slider ["x" -2 5 1 2]]
         (fn [[w b x]]
           (let [f (line x)]
             (result (table ["参数" "乘 x" "常数" "输出"] [["[w b]" w b (f [w b])] ["[b w]" b w (f [b w])]])
                     [["正常" (f [w b])] ["交换后" (f [b w])] ["差" (* (- w b) (dec x))]]
                     ["约定" "下标 0 存斜率, 下标 1 存截距."]
                     ["相减" "两种顺序之差为 (w - b)(x - 1). 当 x = 1 时, 输出不能区分两者."]))))
    (lab 28 "按槽位展开 line" "逐行核算 θ 中的两个数怎样参与预测."
         [["x" 0.0 10.0 0.1 7.3] w-slider b-slider]
         (fn [[x w b]]
           (result (table ["表达式" "值"] [["θ" (show [w b])] ["(* (θ 0) x)" (* x w)] ["(+ ... (θ 1))" ((line x) [w b])]])
                   [["斜率贡献" (* w x)] ["截距贡献" b] ["预测" ((line x) [w b])]]
                   ["列表" (str "读出 θ₀ = " (fmt w) ", θ₁ = " (fmt b) ".")]
                   ["求和" (str "预测为 " (fmt ((line x) [w b])) ".")])))
    (lab 32 "从数据直接解出一条线" "补充实验. 只移动最后一项观测, 查看最小二乘解的变化."
         [["末项增量" -2.0 2.0 0.1 0.0]]
         (fn [[delta]]
           (let [ys (update line-ys 3 + delta) mx (avg line-xs) my (avg ys)
                 dx (minus line-xs mx) dy (minus ys my)
                 w (/ (dot dx dy) (dot dx dx)) b (- my (* w mx))]
             (result (plot "x" "y" ["观测" (xy line-xs ys)] ["最小二乘" (points [0 4.5] #((line %) [w b]))])
                     [["w" w] ["b" b] ["平方和" (((l2-loss line) line-xs ys) [w b])]]
                     ["中心化" (str "x 和 y 各减去均值 " (fmt mx) ", " (fmt my) ".")]
                     ["闭式解" (str "w = Σ dx·dy / Σ dx² = " (fmt (dot dx dy)) " / " (fmt (dot dx dx)) ", b = ȳ - w x̄.")]))))]})


(def ^:private matrix [[7 6 2 5] [3 8 6 9] [9 4 8 5]])
(def ^:private cube [[[5] [6] [8]] [[7] [9] [5]]])
(defn- nest [x depth] (nth (iterate vector x) depth))
(defn- path-down [x] (take (inc (rank x)) (iterate first x)))
(defn- above [i j] (fn [r c] (and (= r i) (= c j))))
(def ^:private tensors
  {:sections [[1 "从自然数到标量"] [10 "向量, 矩阵与整齐的行"] [18 "沿嵌套层次取元素"]
              [24 "递归地计算秩"] [30 "形状与每一轴的长度"] [37 "从内向外构建形状"]
              [43 "累加器与尾递归"]]
   :models
   [(lab 9 "数的类别有交集" "逐个检查自然数, 负数, 小数和 π. 观察零属于哪几类."
         [["样本编号" 0 5 1 2]]
         (fn [[i]]
           (let [xs [5 0 -5 7.18 -13.713 Math/PI] x (xs i)]
             (result (table ["选择" "数值" "自然数" "实数" "标量"]
                            (map-indexed (fn [j v] [(if (= i j) "当前" "") v (yes (nat-int? v)) (yes (number? v)) (yes (scalar? v))]) xs))
                     [["当前值" x] ["自然数" (yes (nat-int? x))] ["标量" (yes (scalar? x))]]
                     ["分类" "这里的自然数包含 0. 负整数和非整数不在其中."]
                     ["统一视角" "表中的每个数都可以单独用作一个标量."]))))
    (lab 12 "一个数和一个元素" "在 8, [8] 和原书两组向量间切换."
         [["样本编号" 0 3 1 1]]
         (fn [[i]]
           (let [xs [8 [8] [5.0 7.18 Math/PI] line-xs] x (xs i)]
             (result (table ["对象" "最外层长度" "秩"] (for [t xs] [(show t) (if (scalar? t) "无" (tlen t)) (rank t)]))
                     [["选择" (show x)] ["形状" (show (shape x))] ["标量" (yes (scalar? x))]]
                     ["括号" "方括号会新增一个轴, 哪怕其中只有一个值."]
                     ["取元素" (if (scalar? x) "已到标量, 不再取元素." (str "首项为 " (fmt (first x)) "."))]))))
    (lab 14 "矩阵的元素是一整行" "先选外层下标, 再沿该行选择一个标量."
         [["行 i" 0 2 1 1] ["列 j" 0 3 1 2]]
         (fn [[i j]]
           (let [row (tref matrix i) x (tref row j)]
             (result (grid matrix (above i j))
                     [["矩阵长度" (tlen matrix)] ["行长度" (tlen row)] ["值" x]]
                     ["第一层" (str "(tref t " i ") = " (show row))]
                     ["第二层" (str "行内下标 " j " 对应 " x ".")]))))
    (lab 16 "差一个元素还是矩阵吗?" "缩短或延长中间一行, 看哪种长度能通过形状检查."
         [["中间行长度" 1 6 1 4]]
         (fn [[n]]
           (let [t (assoc matrix 1 (vec (take n (concat (matrix 1) [1 2]))))]
             (result (table ["行" "元素" "子形状"] (map-indexed (fn [i row] [i (show row) (show (shape row))]) t))
                     [["张量" (yes (tensor? t))] ["整体形状" (if (tensor? t) (show (shape t)) "未定义")]]
                     ["一致性" (str "三行分别有 " (show (mapv count t)) " 个元素.")]
                     ["检查" "必须先确认所有子形状一致, 才能拿第一行的形状代表其余各行."]))))
    (lab 19 "增加层数但不增加数值" "每次只在外面加一对方括号."
         [["嵌套次数" 0 7 1 4]]
         (fn [[n]]
           (let [x (nest 8 n)]
             (result (table ["值" "秩" "形状"] (for [t (take (inc n) (iterate vector 8))] [(show t) (rank t) (show (shape t))]))
                     [["秩" (rank x)] ["标量个数" (reduce * 1 (shape x))]]
                     ["加轴" "每次加一个长度为 1 的轴."]
                     ["数值个数" "所有轴长相乘仍为 1. 秩和标量总数是两件事."]))))
    (lab 20 "三次取值到达标量" "先换块, 再换行. 最后一个下标为什么没有滑块?"
         [["块 i" 0 1 1 1] ["行 j" 0 2 1 1]]
         (fn [[i j]]
           (let [t [[[5] [6] [7]] [[8] [9] [0]]] x (get-in t [i j 0])]
             (result (table ["下标路径" "当前值" "秩"]
                            (for [p [[] [i] [i j] [i j 0]] :let [v (get-in t p)]] [(show p) (show v) (rank v)]))
                     [["形状" (show (shape t))] ["值" x]]
                     ["定位" (str "前两个下标得到 " (show [x]) ".")]
                     ["最后一轴" "长度只有 1, 唯一合法的下标是 0."]))))
    (lab 26 "求秩时尚未执行的 inc" "控制递归深度, 在每一层核对已经走过和剩余的层数."
         [["下探深度" 0 3 1 2]]
         (fn [[n]]
           (let [t [[[8] [9]] [[4] [7]]] sub (nth (path-down t) n)]
             (result (table ["深度" "剩余对象" "待执行 inc"] (map-indexed (fn [i v] [i (show v) i]) (take (inc n) (path-down t))))
                     [["已下探" n] ["剩余秩" (rank sub)] ["总秩" (+ n (rank sub))]]
                     ["递归式" "遇到标量返回 0, 否则对首个元素的秩加 1."]
                     ["当前" (str (wrap-inc n (str "(rank " (show sub) ")")) " = " (rank t))]))))
    (lab 28 "何时只看第一个元素就足够" "第二行列数相同, 但可以让其中每个数多包一层."
         [["额外层数" 0 2 1 0]]
         (fn [[n]]
           (let [t [[8 9] (mapv #(nest % n) [4 7])]]
             (result (table ["行" "值" "形状"] (map-indexed (fn [i v] [i (show v) (show (shape v))]) t))
                     [["仅首条路径长度" (rank t)] ["合法张量" (yes (tensor? t))]]
                     ["沿首项走" "首行始终是二元向量, 沿首项走两步就到标量."]
                     ["前提" (if (tensor? t) "子形状相同, 这时可以只看首项." "两行秩不同, 整体不能用一个形状描述.")]))))
    (lab 30 "矩阵的形状有顺序" "交换行列, 对比形状和总数."
         [["转置 0/1" 0 1 1 0]]
         (fn [[flip]]
           (let [m [[5.2 6.3 8.0] [6.9 7.1 0.5]] x (if (zero? flip) m (apply mapv vector m))]
             (result (grid x (fn [i _] (zero? i)))
                     [["形状" (show (shape x))] ["标量总数" (reduce * (shape x))]]
                     ["先外层" (str "外层长度是 " (count x) ", 高亮第一行.")]
                     ["再内层" (str "每一行都含有 " (count (first x)) " 个数.")]))))
    (lab 31 "从外到内读轴长" "选中一条轴, 看它所对应的容器."
         [["轴编号" 0 2 1 1]]
         (fn [[i]]
           (let [s (shape cube) x (nth (path-down cube) i)]
             (result (bars ["长度"] (map-indexed (fn [j d] [(str "轴 " j (when (= i j) " *")) d]) s))
                     [["整个形状" (show s)] ["当前长度" (s i)]]
                     ["到达" (str "取首项 " i " 次后得到 " (show x) ".")]
                     ["计数" (str "当前对象有 " (count x) " 个直接元素.")]))))
    (lab 35 "标量的形状是空向量" "改变数值, 检查形状是否随之改变."
         [["标量" -10 15 1 9]]
         (fn [[v]]
           (result (table ["输入" "形状" "形状的长度"] (for [t [v [v] [[v]]]] [(show t) (show (shape t)) (count (shape t))]))
                   [["标量的秩" (rank v)] ["形状" (show (shape v))]]
                   ["基础情形" "没有下一层容器, 也就没有需要记录的轴长."]
                   ["空与零" "[] 的长度是 0. [0] 则表示有一个长度为 0 的轴, 两者不同."])))
    (lab 41 "用 cons 从里向外重建形状" "从标量的空形状开始, 一次把一个轴长放到最前面."
         [["返回层数" 0 3 1 3]]
         (fn [[n]]
           (let [dims (reverse (shape cube)) stages (vec (reductions #(vec (cons %2 %1)) [] dims))]
             (result (table ["步" "前置长度" "形状"] (mapv vector (range) (cons "起点" dims) (take (inc n) stages)))
                     [["当前" (show (stages n))] ["还需返回" (- 3 n)]]
                     ["返回次序" "内层先返回, 依次得到长度 1, 3, 2."]
                     ["构造" (str "已构造 " (show (stages n)) ", 完整结果为 " (show (shape cube)) ".")]))))
    (lab 42 "形状的长度与乘积" "改变每一轴的长度, 观察秩与存储量."
         [["块" 1 5 1 2] ["行" 1 6 1 3] ["列" 1 6 1 1]]
         (fn [s]
           (result (table ["轴" "长度" "累计标量数"] (zipped (range) s (reductions * s)))
                   [["形状" (show s)] ["秩" (count s)] ["标量总数" (reduce * s)]]
                   ["长度" "形状记录几个数就有几条轴."]
                   ["乘积" (str (str/join " × " s) " = " (reduce * s) ".")])))
    (lab 44 "累加器带着答案向下走" "让初始累加器不为零, 查看循环不变量."
         [["初始计数" 0 5 1 0]]
         (fn [[k]]
           (result (table ["已累计" "尚余秩" "和"]
                          (map-indexed (fn [i t] [(+ i k) (rank t) (+ k i (rank t))]) (path-down cube)))
                   [["初值" k] ["终值" (+ k (rank cube))]]
                   ["不变量" "每下探一层, 剩余秩减 1, 累加器增 1."]
                   ["终止" (str "到达标量时剩余秩为 0, 最终计数是初值加 " (rank cube) ".")])))
    (lab 50 "把深递归改写为 loop/recur" "提高嵌套层数, 实际构造单分支张量并计算它的秩."
         [["嵌套深度" 0 10000 100 1000]]
         (fn [[n]]
           (let [r (rank (nest 8 n))]
             (result (bars ["待执行的外层加法数"] [["直接递归" n] ["累加器" 0]])
                     [["实测秩" r] ["进入首项次数" n]]
                     ["直接递归" (str "到达基础情形前, 会有 " n " 个尚待执行的 inc.")]
                     ["Clojure" "loop/recur 在跳回循环头之前完成 inc. 这里统计待做的加法, 没有执行深层非尾递归."]))))]})

(defn- binary-grid [anchor name hint a b f op]
  (lab anchor name hint [["行" 0 1 1 0] ["列" 0 2 1 1]]
       (fn [[i j]]
         (let [out (f a b) path [i j] read-at #(case (rank %) 0 % 1 (% j) (get-in % path))]
           (result (grid out (above i j))
                   [["左值" (read-at a)] ["右值" (read-at b)] ["结果" (read-at out)]]
                   ["对齐" (str (show a) " " op " " (show b) ", 输出形状 " (show (shape out)) ".")]
                   ["选中位置" (str (read-at a) " " op " " (read-at b) " = " (read-at out) ".")])))))
(def ^:private extension
  {:sections [[1 "由单个数到逐位置运算"] [11 "在不同的秩之间扩展"] [16 "开平方与扩展的终点"]
              [22 "求和为什么会降秩"] [28 "让一条线同时预测一批数据"]]
   :models
   [(lab 7 "单元素向量相加" "观察外层方括号是否消失." [["左值" 0 9 1 2] ["右值" 0 9 1 7]]
         (fn [[a b]]
           (let [out (plus [a] [b])]
             (result (table ["层次" "左" "右" "结果"] [["标量" a b (+ a b)] ["向量" (show [a]) (show [b]) (show out)]])
                     [["向量和" (show out)] ["输出秩" (rank out)]]
                     ["进入向量" (str "唯一的一对标量相加得到 " (+ a b) ".")]
                     ["重组" "把标量重新放回相同位置, 所以结果仍是一个向量."]))))
    (lab 9 "对应下标相加" "只修改右向量中间一项, 核对变化传播到哪里."
         [["右侧中项" -5 5 1 0]]
         (fn [[v]]
           (let [a [5 6 7] b [2 v 1] c (plus a b)]
             (result (table ["下标" "左" "右" "和"] (zipped (range) a b c))
                     [["和" (show c)] ["变化位置" 1]]
                     ["配对" "同秩同形时, 每一对相同下标独立运算."]
                     ["局部性" (str "只有中项变成 6 + " v " = " (c 1) ".")]))))
    (binary-grid 10 "矩阵相加的两层配对" "先配对两行, 再比较同一列的标量." [[4 6 7] [1 2 2]] [[2 0 1] [6 3 1]] plus "+")
    (lab 13 "让标量遍历向量" "更改同一个偏移量, 核对所有元素的变化是否相同."
         [["标量" -5 8 1 4]]
         (fn [[x]]
           (let [v [3 6 5] y (plus x v)]
             (result (bars ["原值" "加后"] (zipped ["0" "1" "2"] v y))
                     [["标量" x] ["结果" (show y)]]
                     ["扩展" (str "右侧秩更高, 对每一项使用相同的 " x ".")]
                     ["反查" (str "输出减输入得到 " (show (minus y v)) ".")]))))
    (binary-grid 14 "把一个向量加到每一行" "保持列号不变换行, 观察左值是否变化." [6 9 1] [[4 3 8] [7 4 7]] plus "+")
    (binary-grid 15 "矩阵逐元素乘标量" "点击不同位置, 检查乘积. 这里没有沿行列求和." [[4 6 5] [6 9 7]] 3 times "×")
    (lab 17 "逐项开平方" "调整中间的被开方数, 比较前后形状."
         [["中间值" 0 36 1 16]]
         (fn [[v]]
           (let [t [9 v 25] out (sqrt t)]
             (result (table ["输入" "非负平方根" "再平方"] (zipped t out (sqr out)))
                     [["结果" (show out)] ["形状" (show (shape out))]]
                     ["下降" "sqrt 的基础运算接收标量, 因此分别处理三个数."]
                     ["验证" (str "结果再平方为 " (show (sqr out)) ".")]))))
    (lab 19 "先拆行, 再开方" "用高亮行定位正在运算的子张量."
         [["选择行" 0 1 1 0]]
         (fn [[i]]
           (let [m [[49 81 16] [64 25 36]] y (sqrt m)]
             (result (grid y (fn [r _] (= r i)))
                     [["原行" (show (m i))] ["新行" (show (y i))]]
                     ["按行分解" (str "第 " i " 行进入 sqrt, 还需要下降一层.")]
                     ["重组" (str "六次标量运算后, 仍保持形状 " (show (shape y)) ".")]))))
    (lab 21 "哪个实参先下降?" "给右侧向量增加零到三个外层轴, 观察左侧向量被复用几次."
         [["额外轴数" 0 3 1 1]]
         (fn [[n]]
           (let [a [1 2] b (nth (iterate #(vector % %) [3 4]) n) c (plus a b)]
             (result (table ["对象" "秩" "形状"] (for [[label t] [["左" a] ["右" b] ["和" c]]] [label (rank t) (show (shape t))]))
                     [["左侧使用次数" (bit-shift-left 1 n)] ["标量加法数" (reduce * (shape c))]]
                     ["不同秩" (str "先沿右侧下降 " n " 层, 每层有两个分支.")]
                     ["相同秩" "到达向量时再配对, 每条路径得到 [4 6]."]))))
    (lab 22 "求和的基本输入是向量" "改变中项, 看长度为 3 的向量怎样变成一个数."
         [["中项" -20 20 1 12]]
         (fn [[x]]
           (let [t [10 x 14]]
             (result (bars ["贡献"] (zipped ["首项" "中项" "末项"] t))
                     [["输入秩" (rank t)] ["和" (sum-last t)] ["输出秩" (rank (sum-last t))]]
                     ["停止层" "求和在一阶张量上直接执行."]
                     ["折叠" (str "10 + " x " + 14 = " (sum-last t))]))))
    (lab 24 "从末项向前累加" "按下标逆序取值, 查看累加器第一次包含哪一项."
         [["已处理数" 0 3 1 2]]
         (fn [[n]]
           (let [t [10 12 14] acc (vec (reductions + 0 (reverse t)))]
             (result (table ["步骤" "读入下标" "累加器"] (zipped (range) ["起点" 2 1 0] (take (inc n) acc)))
                     [["当前值" (acc n)] ["待加项" (- 3 n)]]
                     ["起点" "从 0 开始, 第一个访问的下标是长度减 1."]
                     ["进度" (if (= n 3) "所有项都已加入." (str "接下来加 " (t (- 2 n)) "."))]))))
    (lab 26 "每次只消去最后一轴" "重复应用 sum-last, 从三阶张量一直算到标量."
         [["求和次数" 1 3 1 1]]
         (fn [[n]]
           (let [t [[[1 2] [3 4]] [[5 6] [7 8]]] states (vec (take (inc n) (iterate sum-last t))) out (states n)]
             (result (table ["步" "形状" "值"] (map-indexed (fn [i a] [i (show (shape a)) (show a)]) states))
                     [["剩余秩" (rank out)] ["结果" (show out)]]
                     ["首次求和" "[1 2] 变成 3, [3 4] 变成 7, 另两行同理."]
                     ["继续" (str "本次消去 " n " 条轴. 每次只合并最内层的元素.")]))))
    (lab 31 "一次应用 line, 四个预测" "在乘法和加法两列之间追踪同一条样本."
         [["w" -5 8 1 4] ["b" -8 9 1 6]]
         (fn [[w b]]
           (let [xs [2 7 5 11] y ((line xs) [w b])]
             (result (table ["x" "wx" "wx + b"] (zipped xs (times w xs) y))
                     [["预测" (show y)] ["输出形状" (show (shape y))]]
                     ["先乘" (str "把 w 乘到所有 x 上得到 " (show (times w xs)) ".")]
                     ["再加" "对每项加同一个 b. 组合函数继承了两个基础函数的扩展能力."]))))]})


(defn- residual [t] (minus line-ys ((line line-xs) t)))
(defn- loss-at [w] (line-loss [w 0.0]))
(defn- d-at [w] (first (gradient line-loss [w 0.0])))
(defn- diffq [f w h] (/ (- (f (+ w h)) (f w)) h))
(defn- loss-curve [lo hi & markers]
  (apply plot "斜率 w" "损失" ["L(w,0)" (points (linspace lo hi 61) loss-at)] markers))
(def ^:private probe ["探测步长 h" 0.0001 0.02 0.0001 0.0099])
(def ^:private w1 ["当前位置 w" 0.0 2.0 0.0001 0.6263])
(def ^:private approximation
  {:sections [[1 "从初始猜测开始"] [9 "把一组残差归约为标量"] [16 "泛化平方损失"]
              [23 "逐层应用得到目标函数"] [30 "探测参数的变化率"] [35 "学习率与过冲"]
              [42 "更新后重新估计"]]
   :models
   [(lab 6 "零参数对应哪条线?" "先只移动截距, 再只移动斜率, 检查初始化如何影响预测." start-params
         (fn [t]
           (let [y ((line line-xs) t)]
             (result (line-plot t)
                     [["参数" (show t)] ["四个预测" (show y)]]
                     ["起点" "[0 0] 让斜率和截距同时为零, 直线与横轴重合."]
                     ["当前" (str "训练点上最大的绝对偏差为 " (fmt (apply max (map abs (residual t)))) ".")]))))
    (lab 13 "逐点计算带符号残差" "调整参数直到一些残差变号, 正残差表示低估." start-params
         (fn [t]
           (let [r (residual t)]
             (result (table ["x" "观测" "预测" "残差"] (zipped line-xs line-ys ((line line-xs) t) r))
                     [["低估" (count (filter pos? r))] ["高估" (count (filter neg? r))] ["带符号和" (sum r)]]
                     ["相减" "在同一个样本位置上, 用观测值减去预测."]
                     ["结果" (str "得到 " (show r) ", 还有 " (count r) " 个分量.")]))))
    (lab 14 "总和为零也可能错得很远" "同时放大一对方向相反的偏差, 观察哪一个指标会变化."
         [["成对偏差" 0 9 1 4] ["中间偏差" -3 3 1 0]]
         (fn [[a b]]
           (let [r [a -3 b (- a) 3]]
             (result (bars ["残差" "平方"] (zipped ["1" "2" "3" "4" "5"] r (sqr r)))
                     [["带符号和" (sum r)] ["平方和" (sum (sqr r))]]
                     ["抵消" (str "首项和第四项相消, 第二项和末项相消, 只留下 " b ".")]
                     ["平方" (str "平方和 = 2 × " a "² + 18 + (" b ")², 每项非负.")]))))
    (lab 16 "把四个平方加在一起" "观察最大残差对总损失的贡献, 注意这里没有除以样本数." line-params
         (fn [t]
           (let [r (residual t) q (sqr r) total (sum-last q)]
             (result (table ["x" "残差" "平方" "占比"] (zipped line-xs r q (map #(pct (/ % total)) q)))
                     [["平方和" total] ["均方" (avg q)] ["最大占比" (pct (/ (apply max q) total))]]
                     ["逐点" (str "对残差逐项平方得到 " (show q) ".")]
                     ["归约" (str "求和得到 " (fmt (line-loss t)) ", 均方再除以 4.")]))))
    (lab 19 "把目标模型作为参数传入" "补充实验. 用同一损失函数比较常量预测和线性预测." line-params
         (fn [[w b]]
           (let [constant (fn [xs] (fn [[c]] (mapv (constantly c) xs)))
                 constant-loss ((l2-loss constant) line-xs line-ys)
                 a (constant-loss [b]) z (line-loss [w b])]
             (result (bars ["损失"] [["常量 b" a] ["直线 wx+b" z]])
                     [["常量模型" a] ["直线模型" z] ["减少量" (- a z)]]
                     ["抽象" "传入不同的预测函数, 得到两种计算预测的方式."]
                     ["共用" "两者都按观测减预测, 再平方求和. 当 w = 0 时两种模型相同."]))))
    (lab 22 "预测不变, 只改观测" "补充实验. 移动一个观测, 看损失里只有哪一项改变."
         [["样本下标" 0 3 1 0] ["观测增量" -2.0 2.0 0.1 0.5]]
         (fn [[i delta]]
           (let [ys (update line-ys i + delta) t [1.0 0.0] y ((line line-xs) t)
                 a (line-loss t) b (((l2-loss line) line-xs ys) t)]
             (result (bars ["原平方" "新平方"] (zipped ["0" "1" "2" "3"] (sqr (minus line-ys y)) (sqr (minus ys y))))
                     [["原损失" a] ["新损失" b] ["差值" (- b a)]]
                     ["固定参数" "θ = [1 0], 模型和输入均不变, 四个预测保持原样."]
                     ["替换数据" (str "下标 " i " 的观测改为 " (fmt (ys i)) ", 其他三项在前后相减时抵消.")]))))
    (lab 26 "模型, 数据, 参数分三次传入" "逐次增加样本, 留意最后一层函数只接收 θ."
         [["前几个样本" 1 4 1 4] w0 b-slider]
         (fn [[n w b]]
           (let [expectant (l2-loss line) xs (subvec line-xs 0 n) ys (subvec line-ys 0 n)
                 objective (expectant xs ys) t [w b]]
             (result (table ["传入" "得到"] [["line" "等待数据的函数"] [(str (show xs) ", " (show ys)) "等待 θ 的函数"] [(show t) (objective t)]])
                     [["样本数" n] ["损失" (objective t)]]
                     ["固定模型" "l2-loss 接收 line, 产生一个等待 xs 和 ys 的函数."]
                     ["固定数据" (str "传入前 " n " 个点, 之后给不同 θ 即可反复计算标量损失.")]))))
    (lab 29 "核算起点的 33.21" "沿数据集的原始顺序查看累积平方和."
         [["已计入样本" 1 4 1 4]]
         (fn [[n]]
           (let [q (sqr (residual [0.0 0.0])) acc (vec (reductions + q))]
             (result (table ["观测" "平方" "累计"] (take n (zipped line-ys q acc)))
                     [["当前和" (acc (dec n))] ["完整损失" (line-loss [0 0])]]
                     ["零预测" "每项残差就是该位置的观测值."]
                     ["进度" (str "前 " n " 项贡献了 " (pct (/ (acc (dec n)) (peek acc))) ".")]))))
    (lab 31 "沿 w 试探一小步" "先固定 b = 0, 用两个端点的真实损失计算变化量." [probe]
         (fn [[h]]
           (let [a (loss-at 0.0) b (loss-at h)]
             (result (table ["位置" "预测" "损失"] [[0 (show ((line line-xs) [0 0])) a] [h (show ((line line-xs) [h 0])) b]])
                     [["初始" a] ["探测" b] ["ΔL" (- b a)]]
                     ["只改一个槽位" (str "临时把 θ 改成 " (show [h 0]) ".")]
                     ["展开" (str "ΔL = 30h² - 63h = " (fmt (- b a)) ".")]))))
    (lab 33 "固定增量要走多少次?" "保持每一步都相同, 查看第一次越过最低点的时刻."
         [probe ["步数" 0 150 1 50]]
         (fn [[h n]]
           (let [w (* h n)]
             (result (loss-curve 0 (max 2 w) ["当前" [[w (loss-at w)]]] ["最低点" [[1.05 (loss-at 1.05)]]])
                     [["w" w] ["损失" (loss-at w)] ["到达或越过所需步数" (long (Math/ceil (/ 1.05 h)))]]
                     ["固定步幅" (str n " × " (fmt h) " = " (fmt w) ".")]
                     ["局限" "即使已经越过最低点, 固定正增量仍会继续向右走."]))))
    (lab 34 "为什么商约等于 -62.63?" "切换步长, 比较先取两位小数与保留全部精度的结果." [probe]
         (fn [[h]]
           (let [delta (- (loss-at h) (loss-at 0)) rounded (/ (Math/round (* 100.0 delta)) 100.0)]
             (result (table ["路径" "ΔL" "ΔL/h"] [["先舍入" rounded (/ rounded h)] ["保留精度" delta (/ delta h)]])
                     [["先舍入的商" (/ rounded h)] ["完整差商" (/ delta h)] ["相差" (abs (/ (- delta rounded) h))]]
                     ["重现近似" (str "把损失差取两位小数得到 " (fmt rounded) ", 再除以 " (fmt h) ".")]
                     ["误差放大" "先舍入引入的误差也会除以 h. h 很小时, 提前舍入会丢掉重要信息."]))))
    (lab 37 "跨过最低点一定更糟吗?" "用书中的近似变化率, 试试 α = 0.02 和 0.04."
         [["学习率 α" 0.0 0.06 0.001 0.04]]
         (fn [[a]]
           (let [w (* a 62.63)]
             (result (loss-curve 0 4 ["起点" [[0 (loss-at 0)]]] ["更新后" [[w (loss-at w)]]])
                     [["新 w" w] ["越过最低点" (yes (> w 1.05))] ["损失下降" (yes (< (loss-at w) (loss-at 0)))]]
                     ["方向" (str "从 0 出发, 向右移动 " (fmt w) ".")]
                     ["距离" "最低点在 1.05. 超过它仍可能更接近, 超过 2.10 后损失才会比起点更大."]))))
    (lab 39 "负变化率怎样变成正位移" "改变学习率, 跟踪乘法和减法的符号." [rate]
         (fn [[a]]
           (let [change (* a -62.63)]
             (result (table ["量" "数值"] [["近似变化率" -62.63] ["α × 变化率" change] ["0 - α × 变化率" (- change)]])
                     [["α" a] ["更新量" (- change)] ["更新后损失" (loss-at (- change))]]
                     ["缩放" (str (fmt a) " × (-62.63) = " (fmt change) ".")]
                     ["相减" "从原参数减去这个带符号的量. 当学习率为正时, 本次更新朝右."]))))
    (lab 41 "探测点不能充当起点" "用完整差商算一次更新, 比较把 h 错加进去的结果." [probe rate]
         (fn [[h a]]
           (let [g (diffq loss-at 0 h) w (* (- a) g)]
             (result (table ["路径" "起始" "更新后" "损失"] [["原参数" 0 w (loss-at w)] ["误用探测点" h (+ h w) (loss-at (+ h w))]])
                     [["差商" g] ["正确位置" w] ["偏移" h]]
                     ["暂存" "用 0 和 h 估计起点的变化率, 这一步没有提交参数更新."]
                     ["应用" (str "丢弃探测位置, 从 0 减去 α × " (fmt g) ".")]))))
    (lab 42 "一次修正让哪些点受益" "沿用书中两位小数的变化率, 把更新前后的误差拆到样本." [w1]
         (fn [[w]]
           (let [a (loss-at 0) b (loss-at w)]
             (result (bars ["初始平方" "修正后平方"] (zipped ["x=2" "x=1" "x=4" "x=3"] (sqr line-ys) (sqr (residual [w 0]))))
                     [["新损失" b] ["下降量" (- a b)] ["相对下降" (pct (/ (- a b) a))]]
                     ["预测" (str "修正后的四个预测为 " (show ((line line-xs) [w 0])) ".")]
                     ["汇总" (str "从 " (fmt a) " 变为 " (fmt b) ".")]))))
    (lab 44 "在新位置重新测量" "比较重复旧步长和重新计算差商, 尤其观察最低点右侧." [w1 probe]
         (fn [[w h]]
           (let [g (diffq loss-at w h) fresh (- w (* 0.01 g)) stale (+ w 0.6263)]
             (result (table ["策略" "位置" "损失"] [["当前" w (loss-at w)] ["沿用旧步" stale (loss-at stale)] ["重估" fresh (loss-at fresh)]])
                     [["当前差商" g] ["重估后 w" fresh] ["沿用旧步后 w" stale]]
                     ["重算" (str "以 " (fmt w) " 为起点, 第二个探测位置为 " (fmt (+ w h)) ".")]
                     ["方向" "如果变化率已经转正, 继续向右会使损失上升."]))))
    (lab 46 "当 h 缩小十倍" "比较多种探测距离, 将前向差商与解析极限对齐." [w1]
         (fn [[w]]
           (let [g (d-at w) hs [0.1 0.01 0.001 0.0001 0.00001]]
             (result (table ["h" "前向差商" "与极限之差"]
                            (for [h hs :let [q (diffq loss-at w h)]] [h q (- q g)]))
                     [["w" w] ["极限" g]]
                     ["展开" "把 L(w) = 30w² - 63w + 33.21 代入, 差商为 60w - 63 + 30h."]
                     ["取极限" (str "h 趋于零时, 剩下 60w - 63 = " (fmt g) ".")]))))]})


(defn- fit-line [a n] (gradient-descent line-loss [0.0 0.0] a n))
(defn- line-history [a n] (vec (take (inc n) (iterate (update-step line-loss a) [0.0 0.0]))))
(defn- checkpoints [n] (distinct (concat (range 0 n (max 1 (quot n 60))) [n])))
(defn- tangent-line [w]
  (let [g (d-at w)]
    (points [(- w 0.45) (+ w 0.45)] #(+ (loss-at w) (* g (- % w))))))
(def ^:private descent
  {:sections [[1 "把损失画成一条曲线"] [9 "切线给出局部方向"] [15 "用自动微分求梯度"]
              [22 "反复修正和逐项映射"] [29 "让两个参数一起学习"] [35 "迭代次数和收敛"]
              [38 "把更新规则推广到任意长度"] [46 "初始参数与当前参数"]]
   :models
   [(lab 6 "五个权重, 五次求值" "固定 b 比较五个权重, 再换一个截距观察整列损失."
         [b-slider]
         (fn [[b]]
           (let [rows (points [-1 0 1 2 3] #(line-loss [% b])) [w y] (apply min-key second rows)]
             (result (table ["w" "L(w,b)"] rows)
                     [["固定截距" b] ["五点最优 w" w] ["对应损失" y]]
                     ["换坐标轴" "横轴现在是待学习的 w, 纵轴是四个样本合计的损失."]
                     ["离散取样" "五个权重中的最佳值只是粗略定位. 真正的最低点可能在它们之间."]))))
    (lab 8 "从损失曲线读最低点" "移动 w, 检查损失与最低值的差随距离怎样变化." [w0]
         (fn [[w]]
           (result (loss-curve -1 3 ["当前" [[w (loss-at w)]]] ["底部" [[1.05 (loss-at 1.05)]]])
                   [["当前位置" w] ["当前损失" (loss-at w)] ["超出最低值" (- (loss-at w) (loss-at 1.05))]]
                   ["配方" "固定 b = 0 后, L = 30(w - 1.05)² + 0.135."]
                   ["检查" (str "30 × (" (fmt w) " - 1.05)² = " (fmt (* 30 (sq (- w 1.05)))) ".")])))
    (lab 11 "在曲线上移动切线" "观察切线何时水平, 以及下降方向何时反转." [w0]
         (fn [[w]]
           (let [g (d-at w)]
             (result (loss-curve -1.5 3.5 ["切线" (tangent-line w)] ["切点" [[w (loss-at w)]]])
                     [["损失" (loss-at w)] ["切线斜率" g] ["下降方向" (cond (< (abs g) 1.0e-10) "驻点" (neg? g) "向右" :else "向左")]]
                     ["切点" (str "在 (" (fmt w) ", " (fmt (loss-at w)) ") 处求导.")]
                     ["局部近似" (str "w 变化 δ 时, 损失的一阶变化约为 " (fmt g) " × δ.")]))))
    (lab 13 "两个位置, 两条切线" "对照本章图中的 0.6623 与上一章计算出的 0.6263."
         [(assoc w1 4 0.6623)]
         (fn [[w]]
           (result (loss-curve -0.5 2.5 ["零点切线" (tangent-line 0)] ["新切线" (tangent-line w)])
                   [["起点导数" (d-at 0)] ["新导数" (d-at w)] ["导数变化" (- (d-at w) (d-at 0))]]
                   ["比较" (str "当前位置比 0.6263 多 " (fmt (- w 0.6263)) ". 两个读数分别代入计算.")]
                   ["曲率" "L 对 w 的二阶导数是 60, 因而切线斜率每向右移动 1 就增加 60."])))
    (lab 17 "平方函数在 27 的梯度" "改变输入, 看乘法法则怎样把两个相同的导数贡献合起来."
         [["输入 u" -30 30 1 27]]
         (fn [[u]]
           (let [g (gradient (fn [[x]] (sqr x)) [u])]
             (result (table ["来源" "表达式" "贡献"] [["左因子" "1 × u" u] ["右因子" "u × 1" u] ["合计" "2u" (first g)]])
                     [["平方" (sqr u)] ["梯度向量" (show g)]]
                     ["播种" "令输入值携带方向导数 1, 把 u² 作为两个 u 的乘积来计算."]
                     ["乘法法则" (str "1 × " u " + " u " × 1 = " (first g) ".")]))))
    (lab 20 "把两项偏导拆到每个样本" "逐行加总, 与前向自动微分返回的梯度比较." start-params
         (fn [t]
           (let [r (residual t) gb (times -2 r) gw (times gb line-xs) g (gradient line-loss t)]
             (result (table ["x" "残差 r" "-2xr" "-2r"] (zipped line-xs r gw gb))
                     [["∂L/∂w" (sum gw)] ["∂L/∂b" (sum gb)] ["自动微分" (show g)]]
                     ["链式法则" "r = y - wx - b. 对 r² 求导得到 2r, 再分别乘 -x 和 -1."]
                     ["聚合" (str "列和给出 " (show [(sum gw) (sum gb)]) ", 参数顺序与 θ 相同.")]))))
    (lab 21 "三种方式核对梯度" "减小 h, 对比单侧差分与中心差分." [w0 probe]
         (fn [[w h]]
           (let [left (diffq loss-at w (- h)) right (diffq loss-at w h) g (d-at w) mid (/ (+ left right) 2)]
             (result (table ["方法" "估计" "误差"] [["前向" right (- right g)] ["后向" left (- left g)] ["中心" mid (- mid g)]])
                     [["自动微分" g] ["中心差分" mid]]
                     ["取对称点" "在 w 左右相同的距离上测量, 再将两个差商平均."]
                     ["为何吻合" "这个二次目标的两侧误差恰为 ±30h, 平均后只剩浮点误差. 一般函数没有此保证."]))))
    (lab 24 "revise 执行多少次" "把次数拉到零, 验证基础情形直接返回初值."
         [["修正次数" 0 8 1 5] ["初值" 0 10 1 1]]
         (fn [[n x]]
           (let [f #(- % 3)]
             (result (table ["剩余" "当前值"] (zipped (range n -1 -1) (iterate f x)))
                     [["调用数" n] ["返回" (revise f n x)]]
                     ["迭代" "每轮用 f 的返回值覆盖当前值, 次数减 1."]
                     ["结果" (str x " - " n " × 3 = " (revise f n x) ".")]))))
    (lab 27 "map 同时读取两个列表" "改动第二个列表中的一项, 观察哪个输出会变化."
         [["位置" 0 2 1 1] ["增量" -4 4 1 0]]
         (fn [[i d]]
           (let [a [12 17 32] b (update [8 3 11] i + d) c (mapv + a b)]
             (result (table ["下标" "列表 A" "列表 B" "和"] (zipped (range) a b c))
                     [["结果" (show c)] ["选中项" (c i)]]
                     ["同位配对" (str "第 " i " 项是 " (a i) " + " (b i) ".")]
                     ["返回序列" "对每对成员独立调用 +. 此处两个输入等长, 输出长度与它们相同."]))))
    (lab 28 "五次修正三元参数" "改变每次减去的数, 核对逐步展开和直接计算的结果."
         [["修正次数" 0 8 1 5] ["每次减去" -3 6 1 3]]
         (fn [[n d]]
           (let [init [1 2 3] f #(mapv (fn [x] (- x d)) %)]
             (result (table ["步号" "参数"] (zipped (range (inc n)) (map show (iterate f init))))
                     [["最终" (show (revise f n init))] ["每项累计减去" (* n d)]]
                     ["每一轮" (str "让每个成员都减去 " d ".")]
                     ["合并" (str "直接计算得到 " (show (minus init (* n d))) ".")]))))
    (lab 32 "同步更新 w 与 b" "两项梯度都在旧参数处计算. 试着设置非零起点."
         [w0 b-slider rate]
         (fn [[w b a]]
           (let [t [w b] g (gradient line-loss t) out ((update-step line-loss a) t)]
             (result (table ["参数" "原值" "梯度" "αg" "新值"] (zipped ["w" "b"] t g (times a g) out))
                     [["新参数" (show out)] ["旧损失" (line-loss t)] ["新损失" (line-loss out)]]
                     ["先求梯度" (str "在 " (show t) " 一次性确定两个分量 " (show g) ".")]
                     ["再更新" "按 θ 新 = θ 旧 - αg 同时更新两个槽位, 避免混用新旧参数."]))))
    (lab 34 "用梯度下降拟合整条线" "从零出发, 把迭代次数从 0 推到 1000."
         [rate budget]
         (fn [[a n]]
           (let [[w b :as t] (fit-line a n)]
             (result (line-plot t)
                     [["w" w] ["b" b] ["最终损失" (line-loss t)] ["距最优损失" (max 0 (- (line-loss t) 0.135))]]
                     ["重复" (str "每次使用最新梯度, α = " (fmt a) ", 共 " n " 步.")]
                     ["对照" "解析解为 [1.05 0]. 有限次迭代通常留下很小的非零截距."]))))
    (lab 36 "迭代预算都花在哪里" "纵轴用对数显示超出最优值的损失. 观察快速下降后还有多少进展."
         [rate ["迭代次数" 10 1500 10 500]]
         (fn [[a n]]
           (let [ts (line-history a n) gap #(- (line-loss (ts %)) 0.135)]
             (result (plot "步数" "log10 额外损失" ["超出最优" (points (checkpoints n) #(Math/log10 (max 1.0e-15 (gap %))))])
                     [["第 1 步损失" (line-loss (ts 1))] ["最终损失" (line-loss (ts n))] ["最终梯度" (show (gradient line-loss (ts n)))]]
                     ["计算" "先减去理论最低损失 0.135, 再取常用对数. 小于 10⁻¹⁵ 的值统一按该下限画图."]
                     ["阅读" "纵轴下降一格代表额外损失缩小十倍. 越接近最低点, 直接观察总损失越难发现进步."]))))
    (lab 41 "让同一条规则接受任意个参数" "补充实验. 对参数平方和执行一次梯度下降."
         [["参数个数" 1 8 1 3] ["学习率" 0.0 1.0 0.05 0.1]]
         (fn [[n a]]
           (let [t (vec (range 1 (inc n))) obj #(sum-last (sqr %)) g (gradient obj t)
                 out (mapv (fn [p d] (- p (* a d))) t g)]
             (result (table ["位置" "p" "梯度" "新 p"] (zipped (range) t g out))
                     [["维数" n] ["原损失" (obj t)] ["新损失" (obj out)]]
                     ["按位更新" "目标是各参数平方和, 每个位置的梯度恰好为对应值的两倍."]
                     ["验证" (str "所有参数都乘了 1 - 2α = " (fmt (- 1 (* 2 a))) ".")]))))
    (lab 46 "优化器只接收目标与初值" "切换初始斜率和截距, 对比相同预算后的结果."
         [w-slider b-slider ["步数" 0 500 5 50]]
         (fn [[w b n]]
           (let [t [w b] z (fit-line 0.01 n) y (gradient-descent line-loss t 0.01 n)]
             (result (table ["起点" "最终参数" "损失"] [["[0 0]" (show z) (line-loss z)] [(show t) (show y) (line-loss y)]])
                     [["固定 α" 0.01] ["步数" n] ["最终参数差" (show (minus y z))]]
                     ["接口" "数据和模型已由 line-loss 保存, 优化器只需知道怎样求它的梯度."]
                     ["比较" "两次训练使用不同初值. 预算足够时, 这个严格凸目标会收敛到同一解."]))))
    (lab 49 "区分初始 θ 与当前 Θ" "如果每轮都按起始点求梯度, 会走到哪里?"
         [["步数" 1 10 1 3] rate]
         (fn [[n a]]
           (let [init [0 0] g (gradient line-loss init) stale (minus init (times (* n a) g)) fresh (fit-line a n)]
             (result (table ["策略" "参数" "损失"] [["固定初始梯度" (show stale) (line-loss stale)] ["使用当前梯度" (show fresh) (line-loss fresh)]])
                     [["初始梯度" (show g)] ["当前梯度" (show (gradient line-loss fresh))]]
                     ["初值的作用" "初始 θ 只给 revise 提供第一次输入."]
                     ["循环内" "每次接收新 Θ, 再由这个位置决定下一次更新. 两种路径在第一步相同."]))))
    (lab 50 "逐行展开修正记录" "从第 0 步跳到任意位置, 检查相邻两行是否满足更新公式."
         [["查看到第几步" 0 1000 1 1000] rate]
         (fn [[n a]]
           (let [ts (line-history a n) steps (sort (set (concat [0] (range (max 0 (- n 4)) (inc n)))))]
             (result (table ["步" "w" "b" "损失" "下一步梯度"]
                            (for [i steps :let [[w b :as t] (ts i)]] [i w b (line-loss t) (show (gradient line-loss t))]))
                     [["当前步" n] ["当前位置" (show (peek ts))]]
                     ["读表" "保留初始行和最近五行, 第一列是已完成的更新次数."]
                     ["下一行" (str "若再走一步, 参数将为 " (show ((update-step line-loss a) (peek ts))) ".")]))))]})

(def ^:dynamic *smaller* nil)
(def ^:dynamic *larger* nil)
(defn nonsense? [x] (= (dec x) *smaller*))
(defn- current-small [] *smaller*)
(def ^:private hypers
  {:sections [[1 "控制训练的数"] [8 "临时绑定与局部名字"] [13 "函数调用期间的动态作用域"]]
   :models
   [(lab 4 "相同预算, 不同学习率" "在固定步数下比较两次训练, 看哪个更接近解析解."
         [rate (assoc budget 4 100)]
         (fn [[a n]]
           (let [rates [0.01 a] ts (mapv #(fit-line % n) rates)]
             (result (table ["学习率" "步数" "参数" "损失"] (zipped rates (repeat n) (map show ts) (map line-loss ts)))
                     [["基准损失" (line-loss (first ts))] ["实验损失" (line-loss (second ts))]]
                     ["区分" "θ 是从数据学出的参数. α 和步数由调用者在训练前选择."]
                     ["控制" "两次训练使用相同数据和初始参数, 只改变学习率."]))))
    (lab 9 "临时赋给两个名字" "同时给 smaller 和 larger 提供值, 对比表达式执行前后."
         [["smaller" 0 10 1 1] ["larger" 100 3000 100 2000]]
         (fn [[a b]]
           (let [s (with-hypers ((*smaller* a) (*larger* b)) (+ *smaller* *larger*))]
             (result (table ["时间" "smaller" "larger"] [["进入前" "未设" "未设"] ["执行中" a b] ["退出后" "未设" "未设"]])
                     [["表达式的值" s] ["已恢复" (yes (and (nil? *smaller*) (nil? *larger*)))]]
                     ["进入作用域" (str "只在求值期间计算 " a " + " b ".")]
                     ["离开" "保留计算出的数值, 动态绑定恢复到进入前的状态."]))))
    (lab 11 "let 与 binding 看到的值" "在两种作用域内调用同一个读取函数, 看它从哪里取值."
         [["外层值" 0 10 1 1] ["内层值" 0 10 1 5]]
         (fn [[outer inner]]
           (with-hypers ((*smaller* outer))
             (let [local (let [*smaller* inner] [*smaller* (current-small)])
                   bound (with-hypers ((*smaller* inner)) [*smaller* (current-small)])]
               (result (table ["方式" "直接读取" "通过函数"] [(into ["let"] local) (into ["binding"] bound)])
                       [["let 中函数读到" (last local)] ["binding 中函数读到" (last bound)]]
                       ["词法" "let 创建局部名. 先前定义的函数体不会看到这个新名字."]
                       ["动态" "binding 临时改变动态 Var 的值, 被调用的函数也能读到."])))))
    (lab 14 "函数没有接收 smaller 参数" "改变外部绑定, 查看 nonsense? 什么时候成立."
         [["x" 1 12 1 6] ["smaller" 0 11 1 5]]
         (fn [[x v]]
           (with-hypers ((*smaller* v))
             (result (table ["输入" "减一" "等于 smaller?"] (for [k [(dec x) x (inc x)]] [k (dec k) (yes (nonsense? k))]))
                     [["减一" (dec x)] ["动态值" *smaller*] ["成立" (yes (nonsense? x))]]
                     ["传参" (str "只显式传入 x = " x ".")]
                     ["读取" (str "函数体另行读取动态绑定, 比较 " (dec x) " 与 " *smaller* ".")]))))
    (lab 17 "内层训练后恢复外层设置" "外层学习率固定为 0.01, 只在内层使用另一组设置."
         [(assoc rate 4 0.002) ["迭代次数" 0 200 1 10]]
         (fn [[a n]]
           (with-hypers ((*alpha* 0.01) (*revs* n))
             (let [train #(gradient-descent line-loss [0.0 0.0]) before (train)
                   inside (with-hypers ((*alpha* a)) (train)) after (train)]
               (result (table ["阶段" "学习率" "参数"] [["外层" 0.01 (show before)] ["内层" a (show inside)] ["返回" *alpha* (show after)]])
                       [["迭代次数" n] ["前后相同" (yes (= before after))]]
                       ["继承" "内层只替换学习率, 仍从外层读取迭代次数."]
                       ["恢复" "三次训练各自从零开始, 首尾两次使用相同设置, 结果应完全相同."])))))]})


(def ^:private q-slides [["二次项 a" -1.0 5.0 0.1 4.5]
                        ["一次项 b" -3.0 4.0 0.1 2.1]
                        ["常数 c" -3.0 8.0 0.1 7.8]])
(def ^:private q-init [0.0 0.0 0.0])
(def ^:private p-init [[0.0 0.0] 0.0])
(def ^:private book-plane [[3.98 2.04] 5.78])
(def ^:private q-rate ["学习率 α" 0.0 0.008 0.0001 0.001])
(def ^:private p-rate ["学习率 α" 0.0 0.004 0.0001 0.001])
(def ^:private observation ["样本下标" 0 5 1 3])
(defn- quad-plot [t]
  (plot "输入 x" "输出 y" ["观测" (xy quad-xs quad-ys)]
        ["二次曲线" (points (linspace -1.3 3.3 60) #((quad %) t))]))
(defn- predict-plane [t] ((plane plane-xs) t))
(defn- plane-bars [t]
  (bars ["观测" "预测"] (zipped (map str (range 6)) plane-ys (predict-plane t))))
(def ^:private more-models
  {:sections [[1 "把超参数移到调用处"] [8 "看见非线性"] [14 "构造二次目标"]
              [19 "二次模型的步长与拟合"] [23 "两维输入和点积"] [30 "由数据推断参数形状"]
              [37 "拟合平面并核对预测"]]
   :models
   [(lab 6 "同一个优化器, 两种目标" "同时训练直线和二次曲线, 查看各自相对于初始损失的降幅." [q-rate budget]
         (fn [[a n]]
           (with-hypers ((*alpha* a) (*revs* n))
             (let [run (fn [loss init] (/ (loss (gradient-descent loss init)) (loss init)))
                   l (run line-loss [0.0 0.0]) q (run quad-loss q-init)]
               (result (bars ["初始比例" "剩余比例"] [["直线" 1 l] ["二次曲线" 1 q]])
                       [["直线降幅" (pct (- 1 l))] ["二次曲线降幅" (pct (- 1 q))]]
                       ["同一接口" "为不同目标传入各自的初始参数. 学习率和迭代次数从同一作用域读取."]
                       ["相对比较" "两组数据的初始损失不同, 这里各自除以初始损失, 再观察剩余比例."])))))
    (lab 8 "五个点能否排成直线?" "拖动直线, 再比较相邻两个观测间的斜率."
         [["w" -1.0 7.0 0.1 4.0] ["b" -2.0 5.0 0.1 2.0]]
         (fn [t]
           (let [slopes (mapv - (rest quad-ys) quad-ys)]
             (result (plot "x" "y" ["观测" (xy quad-xs quad-ys)] ["直线" (points [-1 3] #((line %) t))])
                     [["相邻斜率" (show slopes)] ["直线损失" (((l2-loss line) quad-xs quad-ys) t)]]
                     ["等距" "相邻 x 的间距都是 1, 所以相邻 y 的差就是斜率."]
                     ["判断" "这些斜率逐渐增大. 单一斜率无法让一条直线同时穿过五个点."]))))
    (lab 12 "乘固定系数和自乘" "选正负两个输入, 查看平方会保留什么, 丢掉什么."
         [["输入 x" -5.0 5.0 0.1 3.0] ["固定系数" 1 7 1 5]]
         (fn [[x k]]
           (result (plot "x" "y" ["缩放" (points [-5 5] #(* k %))] ["平方" (points (linspace -5 5 61) sq)]
                         ["当前缩放" [[x (* k x)]]] ["当前平方" [[x (sq x)]]])
                   [["kx" (* k x)] ["x²" (sq x)] ["(-x)²" (sq (- x))]]
                   ["缩放" (str "每增加 1, kx 固定增加 " k ".")]
                   ["自乘" (str "(x+1)² - x² = 2x+1, 在这里为 " (fmt (inc (* 2 x))) ".")])))
    (lab 15 "三个参数各自控制什么" "把 a 调到零或负数, 查看曲线怎样变直或翻转."
         (mapv #(assoc %1 4 %2) q-slides [1.5 1.0 2.0])
         (fn [[a b c :as t]]
           (result (quad-plot t)
                   [["开口" (cond (pos? a) "向上" (neg? a) "向下" :else "直线")] ["截距" c]
                    ["顶点 x" (if (zero? a) "无" (/ (- b) (* 2 a)))]]
                   ["组成" (str "曲线由 " (fmt a) "x² + " (fmt b) "x + " (fmt c) " 组成.")]
                   ["几何" "在 x = 0 处, 高度为 c, 切线斜率为 b. 二阶导数固定为 2a."])))
    (lab 16 "逐项展开 quad" "用 t = 3 核算书中例子, 再让 t 为负检查符号."
         (into [["输入 t" -4.0 4.0 0.1 3.0]] q-slides)
         (fn [[x a b c]]
           (let [t [a b c] basis [(sq x) x 1] terms (times t basis)]
             (result (table ["项" "特征值" "参数" "乘积"] (zipped ["二次" "一次" "常量"] basis t terms))
                     [["t²" (sq x)] ["三项和" (sum terms)] ["quad" ((quad x) t)]]
                     ["展开" (str "把输入变为 " (show basis) ", 对应相乘得到 " (show terms) ".")]
                     ["相加" (str (str/join " + " (map fmt terms)) " = " (fmt ((quad x) t)) ".")]))))
    (lab 18 "二次预测也用平方损失" "从零初始化开始, 逐个打开二次项, 一次项和常数."
         (mapv #(assoc % 4 0.0) q-slides)
         (fn [t]
           (let [y ((quad quad-xs) t) r (minus quad-ys y)]
             (result (table ["x" "观测" "预测" "残差平方"] (zipped quad-xs quad-ys y (sqr r)))
                     [["参数" (show t)] ["总损失" (quad-loss t)]]
                     ["替换预测" (str "quad 一次给出 " (show y) ".")]
                     ["保留归约" "预测仍与观测一一对应, 可以原样使用逐项相减, 平方和求和."]))))
    (lab 21 "为什么降低学习率?" "比较 0.01 与 0.001 的首步. 较大的二次特征会放大部分梯度."
         [["学习率 α" 0.0 0.012 0.0001 0.001]]
         (fn [[a]]
           (let [g (gradient quad-loss q-init) t ((update-step quad-loss a) q-init)
                 big ((update-step quad-loss 0.01) q-init)]
             (result (table ["参数" "初始梯度" "当前首步" "α=0.01 首步"] (zipped ["a" "b" "c"] g t big))
                     [["初始损失" (quad-loss q-init)] ["当前首步损失" (quad-loss t)] ["0.01 首步损失" (quad-loss big)]]
                     ["导数" "相同残差分别乘 -2x², -2x 和 -2 后求和, 得到三个偏导."]
                     ["评估" "大梯度需要更谨慎的步长. 用更新后的真实损失检验这一步是否过大."]))))
    (lab 22 "从三项全零学出抛物线" "保持学习率为 0.001, 分别查看 10, 100, 1000 步."
         [q-rate budget]
         (fn [[a n]]
           (let [[u v c :as t] (gradient-descent quad-loss q-init a n)]
             (result (quad-plot t)
                     [["a" u] ["b" v] ["c" c] ["平方和" (quad-loss t)]]
                     ["拟合" (str "更新 " n " 次之后, 预测为 " (show ((quad quad-xs) t)) ".")]
                     ["检查" (str "此时梯度为 " (show (gradient quad-loss t)) ", 数值很小表示局部变化趋缓.")]))))
    (lab 23 "六个样本, 每个输入两列" "切换下标, 查找对应的二维输入和一维标签."
         [observation]
         (fn [[i]]
           (result (table ["行" "x₀" "x₁" "y"] (map-indexed (fn [j [u v]] [(str (when (= i j) "→ ") j) u v (plane-ys j)]) plane-xs))
                   [["输入形状" (show (shape plane-xs))] ["输出形状" (show (shape plane-ys))] ["当前观测" (plane-ys i)]]
                   ["外层对齐" "输入和输出的第一轴长度相同, 每一行对应一个样本."]
                   ["内层差别" (str "输入 " (show (plane-xs i)) " 有两个特征, 对应单个数 " (fmt (plane-ys i)) ".")])))
    (lab 25 "一个平面的两项贡献" "固定一个样本, 独立调节两项权重和偏置."
         [observation ["w₀" -2.0 6.0 0.01 3.98] ["w₁" -2.0 6.0 0.01 2.04] ["偏置 b" 0.0 9.0 0.01 5.78]]
         (fn [[i u v b]]
           (let [x (plane-xs i) w [u v] terms (times x w) y ((plane x) [w b])]
             (result (bars ["贡献"] [["w₀x₀" (first terms)] ["w₁x₁" (last terms)] ["b" b]])
                     [["点积" (dot x w)] ["预测" y] ["残差" (- (plane-ys i) y)]]
                     ["加权" (str (show x) " 与 " (show w) " 逐项相乘得到 " (show terms) ".")]
                     ["求值" (str "乘积相加, 最后加偏置 " (fmt b) ", 得 " (fmt y) ".")]))))
    (lab 27 "手算两个三元向量的点积" "改变末项, 观察点积对这一项的敏感度."
         [["右向量末项" -6 8 1 3]]
         (fn [[k]]
           (let [a [2 1 7] b [8 4 k] p (times a b)]
             (result (table ["左" "右" "乘积" "累计"] (zipped a b p (reductions + p)))
                     [["逐项乘积" (show p)] ["点积" (dot a b)]]
                     ["同形向量" "两个向量各有三项, 先得到三个逐项乘积."]
                     ["归约" (str "16 + 4 + " (peek p) " = " (dot a b) ". 末项每增加 1, 点积增加 7.")]))))
    (lab 29 "点积只消去特征轴" "增加批中的样本数, 比较逐项乘法和点积的输出形状."
         [["样本数" 1 6 1 6]]
         (fn [[n]]
           (let [x (subvec plane-xs 0 n) w [3.98 2.04] p (times x w) out (dot x w)]
             (result (table ["输入行" "逐项乘积" "点积"] (zipped (map show x) (map show p) out))
                     [["输入" (show (shape x))] ["逐项乘" (show (shape p))] ["点积" (show (shape out))]]
                     ["复用" "同一个权重向量依次作用到每一行."]
                     ["消轴" (str "每行的两个乘积加为一个数, 仍保留 " n " 个样本.")]))))
    (lab 32 "从输入推断权重形状" "补充实验. 改变特征个数, 观察权重与偏置形状的约束."
         [["样本数" 1 8 1 6] ["特征数" 1 5 1 2]]
         (fn [[n d]]
           (let [w (vec (repeat d 0.0)) xs (vec (repeat n w)) y ((plane xs) [w 0])]
             (result (table ["对象" "形状" "秩"] (for [[s t] [["输入" xs] ["权重" w] ["偏置" 0] ["输出" y]]] [s (show (shape t)) (rank t)]))
                     [["模型参数量" (inc d)] ["输出数" (count y)]]
                     ["匹配" (str "每行有 " d " 个特征, 因此需要同样长度的权重向量.")]
                     ["保留" "点积为每行给出一个标量, 添加标量偏置不改变形状."]))))
    (lab 35 "参数列表可以混合不同形状" "观察第一步梯度与更新值, 权重向量和标量偏置分开存放."
         [p-rate]
         (fn [[a]]
           (let [g (gradient plane-loss p-init) out ((update-step plane-loss a) p-init)]
             (result (table ["槽位" "形状" "初始" "梯度" "下一步"]
                            (zipped ["权重" "偏置"] (map (comp show shape) p-init) (map show p-init) (map show g) (map show out)))
                     [["列表长度" (count p-init)] ["标量数" (count (flatten p-init))] ["整体是张量" (yes (tensor? p-init))]]
                     ["容器区别" "θ 的两个成员形状分别是 [2] 和 [], 整个参数列表无需构成矩形张量."]
                     ["保留结构" "沿参数树为每个标量求偏导, 再把结果装回对应槽位."]))))
    (lab 38 "六行数据拟合一个平面" "调节训练预算, 查看六行预测和观测的距离." [p-rate budget]
         (fn [[a n]]
           (let [[[u v] b :as t] (gradient-descent plane-loss p-init a n)]
             (result (plane-bars t)
                     [["w₀" u] ["w₁" v] ["b" b] ["平方和" (plane-loss t)]]
                     ["更新" (str "使用完整精度计算 " n " 次, θ = " (show t) ".")]
                     ["读图" "横轴是样本下标, 每组柱比较一个二维输入对应的观测和预测."]))))
    (lab 40 "核对第 3 号样本" "比较书中展示的短参数和实际训练的完整参数, 分辨舍入与拟合误差."
         [observation]
         (fn [[i]]
           (let [trained (gradient-descent plane-loss p-init 0.001 1000) x (plane-xs i) y (plane-ys i)
                 f (plane x) a (f book-plane) b (f trained)]
             (result (table ["参数来源" "参数" "预测" "残差"]
                            [["书中展示" (show book-plane) a (- y a)] ["实际训练" (show trained) b (- y b)]])
                     [["观测" y] ["短参数预测" a] ["预测差" (- b a)]]
                     ["逐项核算" (str "3.98 × " (fmt (x 0)) " + 2.04 × " (fmt (x 1)) " + 5.78 = " (fmt a) ".")]
                     ["精度" (if (= i 3) "用展示参数直接算得 21.7164. 原书显示 21.71, 这里保留运算结果." "改变参数的显示精度会影响预测, 但不足以解释全部残差.")]))))]})

(def ^:private shape-notation
  {:sections [[1 "用行和形状代替内层括号"] [5 "列, 单行矩阵和一阶向量"]]
   :models
   [(lab 4 "矩形排版省略了哪些括号" "选一行, 在排版与嵌套向量间来回对照."
         [["行号" 0 1 1 0]]
         (fn [[i]]
           (let [m [[2 4 5] [6 7 9]]]
             (result (grid m (fn [r _] (= i r)))
                     [["形状" (show (shape m))] ["选中行" (show (m i))]]
                     ["读行" "每一行对应一个一阶张量, 这里有两行, 各有三个值."]
                     ["恢复" (str "给各行加上括号, 再包围整体, 得到 " (show m) ".")]))))
    (lab 6 "单列矩阵仍然有两个轴" "切换行号, 比较取一行和再取一个元素的结果."
         [["行号" 0 2 1 1]]
         (fn [[i]]
           (let [t [[5] [7] [8]]]
             (result (grid t (above i 0))
                     [["形状" (show (shape t))] ["一行" (show (t i))] ["单个元素" (get-in t [i 0])]]
                     ["第一步" (str "第 " i " 行仍有形状 [1].")]
                     ["第二步" "再取下标 0 才得到没有轴的标量."]))))
    (lab 7 "交换行与列" "用同一组三个数构造单行或单列矩阵, 比较求和方向."
         [["转为列 0/1" 0 1 1 0]]
         (fn [[k]]
           (let [t (if (zero? k) [[5 7 8]] [[5] [7] [8]])]
             (result (grid t (fn [r _] (zero? r)))
                     [["形状" (show (shape t))] ["逐行和" (show (sum-last t))]]
                     ["定位" "高亮的是第一行. sum-last 每次把同一行的所有值加在一起."]
                     ["结果" (str "留下的第一轴长度是 " (count t) ".")]))))
    (lab 8 "看起来相同, 求和结果不同" "依次选择一阶向量, 单行矩阵与单列矩阵."
         [["对象编号" 0 2 1 0]]
         (fn [[i]]
           (let [xs [[5 7 8] [[5 7 8]] [[5] [7] [8]]] t (xs i)]
             (result (table ["对象" "形状" "最后一轴求和" "结果形状"]
                            (for [x xs] [(show x) (show (shape x)) (show (sum-last x)) (show (shape (sum-last x)))]))
                     [["当前秩" (rank t)] ["求和后秩" (rank (sum-last t))] ["结果" (show (sum-last t))]]
                     ["选中" (str (show t) " 的形状为 " (show (shape t)) ".")]
                     ["检查" "即使一阶向量和单行矩阵看起来都占一行, 前者求和是标量, 后者仍有一条轴."]))))]})

(def units
  {"c00" intro "c01" line-chapter "c02" tensors "i01" extension
   "c03" approximation "c04" descent "i02" hypers "c05" more-models "i03" shape-notation})

