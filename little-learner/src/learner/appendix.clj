(ns learner.appendix
  (:require [learner.autodiff :as a]
            [learner.lab :refer [lab fmt linspace points sq avg sum pct]]
            [clojure.string :as str]))

(defn- show [x] (if (sequential? x) (str "[" (str/join ", " (map show x)) "]") (fmt x)))
(defn- trace-table [t]
  (into [["节点" "操作" "来自" "ρ" "回传"]]
        (map (fn [{:keys [id op parents value adjoint]}]
               [id (name op) (str/join " + " (map #(or % "常数") parents)) (show value) (show adjoint)]) (:nodes t))))
(defn- walk [at title hint f tp explanation]
  (lab at title hint [["输入 a" -4 5 0.01 3.72] ["输入 b" 0.5 4 0.1 2] ["回传种子 z" 0 3 0.25 1]]
       (fn [[x y z]]
         (let [t (a/trace :a f [x y] [z])
               [u v] (:gradient t)]
           {:table (trace-table t)
            :metrics [["结果" (:value t)] ["回传到 a" u] ["回传到 b" v]]
            :steps [["正向求值" (str tp ", 输入 [" (fmt x) ", " (fmt y) "], ρ = " (fmt (:value t)) ".")]
                    ["沿边回传" explanation]
                    ["查看输入" (str "从 z=" (fmt z) " 开始, 得到 " (show [u v]) ". 种子为 1 时即为偏导数组.")]]}))))
(defn- check-slope [at title hint f exact xpos]
  (lab at title hint [["求值点 x" -3 3 0.1 xpos] ["步长 h = 10⁻ᵏ, k" 0 13 1 3]]
       (fn [[x k]]
         (let [h (Math/pow 10.0 (- k)) fd (a/finite-difference f x h) g (exact x)
               err #(abs (- (a/finite-difference f x (Math/pow 10.0 (- %))) g))]
           {:lines [["误差下限 10⁻¹⁶" (points (range 14) #(Math/log10 (max 1e-16 (err %))))]
                    ["当前" [[k (Math/log10 (max 1e-16 (err k)))]]]]
            :axes ["k" "log₁₀ 绝对误差"]
            :metrics [["步长" h] ["中心差分" fd] ["精确导数" g] ["绝对误差" (err k)]]
            :steps [["取两个点" (str "f(x+h)=" (fmt (f (+ x h))) ", f(x−h)=" (fmt (f (- x h))) ".")]
                    ["除以间距" (str "两点之差除以 2h, 得 " (fmt fd) ".")]
                    ["检查舍入" "很小的 h 使相近的浮点数相减, 有效位数可能减少. 图中取对数前将误差截到 10⁻¹⁶."]]}))))
(defn- tree-lab [at title hint mode]
  (lab at title hint [["选中行" 0 1 1 0] ["选中列" 0 2 1 1] ["替换元素" -6 8 1 2]]
       (fn [[i j x]]
         (let [m (assoc-in [[1 2 3] [4 5 6]] [i j] x)
               tree (if (= mode :list) (list m [x 1]) m)
               f (case mode
                   :square #(reduce a/add (map a/square (a/leaves %)))
                   :column (fn [t] (mapv #(nth % j) t))
                   :list (fn [[t [q r]]] (a/add (a/mul (get-in t [i j]) q) r))
                   :basis #(get-in % [i j])
                   :constant (fn [t] (a/add (get-in t [i j]) 10))
                   #(a/map* (fn [v] (a/mul v v)) %))
               t (a/trace f tree) g (:gradient t) rows (if (= mode :list) (first g) g)]
           {:metrics [["返回值之和" (a/total (:value t))] ["选中位置梯度" (get-in rows [i j])] ["记录节点" (count (:nodes t))]]
            :grid (a/map* #(cond (zero? %) 0 (neg? %) 2 :else 1) rows)
            :legend ["零" "正梯度" "负梯度"] :cells rows
            :steps [["构造输入" (str "θ = " (show tree) ". 位置相同才是同一输入, 数值相等不代表共享.")]
                    ["执行" (str "结果 = " (show (:value t)) ". 若有多个输出, 令每个输出的起始权重为 1.")]
                    ["保持结构" (str "∇ = " (show g) ". 图格给出矩阵部分的梯度.")]]}))))
(defn- chain [at title hint mode]
  (lab at title hint [["x" -3 4 0.01 3.72] ["层数" 1 9 1 3] ["每层比率 q" 0.2 1.8 0.1 0.8]]
       (fn [[x n q]]
         (let [step #(a/add (a/mul % q) 0.1)
               f (fn [[v]] (a/square (nth (iterate step v) n)))
               t (a/trace f [x]) v (nth (iterate #(+ (* % q) 0.1) x) n)
               g (first (:gradient t)) forward (mapv #(Math/pow q %) (range (inc n)))
               reverse (mapv #(* 2 v %) forward)]
           {:lines (case mode :forward [["从输入推进" (points (range (inc n)) forward)]]
                         :reverse [["从平方输出回传" (points (range (inc n)) reverse)]]
                         [["正向局部累积" (points (range (inc n)) forward)]
                          ["逆向局部累积" (points (range (inc n)) reverse)]])
            :axes ["走过的仿射层数" "累计乘数"]
            :metrics [["末层值 v" v] ["v²" (:value t)] ["反传结果" g] ["手算" (* 2 v (peek forward))]]
            :steps [["复合" "反复执行 v ← qv+0.1, 在最外面取平方."]
                    ["前向" (str "每层切向量乘 q, 共得到 " (fmt (peek forward)) ". 再乘 2v.")]
                    ["反向" (str "从 1 先乘 2v=" (fmt (* 2 v)) ", 反过来经过各层. 结果为 " (fmt g) ".")]]}))))
(def a-models
  [(walk 1 "打开 ∇ 的黑箱" "从两个参数开始, 由下往上回看每个节点." (fn [[a b]] (a/add (a/square a) b)) "a²+b" "平方支路乘以 2a, 另一条支路不改变回传值.")
   (check-slope 4 "变化率的极限" "在立方曲线上缩小差分步长. 误差为何会先降后升?" #(* % % %) #(* 3 % %) 1)
   (walk 5 "一次只改变一个参数" "改变 b, 观察 a 的偏导." (fn [[a b]] (a/mul a b)) "ab" "乘法把另一侧的值乘到当前梯度上.")
   (tree-lab 8 "按 2 × 3 的形状装回梯度" "对六个元素的平方求和, 颜色对应梯度符号." :square)
   (tree-lab 9 "嵌套列表中的同值参数" "将选中元素与另一输入相乘, 再加上一个标量." :list)
   (walk 10 "加法原语为什么不看输入值" "改变输入, 比较加法的两条回传边." (fn [[x y]] (a/add x y)) "a+b" "两个局部导数恒为 1.")
   (walk 12 "除法的两个方向" "分母为正, 改变它可看见两条路径缩放的差异." (fn [[x y]] (a/div x y)) "a/b" "分子支路乘 1/b, 分母支路乘 −a/b².")
   (chain 16 "从 3.72 追到最外层" "用可计算的仿射函数替代书里的抽象 f, g, h, 再在外面平方." :both)
   (walk 20 "消去中间量的变化" "让内层先相乘, 外层再平方." (fn [[x y]] (a/square (a/mul x y))) "(ab)²" "令 u=ab. 外层传来 2u, 内层分别乘 b 和 a.")
   (chain 23 "乘法累积器" "改变 q 或深度, 看多个局部导数如何连乘." :both)
   (chain 26 "前向沿着输入走" "从切向量 1 起步, 图中暂时不乘最后一个平方的导数." :forward)
   (chain 29 "反向沿着输出走" "从平方节点往回走, 检查最后一项是否和手算一致." :reverse)
   (walk 32 "数值相等, 节点不同" "把 a, b 均设成 2. 相同的值会带来相同的导数吗?" (fn [[x y]] (a/sub x y)) "a−b" "用整数节点编号标识一次调用中的输入. 差值为零时仍有两条方向相反的边.")
   (walk 35 "ρ 和 κ 分别保存什么" "数值列是 ρ, 来源列和局部拉回函数共同承担 κ 的职责." (fn [[x y]] (a/mul (a/add x 1) y)) "(a+1)b" "常数参与求值, 不需要在输入梯度里占位置.")
   (tree-lab 37 "只收集参数位置" "选中矩阵中的一个位置作为函数的唯一输出." :basis)
   (tree-lab 42 "map* 穿过嵌套结构" "每个标量都取平方. 切换替换位置, 观察对应叶子." :all)
   (tree-lab 45 "截断旧链, 新建输入" "只读取一个坐标, 加上常数 10. 无需记录这个输入更早的来源." :constant)
   (tree-lab 47 "一次前传, 多个输出" "只返回选定列, 检查对两行的影响." :column)
   (walk 50 "梯度状态里的空位" "b 不出现在函数中. 观察反向扫描如何处理没有贡献的输入." (fn [[x _]] (a/square x)) "a²" "查不到累加值时返回同形状的零.")
   (walk 54 "从哪个种子开始" "把 z 从 1 改到 2 或 0, 对照所有回传量." (fn [[x y]] (a/exp (a/sub x y))) "exp(a−b)" "seed 逐边相乘. z=1 对应函数本身, 其他 z 对应 z 倍的函数.")
   (tree-lab 55 "∇ 一次收集多个叶子" "每个被选中输出贡献一个单位种子." :column)
   (walk 61 "同一个 d 走两条路" "令 d=a. 书中 d + d 的例子, b 留作无关输入." (fn [[x _]] (a/add x x)) "a+a" "相同节点被两次引用, 两路各贡献 z, 最终在同一槽位相加.")
   (walk 63 "共享子表达式" "同一个乘积只求值一次, 两个下游节点共享它." (fn [[x y]] (let [p (a/mul x y)] (a/add p (a/square p)))) "p+p², p=ab" "等所有后继都返回后, 再用 z(1+2p) 经过乘积节点.")
   (walk 68 "指数函数的 link" "比较 exp 的原值与单位种子下的导数." (fn [[x _]] (a/exp x)) "exp(a)" "将上游传来的 z 乘以原来的指数值.")
   (walk 73 "用 prim1 定义三次方" "给定正向函数及局部拉回, 其余链路由计算图连接." (fn [[x _]] ((a/prim1 :cube #(* % % %) (fn [v z] (* 3 v v z))) x)) "a³" "回传为 3a²z, 负数输入也可以得到正梯度.")
   (walk 75 "用 prim2 定义复合函数" "将乘法与平方和装入同一个图." (fn [[x y]] (a/add (a/mul x y) (a/square y))) "ab+b²" "b 从两条边得到贡献, 应为 z(a+2b).")
   (walk 76 "分支判断看实部" "算 max(a,b), 相等时本实现选择左支." (fn [[x y]] (if (>= (a/rho x) (a/rho y)) x y)) "max(a,b)" "只向被选择的参数回传. 在相等处这是一种约定, 数学上没有唯一导数.")
   (walk 77 "对数和平方根" "用 b 保证对数真数为正. 检查两条原语链." (fn [[x y]] (a/add (a/ln y) (a/sqrt (a/add y (a/square x))))) "ln(b)+√(b+a²)" "ln 的局部因子为 1/b, 平方根的局部因子为 1/(2√(b+a²)).")])

(defn- tensor-lab [at title hint mode]
  (lab at title hint [["行数" 1 4 1 2] ["列数" 1 5 1 3] ["缩放" -2 4 0.25 1]]
    (fn [[r c scale]]
      (let [x (mapv (fn [i] (mapv #(+ 1 (* c i) %) (range c))) (range r))
            w (mapv #(* scale (inc %)) (range c))
            row #(mapv a/mul % w)
            [fun argv] (case mode
                         :right [(fn [[w t]] (a/tensor* w t)) [w x]]
                         :zip [(fn [[t u]] (a/tensor* t u)) [x (vec (repeat r w))]]
                         :bias [(fn [[t q]] (a/tensor+ t q)) [x scale]]
                         :scale [(fn [[t q]] (a/tensor* t q)) [x scale]]
                         :square [(fn [[t]] (a/tensor-square t)) [x]]
                         :sum [(fn [[t]] (a/sum-last t)) [x]]
                         :dot [(fn [[t u]] (a/sum-last (a/tensor* t u))) [x w]]
                         :seed [(fn [[t]] (a/tensor-square t)) [x]]
                         [(fn [[t u]] (a/tensor* t u)) [x w]])
            seed (when (= mode :seed) [(a/like scale x)])
            t (a/trace :b fun argv seed) g (:gradient t) out (:value t)]
        {:table (into [["行" "输入" "输出" "输入的梯度"]]
                 (mapv (fn [i] [i (show (x i)) (show (out i)) (show ((if (= mode :right) (last g) (first g)) i))]) (range r)))
         :metrics [["输出形状" (show (a/shape out))] ["输出总和" (a/total out)] ["图节点数" (count (:nodes t))]]
         :steps [["输入形状" (str (show (mapv a/shape argv)) ", 模型参数 = " (show (if (next argv) (last argv) scale)) ".")]
                 ["输出端" (if seed (str "上游重量全为 " scale ".") "每个输出都给一个单位种子. 相当于先求和再反传.")]
                 ["按形状归并" (str "完整梯度 " (show g) ". 只在前向反复使用同一输入时累加其贡献.")]]}))))
(defn- storage [at title hint mode]
  (lab at title hint [["切片 i" 0 1 1 1] ["行 j" 0 2 1 1] ["列 k" 0 3 1 2]]
   (fn [[i j k]]
    (let [flat (a/flat [2 3 4] (range 1 25)) view (a/slice flat i) row (a/slice view j)
          p (a/slice row k) target (:offset p)
          image (if (= mode :sum) (a/flat-map a/sum-1 1 flat)
                    (if (= mode :square) (a/flat-map a/squared-0 0 flat) flat))
          cols (if (= mode :sum) 3 4)
          cells (mapv vec (partition cols (mapv long (a/values image))))
          pick (if (= mode :sum) (+ (* i 3) j) target)
          stride (if (= mode :sum) 3 12)]
      {:grid (mapv vec (partition cols (mapv #(cond (= % pick) 2 (= (quot % stride) i) 1 :else 0) (range (a/size (:dims image))))))
       :legend ["另一片" "当前片" "目标"] :cells cells
       :metrics [["源偏移" target] ["源值" (a/nested p)] ["输出形状" (show (:dims image))] ["目标输出" (nth (a/values image) pick)]]
       :steps [["行主序" (str "shape=[2 3 4], stride=" (show (a/strides (:dims flat))) ".")]
               ["偏移" (str "12×" i " + 4×" j " + " k " = " target ". 当前行 " (show (a/values row)) ".")]
               ["存储" (case mode
                       :sum "每 4 项归约为 1 个输出. 所以同一行换列不改变高亮的和."
                       :square "输入输出步长都是 1. 将各标量平方, 结果使用新分配的数组."
                       (str "切片与原数组共享底层存储 " (identical? (:store view) (:store flat)) ". 切片偏移 " (:offset view) "."))]]}))))
(defn- shape-lab [at title hint op]
  (lab at title hint [["批量" 1 6 1 2] ["行数" 1 6 1 3] ["列数" 1 8 1 4]]
   (fn [[b r c]]
     (let [s [b r c] fold (= op :fold)
           out (case op :fold ((:out (a/ext1 a/sum-1 1)) s)
                     :binary ((:out (a/ext2 a/multiply-0 0 0)) s [])
                     ((:out (a/ext1 a/squared-0 0)) s))]
       {:bars [["输入" (a/size s)] ["输出" (a/size out)]] :axes ["张量" "标量个数"]
        :metrics [["输入形状" (show s)] ["输出形状" (show out)] ["输出字节" (* 8 (a/size out))]]
        :steps [["检查末尾维度" (if fold "sum¹ 吃掉长度为 c 的向量, 返回标量." "逐元素运算保持各个轴的长度.")]
                ["预分配" (str "外部形状与基本输出形状合并得到 " (show out) ". double 每个占 8 字节, 未计数组头.")]]}))))
(defn- graph-size [at title hint]
  (lab at title hint [["元素数" 1 64 1 8] ["重复平方次数" 1 4 1 2]]
    (fn [[n k]]
      (let [x (mapv #(/ (inc %) (double n)) (range n))
            ta (a/trace #(nth (iterate (fn [v] (mapv a/square v)) %) k) x)
            tb (a/trace :b #(nth (iterate a/tensor-square (first %)) k) [x] nil)
            ca (count (:nodes ta)) cb (count (:nodes tb))]
        {:metrics [["标量节点" ca] ["张量节点" cb] ["梯度最大差" (apply max (map #(abs (- %1 %2)) (:gradient ta) (first (:gradient tb))))]]
         :bars [["输入" n 1] ["运算" (* n k) k] ["合计" ca cb]] :legend ["系统 A" "系统 B"] :axes ["节点类别" "个数"]
         :steps [["同一函数" (str "对区间 (0,1] 的 " n " 个输入各平方 " k " 次, 将所有输出相加求导.")]
                 ["比较开销" "实际记录的节点数量减少, 但乘法和数据读写依然存在. 节点比例不等于运行时间比例."]]}))))
(def b-models
  [(storage 2 "取出第 i 个子张量" "选择一片, 再选行列. 两个 3 × 4 矩阵上下放置." :index)
   (graph-size 4 "逐元素节点的成本" "同时实际记录标量版和张量版的图, 比较梯度.")
   (tensor-lab 7 "相同结构的乘法链" "各行共享权重向量. 行数与列数相等时按书中规则优先按首轴配对." :left)
   (graph-size 8 "将一整层压缩成一个 link" "增加宽度, 看每层的两种表示会记录多少条边.")
   (tensor-lab 12 "实部从数字变为矩阵" "矩阵作为一个输入节点. 标量乘数在所有位置重复使用." :scale)
   (tensor-lab 15 "全一张量如何启动反传" "默认反传平方和, 改变种子检查梯度是否成比例." :seed)
   (tensor-lab 18 "把平方运算延伸到任意阶" "观察 ext1 如何保留形状, 把缩放作为反传的上游种子." :seed)
   (shape-lab 20 "只沿实部路径推断形状" "改变外部维度. 只计算尺寸, 不执行平方." :unary)
   (tensor-lab 23 "同一次调用的两个方向" "导数为 2x. 改变回传权重, 结果值保持不变." :seed)
   (tensor-lab 26 "把原语封装为接口" "输入为整数矩阵, 第二个输入是一个可调偏置, 所有位置共享它." :bias)
   (shape-lab 29 "分离求值与尺寸查询" "按行求和. 最后一个轴为何消失?" :fold)
   (graph-size 34 "访问原语的运算与回传" "通过同一原语提供正向值和梯度, 对照两个实现.")
   (tensor-lab 39 "把上游张量按相同路径拆开" "每个输入标量都要接收对应位置的种子." :seed)
   (tensor-lab 43 "二元原语的两份返回值" "矩阵与等形矩阵逐点相乘, 第二个矩阵的每一行都是独立参数." :zip)
   (tensor-lab 47 "tmap2 一次生成两组梯度" "互换乘法的左右参数, 查看数值和梯度的形状." :zip)
   (tensor-lab 51 "只下降左侧" "右侧是共享向量. 当首维相等时先成对下降, 不等时进入高阶参数." :left)
   (tensor-lab 54 "只下降右侧" "互换两侧. 观察重复使用的参数收到几项贡献." :right)
   (tensor-lab 57 "向量求和的反向广播" "先与一组权重相乘再沿末轴求和, 回传会逐列分配到乘积." :dot)
   (graph-size 59 "合并反向图的效果" "检验标量与张量两套实现是否给出相同梯度.")
   (storage 62 "嵌套向量与内存顺序" "选中条目, 从值反推从零开始的扁平索引." :index)
   (storage 68 "把 1 到 24 放进同一块存储" "沿用原书 [2 3 4] 的例子, 水平移动一格时偏移增加多少?" :index)
   (storage 71 "切片不复制数组" "从第一片切到第二片, 比较基址与子张量形状." :index)
   (storage 73 "平方循环的步长" "输入、输出都逐项前进, 检查目标单元格的平方." :square)
   (storage 75 "归约循环的两个步长" "每 4 个输入对应一个输出, 下方网格为 [2 3]." :sum)
   (shape-lab 77 "标量原语如何报告输出形状" "基本形状为空向量, 被扩展后外部尺寸不变." :unary)
   (shape-lab 79 "为 sum¹ 预分配存储" "用 shape 函数算出最后一维收缩后的数组长度." :fold)
   (shape-lab 80 "二元扩展的形状" "让一个三阶张量与标量作逐元素乘法, 验证输出尺寸." :binary)
   (storage 82 "用 double 数组承载 store" "在 JVM 的原生 double 数组上执行逐行归约, 高亮对应元素." :sum)])

(defn sigmoid [v] (/ 1.0 (+ 1.0 (Math/exp (- v)))))
(defn leaky-rectify [m] (fn [x] (if (neg? x) (* m x) x)))
(defn softmax [xs]
  (let [m (apply max xs) e (mapv #(Math/exp (- % m)) xs) z (sum e)] (mapv #(/ % z) e)))
(defn cross-entropy [ys ps] (- (sum (map #(* %1 (Math/log (double (max %2 1e-300)))) ys ps))))
(defn l1-loss [ys ps] (sum (map #(abs (- %1 %2)) ys ps)))
(defn- bell [x m s] (/ (Math/exp (* -0.5 (sq (/ (- x m) s)))) (* s (Math/sqrt (* 2 Math/PI)))))
(defn- activation [k name f g]
  (lab k name "滑动 x, 比较函数值和中央差分斜率. 折点处的中央差分不代表可导."
       [["x" -5 5 0.1 1] ["负半轴斜率" 0 1 0.05 0.1]]
       (fn [[x m]]
         (let [f (f m) g (g m) xs (linspace -5 5 101)]
           {:metrics [["f(x)" (f x)] ["g(x)" (g x)] ["g 的差分斜率" (a/finite-difference g x 0.001)]]
            :axes ["x" "激活值"] :lines [["f" (points xs f)] ["g" (points xs g)] ["对照" [[x (f x)] [x (g x)]]]]
            :steps [["比较" (str "x=" (fmt x) " 时两者相差 " (fmt (- (f x) (g x))) ".")]
                    ["负半轴" "负半轴斜率只用于 leaky ReLU, 可将其设成 0 和 1, 分别对照硬截断和恒等映射."]]}))))
(defn- probability-lab [at]
  (lab at "平移 logits 后, Softmax 变了吗" "保留译稿中的代码以供核对. 实算时先减去最大值, 再取指数. 指数外做减法不等价."
       [["第一类得分" -4 6 0.1 2] ["共同平移" -1000 1000 10 0] ["真实类别" 0 2 1 0]]
       (fn [[x c k]]
         (let [v [x 1 0] shifted (mapv #(+ % c) v) p (softmax shifted) t (assoc [0 0 0] k 1)]
           {:metrics [["概率和" (sum p)] ["正确类" (pct (p k))] ["交叉熵" (cross-entropy t p)]]
            :bars (mapv vector ["0" "1" "2"] (softmax v) p) :legend ["平移前" "平移后"] :axes ["类别" "概率"]
            :steps [["稳定计算" (str "令 m=max(x), 计算 exp(xᵢ−m) / Σexp(xⱼ−m). 概率为 " (show p) ".")]
                    ["损失" "采用单样本类别求和形式 −Σ yᵢ log pᵢ. 若再除类别数, 损失和梯度会同比缩小."]]}))))
(def end-models
  [(lab 1 "线性组合如何改变长度" "将向量分解到两个不正交方向." [["系数 u" -3 3 0.1 1] ["系数 v" -3 3 0.1 1] ["夹角" 0 180 1 60 "°"]]
     (fn [[u v a]] (let [phi (Math/toRadians a) x (+ u (* v (Math/cos phi))) y (* v (Math/sin phi))]
       {:metrics [["横坐标" x] ["纵坐标" y] ["长度" (Math/hypot x y)]]
        :equal true :lines [["第一项" [[0 0] [u 0]]] ["第二项" [[u 0] [x y]]] ["合成" [[0 0] [x y]]]] :axes ["x" "y"]
        :steps [["投影" "第二个方向贡献 v cos θ 和 v sin θ."] ["求长" "平方长度为 u²+v²+2uv cos θ. 直角时交叉项消失."]]})))
   (lab 2 "训练分布偏移" "比较两个高斯分布, 观察用旧均值预测新样本的代价." [["新均值" -3 3 0.1 1] ["标准差" 0.3 2 0.1 1]]
     (fn [[m s]] (let [xs (linspace -7 7 141)]
       {:metrics [["训练风险" (sq s)] ["新风险" (+ (sq s) (sq m))]]
        :lines [["训练" (points xs #(bell % 0 s))] ["部署" (points xs #(bell % m s))]] :axes ["x" "密度"]
        :steps [["固定预测" "对均值为 0 的总体用常数 0 作预测."] ["分解" "新总体的均方误差是方差加均值偏移的平方."]]})))
   (lab 3 "从连续打分到二分类" "在十个构造分数上改变分类阈值, 检查漏判和误报." [["阈值" 0 1 0.05 0.5]]
     (fn [[cut]] (let [scores [0.08 0.17 0.32 0.41 0.48 0.55 0.68 0.78 0.85 0.93] y [0 0 0 1 0 1 1 0 1 1]
          f (frequencies (map #(vector %1 (if (>= %2 cut) 1 0)) y scores))
          [tn fp fnn tp] (map #(get f % 0) [[0 0] [0 1] [1 0] [1 1]])]
       {:metrics [["正确率" (pct (/ (+ tp tn) 10))] ["误报" fp] ["漏判" fnn]]
        :table [["真实类别" "判为 0" "判为 1"] ["0" tn fp] ["1" fnn tp]]
        :steps [["打分" (show scores)] ["划界" (str "不低于 " (fmt cut) " 的分数归为 1. 改变阈值不需要重训.")]]})))
   (lab 4 "极端残差怎样影响 L1 和 L2" "把最后一个误差拉大, 比较一次和二次惩罚." [["残差" -6 6 0.1 2]]
     (fn [[x]] (let [xs (linspace -6 6 61)]
       {:lines [["L1" (points xs abs)] ["L2" (points xs sq)] ["当前" [[x (abs x)] [x (sq x)]]]] :axes ["残差" "代价"]
        :metrics [["L1" (l1-loss [0] [x])] ["L2" (sq x)]]
        :steps [["绝对误差" "在零点两侧的斜率大小都是 1."] ["平方误差" (str "在当前残差处的斜率为 " (fmt (* 2 x)) ".")]]})))
   (activation 5 "f 为 ReLU, g 为 leaky ReLU" (constantly (leaky-rectify 0)) leaky-rectify)
   (lab 5 "Sigmoid 和 tanh 的饱和区" "沿横轴移动, 比较两条曲线在原点和远端的斜率." [["x" -8 8 0.1 0]]
        (fn [[x]]
          (let [s (sigmoid x) t (Math/tanh x) xs (linspace -8 8 161)]
            {:lines [["σ" (points xs sigmoid)] ["tanh" (points xs #(Math/tanh %))] ["取值" [[x s] [x t]]]] :axes ["x" "激活值"]
             :metrics [["σ(x)" s] ["tanh(x)" t] ["σ′(x)" (* s (- 1 s))] ["tanh′(x)" (- 1 (sq t))]]
             :steps [["恒等式" (str "2σ(2x) - 1 = " (fmt (dec (* 2 (sigmoid (* 2 x))))) " = tanh(x).")]
                     ["导数" "σ′ = σ(1 - σ), tanh′ = 1 - tanh². 两端都趋近于 0, 传回的梯度随之缩小."]]})))
   (probability-lab 5)
   (lab 6 "二维信号的有效窗口" "在 6 × 6 的像素上移动 3 × 3 的窗口, 查看局部均值." [["起始行" 0 3 1 1] ["起始列" 0 3 1 2]]
     (fn [[i j]] (let [xs (range 6) cells (mapv (fn [x] (mapv #(+ (* 6 x) %) xs)) xs)
       grid (mapv (fn [x] (mapv #(if (and (<= i x (+ i 2)) (<= j % (+ j 2))) 1 0) xs)) xs)]
       {:metrics [["均值" (+ 7 (* i 6) j)] ["输出大小" "4 × 4"]]
        :grid grid :cells cells :legend ["未使用" "当前窗口"]
        :steps [["计算局部输出" "选中九个像素分别乘 1/9 再求和."] ["数位置" "两个轴各有 6−3+1 个起点. 本例步长为 1, 不补零."]]})))
   (lab 7 "上下文窗口能看到哪些词" "对一串示例词使用只看左侧的有限窗口." [["当前位置" 1 8 1 6] ["窗口" 1 6 1 3]]
     (fn [[i n]] (let [words ["张量" "保存" "数据" "函数" "变换" "张量" "梯度" "更新" "参数"] start (max 0 (- i n))]
       {:metrics [["可见词数" (- i start)] ["目标" (words i)]]
        :grid [(mapv #(cond (= % i) 2 (<= start % (dec i)) 1 :else 0) (range 9))] :cells [words] :legend ["遮挡" "上下文" "待预测"]
        :steps [["防止泄漏" "目标位置及以后不能用作输入."] ["取子序列" (str/join " · " (subvec words start i))]]})))
   (lab 8 "温度怎样改变采样分布" "对三个固定得分进行温度缩放, 改变种子重复抽样." [["温度" 0.1 3 0.1 1] ["抽样数" 10 1000 10 100] ["种子" 1 50 1 7]]
     (fn [[t n seed]] (let [p (softmax (mapv #(/ % t) [2 1 0])) r (java.util.Random. seed)
       counts (frequencies (repeatedly n (fn [] (let [u (.nextDouble r)] (cond (< u (p 0)) 0 (< u (+ (p 0) (p 1))) 1 :else 2)))))]
       {:metrics [["最大概率" (pct (first p))] ["熵 (nat)" (cross-entropy p p)]]
        :bars (mapv (fn [i] [(str i) (p i) (/ (get counts i 0) (double n))]) (range 3)) :legend ["理论" "样本"] :axes ["候选项" "比例"]
        :steps [["缩放" "将 logits 除以温度再做 Softmax."] ["抽样" "生成均匀随机数, 查累计概率区间. 每次重新使用指定种子."]]})))
   (lab 9 "估算参数和优化状态的存储" "以单层全连接网络和两组 Adam 状态为例, 不含批数据与运行时开销." [["输入宽度" 16 1024 16 256] ["输出宽度" 16 1024 16 128] ["每数值字节" 2 8 2 4]]
     (fn [[a b n]] (let [k (* (inc a) b) mb (/ (* k n) 1048576.0)]
       {:bars [["权重和偏置" mb] ["梯度" mb] ["两组状态" (* 2 mb)]] :axes ["用途" "MiB"]
        :metrics [["参数数" k] ["合计 MiB" (* 4 mb)]]
        :steps [["矩阵与偏置" "每个输出单元使用输入宽度个权重和一个偏置."] ["额外状态" "训练时再为梯度和两个滑动矩各留同样大小的空间."]]})))
   (check-slope 10 "最后用一次独立计算检验导数" "用差分检验 sigmoid 导数的闭式解." sigmoid #(* (sigmoid %) (- 1 (sigmoid %))) 0)])
(def trans-model
  (lab 1 "同一个表达式的三种记法" "书中 [5 (+ 10 2) 28] 在 Clojure 中本身就是可求值的向量." [["加数" 0 20 1 10] ["另一个加数" 0 20 1 2] ["索引" 0 2 1 1]]
    (fn [[x y i]] (let [t [5 (+ x y) 28]]
      {:metrics [["秩" (a/rank t)] ["元素数" (count t)] ["选中值" (nth t i)]]
       :table [["语言" "表达式"] ["Scheme" (str "(tensor 5 (+ " x " " y ") 28)")] ["Clojure" (str "[5 (+ " x " " y ") 28]")] ["求值" (show t)]]
       :steps [["先求和" (str x " + " y " = " (+ x y))] ["取值" (str "(nth t " i ") = " (nth t i) ". 索引从零开始.")]]}))))
(def units
  {"appa" {:sections [[1 "∇ 究竟做了什么"] [2 "变化率与结构化参数"] [10 "数值原语的局部导数"] [13 "函数复合与链式法则"] [21 "正向与反向累积"] [30 "实部与回传链"] [36 "可微函数"] [38 "遍历参数树"] [48 "梯度状态和种子"] [56 "共享节点的梯度累加"] [63 "加法与指数的回传"] [69 "构造一元和二元原语"] [77 "常用数值原语"]] :models a-models}
   "appb" {:sections [[1 "嵌套向量的代价"] [5 "将节点提升到张量"] [9 "改造梯度种子"] [16 "扩展实部函数"] [21 "扩展的反向路径"] [24 "带回传的原语"] [31 "访问正反向函数"] [40 "二元原语接口"] [44 "两个参数成对下降"] [49 "单侧下降与梯度归并"] [56 "非标量的求和原语"] [60 "连续存储"] [64 "形状和偏移"] [70 "切片与步长"] [76 "形状函数和预分配"] [81 "在 JVM 上实现存储"]] :models b-models}
   "end" {:sections [[1 "数学基础与任务"] [4 "损失函数与激活"] [6 "二维信号与序列"] [8 "生成、资源与检验"]] :models end-models}
   "trans" {:sections [[1 "从书中记法到 Clojure"]] :models [trans-model]}})
