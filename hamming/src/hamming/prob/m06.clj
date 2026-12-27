(ns hamming.prob.m06
  "均匀分布的来由. 区分初态的不确定性, 机械映射, 观察条件和变量选择."
  (:require [hamming.prob.math :refer :all]))

(defn- model [title hint params run] {:title title :hint hint :params params :run run})
(defn- step [a & words] [a (apply str words)])

(defn- blade [d sigma]
  (let [x #(+ 350 (* 105 %))
        y #(- 202 (* 157 (exp (* -0.5 (sq (/ % sigma))))))
        shade (fn [l r color]
                (str "<path d='M " (x l) " 202 "
                     (apply str (map #(str "L " (x %) " " (y %) " ") (linspace l r 100)))
                     "L " (x r) " 202 Z' fill='" color "' opacity='0.86'/>"))]
    (str (shade -3 d "#69e3ca") (shade d 3 "#ffb878")
         "<path d='M 35 202 H 665' stroke='#bdd0e8'/>"
         "<path d='M 350 30 V 202' stroke='#28596b' stroke-width='2' stroke-dasharray='4 4'/>"
         "<path d='M " (x d) " 22 V 202' stroke='#f0f7ff' stroke-width='2'/>"
         "<path d='M " (x d) " 202 l -13 34 h 26 Z' fill='#f0f7ff'/>"
         "<g text-anchor='middle' font-size='15' fill='#e2edf7'>"
         "<text x='" (x d) "' y='257'>刀刃 " (fmt d) " mm</text>"
         "<text x='80' y='38'>左 " (pct (cdf (/ d sigma))) "</text>"
         "<text x='620' y='38'>右 " (pct (cdf (/ (- d) sigma))) "</text></g>")))

(defn- folded [s f x]
  (sum (for [j (range -60 61)] (/ (f (/ (+ j x) s)) s))))
(defn- phase [n a]
  (let [x (* n (Math/log10 a))]
    (- x (Math/floor x))))
(defn- first-digit [n a]
  (long (Math/floor (+ 1.0e-12 (pow 10 (phase n a))))))
(defn- overlap [l r start length]
  (max 0.0 (- (min r (+ start length)) (max l start))))

(def models
  {"6.1"
   (model "让小球落向两边" "假定落点在中心附近按正态分布抖动. 先偏移刀刃, 再减小抖动, 看两侧比例会怎样变."
          [["刀刃相对中心 d" -1 1 0.01 0 "mm"] ["落点标准差 σ" 0.2 0.8 0.02 0.4 "mm"]]
          (fn [[d s]]
            (let [z (/ (double d) s) p (cdf z)]
              {:svg (blade (double d) (double s)) :legend ["落向左侧" "落向右侧"]
               :metrics [["左侧概率" p] ["右侧概率" (- 1 p)] ["局部斜率" (/ (normal z) s) "/mm"]]
               :steps [(step "标准化" "刀刃与落点中心相距 " (fmt z) " 个标准差 (向右为正).")
                       (step "分割面积" "左边区域的概率为 Φ(d/σ) = " (fmt p) ", 右边为 " (fmt (- 1 p)) ".")
                       (step "敏感度" "此时再向右移 0.01 mm, 左侧概率增加约 " (fmt (* 100 (- (cdf (/ (+ d 0.01) s)) p))) " 个百分点. 曲线按峰高缩放.")]})))

   "6.2"
   (model "复算 Pinkham 的模 1 实验" "横坐标是取小数部分后的相位. 让尺度等于 1, 用相位游标核对表中各行. 正态偏差单独列出."
          [["分布尺度 s" 0.25 1.5 0.05 1] ["相位 x" 0 1 0.01 0]]
          (fn [[s x]]
            (let [x (double x) s (double s) xs (linspace 0 1 100)
                  g (partial folded s normal)
                  l (partial folded s #(* 0.5 (exp (- (abs %)))))
                  h (partial folded s #(/ 0.5 (sq (Math/cosh %))))
                  ys (mapv #(% x) [g l h])]
              {:lines [["正态" (points xs g)] ["双边指数" (points xs l)] ["sech²/2" (points xs h)]
                       ["当前相位" [[x (apply min ys)] [x (apply max ys)]]]]
               :axes ["相位" "折叠密度"]
               :metrics [["正态相对 1 的差" (dec (g x))] ["双边指数" (l x)] ["sech²/2" (h x)]]
               :steps [(step "缩放" "先把原密度变成 f(t/" (fmt s) ")/" (fmt s) ", 面积保持 1.")
                       (step "叠加" "对 t = " (fmt x) " + k 求和, 取 k 从 −60 到 60. 正态的 k = 0 项为 " (fmt (/ (normal (/ x s)) s)) ".")
                       (step "核对" "正态合计为 " (format "%.10f" (g x)) ", 双边指数与均匀密度相差 " (fmt (abs (dec (l x)))) ".")]})))

   "6.3"
   (model "幂数列的首位数字" "先观察 2 的幂, 再把底数换成 10. 哪个底数不满足 Weyl 定理的无理数条件?"
          [["底数 a" 2 10 1 2] ["前 N 项" 10 5000 10 100] ["首位数字 d" 1 9 1 1]]
          (fn [[a n d]]
            (let [freq (frequencies (map #(first-digit % a) (range 1 (inc (long n)))))
                  obs #(/ (double (get freq (long %) 0)) n)
                  lo #(Math/log10 %) ref #(- (lo (inc %)) (lo %))]
              {:bars (mapv (fn [j] [(str j) (obs j) (ref j)]) (range 1 10)) :legend ["实测频率" "倒数分布"]
               :metrics [["第 N 项相位" (phase n a)] ["第 N 项首位" (first-digit n a)] ["首位为 d" (obs d)] ["参考概率" (ref d)]]
               :steps [(step "相位" "aᴺ 的有效数字由 frac(N log₁₀ a) 决定. 本项的尾数是 " (fmt (pow 10 (phase n a))) ".")
                       (step "区间" "首位为 " (fmt d) " 对应相位区间 [" (fmt (lo d)) ", " (fmt (lo (inc d))) "), 共命中 " (get freq (long d) 0) " 次.")
                       (step "适用条件" (if (== a 10) "log₁₀ 10 是整数. 每项相位恒为 0, 因而首位总是 1."
                                             (str "log₁₀ " (fmt a) " 是无理数, 长期频率将趋向区间长度 " (fmt (ref d)) ".")))]})))

   "6.4"
   (model "超新星在星期几被看见?" "设事件发生日均匀, 只改变望远镜的工作安排. 观察记录中的星期分布."
          [["工作日检出率" 10 100 5 80 "%"] ["周末检出率" 0 100 5 40 "%"]]
          (fn [[a b]]
            (let [z (+ (* 5 a) (* 2 b)) weekdays ["周一" "周二" "周三" "周四" "周五" "周六" "周日"]
                  p #(/ (double (if (< % 5) a b)) z)]
              {:bars (mapv (fn [j day] [day (/ 1.0 7) (p j)]) (range) weekdays)
               :legend ["实际发生" "已观测记录"]
               :metrics [["检出率" (pct (/ z 700.0))] ["周末发生" (pct (/ 2.0 7))] ["记录中周末占比" (pct (* 2 (p 5)))]]
               :steps [(step "先验" "每个星期几概率相同, 周末占 2/7. 周末发生且被看见的概率是 " (fmt (/ (* 2 b) 700.0)) ".")
                       (step "筛选" "七天的检出率取平均, 得事件被记录的总概率 " (fmt (/ z 700.0)) ".")
                       (step "条件化" "前者除以后者得 " (pct (* 2 (p 5))) ". 只有观察条件也对称时, 记录比例才保持 2/7.")]})))

   "6.5"
   (model "同日生日的二阶偏差" "从第二天挪出一部分概率给第一天, 其他日期保持均匀. 把挪动量减半, 核查相遇概率的增量."
          [["等可能日期 n" 2 365 1 365] ["挪动量占单日比例" -100 100 1 50 "%"]]
          (fn [[n u]]
            (let [p (/ 1.0 n) d (* p 0.01 u) excess #(* 2 (sq (* 0.01 p %))) v (/ (* 2 (sq d)) n)]
              {:lines [["相遇概率增量" (points (linspace -100 100 100) excess)] ["当前" [[u (excess u)]]]]
               :axes ["挪动量 / %" "Q − 1/n"]
               :metrics [["均匀时 Q" p] ["调整后 Q" (+ p (excess u))] ["二阶增量" (excess u)] ["减半后增量" (excess (/ u 2.0))]]
               :steps [(step "扰动" "前两日概率为 " (fmt (+ p d)) " 和 " (fmt (- p d)) ", 扰动和仍为 0.")
                       (step "展开" "两人独立时 Q = Σpᵢ². 两个一次项相消, 只剩 2δ² = " (fmt (excess u)) ".")
                       (step "对照式 (6.5-1)" "B = 2, C = 0, Var(e) = " (fmt v) ". 代入得 n Var(e) = " (fmt (* n v)) ", 此处没有高阶余项.")]})))

   "6.6"
   (model "对哪个变量假设均匀?" "X 是模 1 后的均匀相位, Y = Xᵃ. 把 a 从 2 改为 0.5, 比较平方和开方后的累积概率."
          [["指数 a" 0.25 4 0.05 2] ["门槛 y" 0.01 0.99 0.01 0.25]]
          (fn [[a y]]
            (let [f #(pow % (/ 1.0 a))]
              {:lines [["Y 的分布" (points (linspace 0 1 160) f)] ["均匀分布" [[0 0] [1 1]]] ["同一门槛" [[y y] [y (f y)]]]]
               :axes ["门槛" "累计概率"]
               :metrics [["P(X≤y)" y] ["P(Y≤y)" (f y)] ["Y 在 y 处的密度" (/ (f y) (* a y))]]
               :steps [(step "回到相位" "Xᵃ ≤ " (fmt y) " 等价于 X ≤ " (fmt (f y)) ".")
                       (step "求概率" "相位均匀, 原像区间长度就是概率 " (fmt (f y)) ". 与直接假设 Y 均匀相差 " (fmt (abs (- (f y) y))) ".")
                       (step "求导" "dF/dy = y^(1/a−1)/a = " (fmt (/ (f y) (* a y))) ". 只有 a = 1 时密度处处等于 1.")]})))

   "6.7"
   (model "初态散布跨过多少圈?" "把最终角度简化成一段均匀长度对 1 取模. 整圈平均覆盖所有槽, 尾段只覆盖部分槽."
          [["槽数 K" 6 38 1 38] ["完整圈数 m" 0 40 1 3] ["尾段 f" 0.05 1 0.05 0.4 "圈"] ["起始相位" 0 0.99 0.01 0.1]]
          (fn [[k m f s]]
            (let [u (/ 1.0 k) ks (range (long k))
                  p (fn [i]
                      (let [l (* i u) r (+ l u)]
                        (/ (+ (* m u) (overlap l r s f) (overlap l r (dec s) f)) (+ m f))))
                  ps (mapv p ks) tv (* 0.5 (sum (map #(abs (- % u)) ps)))]
              {:lines [["折叠后" (points ks p)] ["均匀基线" [[0 u] [(dec k) u]]]]
               :axes ["槽号 (从 0 起)" "概率"]
               :metrics [["均匀概率" u] ["最小概率" (apply min ps)] ["最大概率" (apply max ps)] ["总变差距离" tv]]
               :steps [(step "完整圈" "每个槽先得到 " (fmt (* m u)) " 圈的覆盖长度.")
                       (step "尾段" "从相位 " (fmt s) " 再铺 " (fmt f) " 圈, 跨越 1 的部分折回起点. 各槽总长度除以 " (fmt (+ m f)) " 即为概率.")
                       (step "检验" "各槽与 1/K 之差的绝对值求和后减半, 得 " (fmt tv) ". 完整圈越多, 尾段造成的偏差越小.")]})))})

