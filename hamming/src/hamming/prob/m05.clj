(ns hamming.prob.m05
  "连续样本空间. 所有随机试验都使用显示的种子, 概率与模拟结果分别列出."
  (:require [hamming.prob.math :refer :all]
            [clojure.string :as str]))

(def ^:private pi Math/PI)
(def ^:private sea "#69e3ca")
(def ^:private sun "#ffb878")
(def ^:private ink "#91bbff")
(def ^:private pale "#c5d7e6")

(defn- seg [x y a b c]
  (str "<line x1='" (double x) "' y1='" (double y) "' x2='" (double a)
       "' y2='" (double b) "' stroke='" c "' stroke-width='2.8' stroke-linecap='round'/>"))
(defn- dot [x y r c]
  (str "<circle cx='" (double x) "' cy='" (double y) "' r='" (double r) "' fill='" c "'/>"))
(defn- disk [x y r c]
  (str "<circle cx='" (double x) "' cy='" (double y) "' r='" (double r)
       "' stroke='" c "' fill='none' stroke-width='1.5'/>"))
(defn- label [x y c text]
  (str "<text x='" x "' y='" y "' font-size='16' text-anchor='middle' fill='" c "'>" text "</text>"))
(defn- rad [a] (* (/ pi 180) a))
(defn- base [n] (range 1 (inc (long n))))
(defn- step [a & xs] [a (apply str (map fmt xs))])
(defn- model [title hint params run] {:title title :hint hint :params params :run run})
(defn- harmonic [n] (sum (map #(/ 1.0 %) (base n))))
(defn- recip [b z] (/ 1.0 (* z (ln b))))
(defn- flatprod [b z] (/ (- (* b (ln b)) (* (dec b) (ln z))) (sq (dec b))))
(defn- flatcdf [b z] (/ (- (* b (ln b) (dec z)) (* (dec b) (+ 1 (* z (dec (ln z)))))) (sq (dec b))))

(defn- discrete-products [m]
  ;; Midpoints in [1,10), using one exact integer ratio for each boundary test.
  (let [m (long m) denom (* 4 m m) d (long-array 10)]
    (dotimes [i m]
      (let [x (+ (* 2 m) (* 9 (inc (* 2 i))))]
        (dotimes [j m]
          (let [y (+ (* 2 m) (* 9 (inc (* 2 j))))
                z (* x y) digit (quot z (if (>= z (* 10 denom)) (* 10 denom) denom))]
            (aset-long d digit (inc (aget d digit)))))))
    (vec d)))
(def ^:private counts (memoize discrete-products))

(defn- rel-at [b n x]
  ;; Relative deviation on log mantissas. Harmonics of a wrapped sum
  ;; are powers of the first factor's harmonics. Use exact h₁,h₂.
  (let [t (ln b) z (pow b x)]
    (case (long n)
      1 (- (/ (* z t) (dec b)) 1.0)
      2 (- (* z t (flatprod b z)) 1.0)
      (* 2 (sum (for [k (base 50)
                      :let [w (* 2.0 pi k) u (/ w t)]]
                  (* (pow (inc (sq u)) (* -0.5 n))
                     (Math/cos (+ (* w x) (* n (Math/atan u)))))))))))

(def models
  {"5.1"
   (model "无穷多项怎样分完概率" "增加截断位置 N, 比较前 N 个整数收到的总概率与尾部余量."
          [["截到 N" 2 100 1 10]]
          (fn [[n]]
            (let [ps (map #(/ 6.0 (sq (* pi %))) (base n)) a (sum ps)]
              {:metrics [["第 N 项" (last ps)] ["累计质量" a] ["尾部质量" (- 1 a)]]
               :steps [(step "赋权" "p(N) = 6/(πN)² = " (fmt (last ps)))
                       (step "求和" "前 " n " 项之和为 " (fmt a) ".")
                       (step "补足" "总和由 Basel 公式确定为 1, 所以还差 " (fmt (- 1 a)) ".")]
               :axes ["整数 k" "累计概率"]
               :lines [["部分和" (mapv vector (range 0 (inc n)) (reductions + 0.0 ps))]
                       ["极限" [[0 1] [n 1]]]]})))

   "5.2"
   (model "同一区间上的两种赋权" "拖动右端点, 比较直接量长度和按递增密度积分得到的概率."
          [["右端 x" 0.05 1 0.05 0.5]]
          (fn [[x]]
            {:metrics [["均匀分布" x] ["密度 2t" (sq x)] ["差" (- x (sq x))]]
             :steps [(step "均匀" "∫₀ˣ 1 dt = " (fmt x))
                     (step "加权" "∫₀ˣ 2t dt = x² = " (fmt (sq x)) ". 两个密度在整个区间的积分均为 1.")]
             :lines [["F(x) = x" [[0 0] [1 1]]] ["F(x) = x²" (points (linspace 0 1 48) sq)]
                     ["概率差" [[x (sq x)] [x x]]]] :axes ["右端点" "累计概率"]}))

   "5.2-1"
   (model "沿岸夹角和离岸距离" "看绿色路程的纵向投影. 蓝线为均匀随机方向下的平均离岸距离."
          [["岸线夹角" 0 90 1 45 "°"] ["路程" 0.5 3 0.1 1 "km"]]
          (fn [[z r]]
            (let [t (rad z) y (* r (Math/sin t)) avg (/ (* 2 r) pi)
                  x (+ 95 (* 195 (Math/cos t))) h (- 226 (* 195 (Math/sin t)))]
              {:metrics [["当次距离" y "km"] ["平均距离" avg "km"]]
               :steps [(step "投影" "r sin θ = " (fmt y) " km")
                       (step "积分" "角度密度为 2/π, 对投影积分得 2r/π = " (fmt avg) " km.")]
               :svg (str (seg 32 226 652 226 pale) (seg 40 101.86 652 101.86 ink)
                         (seg 95 226 x h sea) (seg x h x 226 sun) (dot x h 5 sea)
                         (label 495 89 ink (str "均值  " (fmt avg) " km"))
                         (label 495 152 sun (str "本次  " (fmt y) " km")) (label 495 251 pale "河岸"))})))

   "5.2-2"
   (model "第二步能回到岸边吗" "固定第一步与河岸的夹角. 第二步长度相同且朝向均匀. 绿色弧对应可到达河岸的方向."
          [["第一步夹角" 0 90 1 30 "°"]]
          (fn [[z]]
            (let [t (rad z) a (* 100 (Math/cos t)) y (+ 124 (* 100 (Math/sin t)))
                  prob (/ (- 90.0 z) 180.0)]
              {:metrics [["可行弧" (* 2 (- 90 z)) "°"] ["条件概率" prob] ["平均概率" 0.25]]
               :steps [(step "方向" "第一步与河岸的夹角为 " z "°, 回程扇区半角等于它的余角 " (- 90 z) "°.")
                       (step "条件化" "整圈均匀, 故 P = (90°−θ)/180° = " (fmt prob) ". 若沿用书中 z/π, z 应取与法线的夹角.")
                       (step "再平均" "第一步的夹角均匀, 平均条件概率为 (1/2 + 0)/2 = 1/4.")]
               :svg (str (disk 240 124 100 ink) (seg 28 y 663 y pale)
                         (seg 240 124 (- 240 a) y sun) (seg 240 124 (+ 240 a) y sun)
                         (apply str (for [k (range 72)
                                          :let [w (rad (* 5 k))]]
                                      (dot (+ 240 (* 100 (Math/cos w))) (+ 124 (* 100 (Math/sin w))) 2
                                           (if (>= (Math/sin w) (Math/sin t)) sea ink))))
                         (dot 240 124 4 sea) (label 515 83 sea (str "回岸  " (pct prob))) (label 515 252 pale "河岸"))})))

   "5.2-3"
   (model "两次切割与成三角形区域" "改变 x 和 y. 白点必须严格落入两个绿色三角形之一, 三段才能围成三角形."
          [["断点 x" 0 1 0.01 0.33] ["断点 y" 0 1 0.01 0.67]]
          (fn [[x y]]
            (let [a (min x y) b (max x y) sizes [a (- b a) (- 1 b)] m (apply max sizes)
                  u (+ 348 (* 300 a)) v (+ 348 (* 300 b))]
              {:metrics [["最长段" m] ["可成三角形" (if (< m (- 0.5 1e-12)) "是" "否")] ["成功概率" 0.25]]
               :steps [(step "排序取差" (str/join " + " (map fmt sizes)) " = 1")
                       (step "检验" "其他两段合计 " (fmt (- 1 m)) ", 要严格超过 " (fmt m) ".")
                       (step "面积" "每个可行三角区面积 ½ × ½ × ½ = ⅛, 两个合计 ¼.")]
               :svg (str "<rect x='52' y='24' width='216' height='216' fill='none' stroke='#93a9ba'/>"
                         "<path d='M52 132 H160 V24 Z M160 240 V132 H268 Z' fill='#138477'/>"
                         (dot (+ 52 (* 216 x)) (- 240 (* 216 y)) 5 "white")
                         (label 274 256 pale "x") (label 34 24 pale "y")
                         (seg 348 126 u 126 sea) (seg u 126 v 126 sun) (seg v 126 648 126 ink)
                         (dot u 126 5 pale) (dot v 126 5 pale)
                         (label 498 91 pale "三段长度")
                         (label 498 168 pale (str/join "     " (map fmt sizes))))})))

   "5.2-4"
   (model "Buffon 针的相交边界" "改变针长, 方向和中心到最近直线的距离. 绿色为整根针, 橙色表示纵向半投影."
          [["针长 L" 0.1 1 0.05 0.8] ["方向" 0 180 1 50 "°"] ["中心距离" 0 0.5 0.01 0.2] ["书中试验次数" 100 500 100 500]]
          (fn [[l z x n]]
            (let [hits ({100 43 200 87 300 142 400 192 500 246} (long n))
                  h (if (== z 180) 0.0 (* 0.5 l (Math/sin (rad z)))) w (* 74 l (Math/cos (rad z)))
                  cy (- 180 (* 148 x)) p (/ (* 2 l) pi)]
              {:metrics [["投影半长" h] ["相交" (if (< x (- h 1.0e-12)) "是" "否")] ["理论概率" p] ["书中 π 估计" (/ (* 1.6 n) hits)]]
               :steps [(step "给定角度" "L sin θ / 2 = " (fmt h) ", 与 x = " (fmt x) " 比较. 相切按边界处理.")
                       (step "积分" "对 θ 从 0 到 π 求面积得 L = " (fmt l) ".")
                       (step "面积比" "整个区域面积为 π/2, 所以 P = 2L/π = " (fmt p) ".")
                       (step "反推 π" "书中固定 L = 0.8, 在 " n " 次中有 " hits " 次相交, 得 1.6 × " n "/" hits " ≈ " (fmt (/ (* 1.6 n) hits)) ".")]
               :svg (str (seg 32 32 668 32 pale) (seg 32 180 668 180 pale)
                         (seg (- 220 w) (+ cy (* 148 h)) (+ 220 w) (- cy (* 148 h)) sea)
                         (seg 220 cy 220 (+ cy (* 148 h)) sun) (dot 220 cy 5 pale)
                         (label 494 82 sea (str "L = " (fmt l) "    θ = " z "°"))
                         (label 494 121 sun (str "x = " (fmt x) "    h = " (fmt h)))
                         (label 494 231 pale (str "原表命中  " hits " / " (fmt n))))})))

   "5.2-5"
   (model "四分之一圆的落点" "同一种子保留同一批样本的前缀. 绿色点落在圆内. 改变试验数看估计怎样波动."
          [["试验数" 100 1000 100 1000] ["种子" 1 50 1 7]]
          (fn [[n seed]]
            (let [r (rng seed) pts (vec (repeatedly (long n) #(let [x (r) y (r)] [x y (<= (+ (sq x) (sq y)) 1)])))
                  k (count (filter last pts)) est (/ (* 4.0 k) n) p (/ pi 4)
                  hits ([0 82 160 245 323 407 482 557 636 707 788] (quot (long n) 100))]
              {:metrics [["圆内" k] ["π 估计" est] ["书中 π 估计" (/ (* 4.0 hits) n)] ["计数标准差" (sqrt (* n p (- 1 p)))]]
               :steps [(step "面积比" "圆内概率为 π/4, 理论命中 " (fmt (* n p)) " 次.")
                       (step "反推" "本次模拟命中 " k " 次, π ≈ 4 × " k "/" n " = " (fmt est) ".")
                       (step "原表对比" "书中 " n " 次命中 " hits " 次, 与独立模拟相差 " (abs (- hits k)) " 次.")]
               :svg (str "<rect x='65' y='20' width='230' height='230' fill='none' stroke='#698197'/><path d='M65 20 A230 230 0 0 1 295 250' fill='none' stroke='#dcecf8'/>"
                         (apply str (for [[x y in] pts] (dot (+ 65 (* 230 x)) (- 250 (* 230 y)) 1.85 (if in sea sun))))
                         (label 480 110 sea (str "圆内  " k)) (label 480 149 sun (str "圆外  " (- n k)))
                         (label 480 191 pale (str "π ≈ " (fmt est))))})))

   "5.2-6"
   (model "单位区间的矩与离散近似" "比较等宽分箱的中点近似和精确积分. 箱数翻倍后, 方差误差缩小为原来的四分之一."
          [["区间长度 L" 0.5 3 0.1 1] ["分箱数 n" 2 20 1 8]]
          (fn [[l n]]
            (let [mu (* 0.5 l) v (/ (sq l) 12.0) micro (/ v (sq n))]
              {:metrics [["均值" mu] ["精确方差" v] ["中点近似" (- v micro)]]
               :steps [(step "取均值" "∫₀ᴸ x dx/L = L/2 = " (fmt mu))
                       (step "算方差" "E[X²]−μ² = L²/3−L²/4 = " (fmt v))
                       (step "检查粒度" "忽略各箱内部的方差 L²/(12n²) = " (fmt micro) ".")]
               :axes ["箱号" "对总方差的贡献"]
               :bars (mapv (fn [i] [(str i) (/ (sq (- (* l (/ (- i 0.5) n)) mu)) (double n))]) (base n))})))

   "5.3"
   (model "概率密度与区间质量" "改变区间两端和指数 a, 在 F(x) = xᵃ 上读出两点的纵坐标之差."
          [["左端" 0 0.45 0.05 0.2] ["右端" 0.5 1 0.05 0.8] ["指数 a" 0.5 4 0.25 2]]
          (fn [[l h a]]
            (let [f #(pow % a)]
              {:metrics [["F(l)" (f l)] ["F(h)" (f h)] ["区间概率" (- (f h) (f l))]]
               :steps [(step "密度" "对 F 求导得到 p(x) = " (fmt a) " × x^(" (fmt (dec a)) "), 0 < x < 1.")
                       (step "求差" (fmt (f h)) " − " (fmt (f l)) " = " (fmt (- (f h) (f l))))]
               :lines [["累计概率" (points (linspace 0 1 80) f)]
                       ["差值" [[l (f l)] [h (f l)] [h (f h)]]]]
               :axes ["x" "F(x)"]})))

   "5.3-1"
   (model "同一个分位数, 三种弦" "令 d 为临界弦心距, 默认 d = ½ 对应内接等边三角形. 线段下方的数字显示随机弦长."
          [["临界弦心距 d" 0.1 0.9 0.05 0.5] ["分位数 u" 0.01 0.99 0.01 0.4]]
          (fn [[d u]]
            (let [p (/ (* 2 (Math/asin d)) pi)]
              {:metrics [["半径均匀" d] ["端点均匀" p] ["面积均匀" (sq d)]]
               :steps [(step "半弦长" "弦心距小于 d 时, 全弦长超过 " (fmt (* 2 (sqrt (- 1 (sq d))))) ".")
                       (step "半径与端点" "均匀距离直接给出 d. 端点模型的距离为 sin(πu/2), 因此 P = 2 asin(d)/π = " (fmt p) ".")
                       (step "面积" "半径 d 的圆盘占比为 d² = " (fmt (sq d)) ".")]
               :svg (apply str
                           (for [[cx dist title] [[120 u "半径"] [350 (Math/sin (* pi u 0.5)) "端点"] [580 (sqrt u) "面积"]]
                                 :let [w (sqrt (- 1 (sq dist))) y (- 114 (* 93 dist)) c (if (< dist d) sea sun)]]
                             (str (disk cx 114 93 pale) (disk cx 114 (* 93 d) ink)
                                  (seg cx 114 cx y c) (seg (- cx (* 93 w)) y (+ cx (* 93 w)) y c)
                                  (dot cx y 4 c) (dot cx 114 2 pale)
                                  (label cx 245 c (str title "   " (fmt (* 2 w)))))))})))

   "5.3-2"
   (model "取点窗口改变了答案" "最长边和次长边两种坐标法使用不同的面积测度. 再和矩形内独立抽取三点的实验比较."
          [["矩形长宽比" 1 15 1 1] ["试验数" 200 4000 200 1000] ["种子" 1 100 1 10]]
          (fn [[w n seed]]
            (let [r (rng seed) pos #(vector (* w (r)) (r))
                  dist (fn [[x y] [u v]] (+ (sq (- x u)) (sq (- y v))))
                  trial (fn [] (let [a (pos) b (pos) c (pos)
                                     [x y z] (sort [(dist a b) (dist a c) (dist b c)])]
                                 (if (> z (+ x y)) 1 0)))
                  q (/ (sum (repeatedly (long n) trial)) n)
                  a (/ (/ pi 8) (- (/ pi 3) (/ (sqrt 3) 4)))
                  b (/ (/ pi 4) (+ (/ pi 6) (/ (sqrt 3) 4)))]
              {:metrics [["最长边法" a] ["次长边法" b] ["矩形样本" q]]
               :steps [(step "两种面积比" "第一种为 (π/8)/(π/3−√3/4). 第二种按锐角区加钝角区重算为 (π/4)/(π/6+√3/4), 可核对印刷误差.")
                       (step "样本判定" "比较最长边平方与另两边平方和, 前者较大即钝角.")
                       (step "固定形状" "长宽比 " w " 下抽取 " n " 组, 频率 " (pct q) ". 同比例缩放不会改变角度.")]
               :bars [["固定最长边" a] ["固定次长边" b] ["矩形抽样" q]]})))

   "5.3-3"
   (model "让无穷期望从有限模型里显现" "取 N 个离散点, 或把连续阈值限制为 a = 1−1/N. 两条曲线都只计终止前的次数."
          [["离散点数 N" 2 180 1 30]]
          (fn [[n]]
            (let [continuous #(- (/ (ln %) (- 1.0 (/ 1.0 %))) 1) a (- 1.0 (/ 1.0 n))]
              {:metrics [["离散期望" (dec (harmonic n))] ["截断上限 a" a] ["连续截断期望" (continuous n)]]
               :steps [(step "离散求和" "各点等可能, E = H_N − 1 = " (fmt (dec (harmonic n))) ".")
                       (step "连续积分" "积分 −ln(1−a)/a 包含终止试验, 再减 1 得 " (fmt (continuous n)) ".")
                       (step "增大 N" "两者都随 ln N 增长, 当前 ln N = " (fmt (ln n)) ".")]
               :axes ["N" "终止前的期望次数"]
               :lines [["离散" (mapv vector (range 2 (inc n)) (rest (reductions + 0.0 (map #(/ 1.0 %) (range 2 (inc n))))))]
                       ["连续截断" (points (range 2 (inc n)) continuous)]]})))

   "5.4"
   (model "用两只圆夹住高斯积分" "放大正方形半边长. 看内外圆对 I² 的夹逼怎样收紧."
          [["半边长 N" 0.1 4 0.1 1.5]]
          (fn [[n]]
            (let [bound #(* 2 pi (- 1 (exp (* -0.5 (sq %)))))
                  exact #(* 2 pi (sq (dec (* 2 (cdf %))))) xs (linspace 0 n 70)]
              {:lines [["内切圆" (points xs bound)] ["正方形" (points xs exact)]
                       ["外接圆" (points xs #(bound (* (sqrt 2) %)))]]
               :axes ["半边长" "积分平方"]
               :metrics [["下界" (bound n)] ["I²(N)" (exact n)] ["上界" (bound (* (sqrt 2) n))]]
               :steps [(step "半径" "两圆半径分别是 " (fmt n) " 和 " (fmt (* n (sqrt 2))) ".")
                       (step "面积积分" "积分 2πr exp(−r²/2) 至圆周, 得 2π(1−exp(−r²/2)).")
                       (step "取根" "两界趋向 2π. 当前 I(N) ≈ " (fmt (sqrt (exact n))) ", 极限为 " (fmt (sqrt (* 2 pi))) ".")]})))

   "5.4-1"
   (model "Herschel 的旋转检验" "固定半径, 在圆上转动角度. 让两个坐标的标准差不等, 检查圆对称性何时破坏."
          [["σx" 0.5 2 0.1 1] ["σy" 0.5 2 0.1 1] ["方向" 0 180 1 45 "°"]]
          (fn [[a b z]]
            (let [f (if (== a b)
                      (constantly (/ (exp (/ -0.5 (sq a))) (* 2 pi (sq a))))
                      (fn [u] (/ (* (normal (/ (Math/cos (rad u)) a)) (normal (/ (Math/sin (rad u)) b))) a b)))]
              {:metrics [["轴向密度" (f 0)] ["当前密度" (f z)] ["圆对称" (if (== a b) "是" "否")]]
               :steps [(step "独立" "在单位圆上将两坐标的一维密度相乘, 得 " (fmt (f z)) ".")
                       (step "分离常数" "K₁ = −1/σx² = " (fmt (/ -1 (sq a))) ", K₂ = " (fmt (/ -1 (sq b))) ".")
                       (step "积分" "K₁ = K₂ = K 时, p′/p = K·x 给出 p(x) ∝ exp(Kx²/2), 乘积仅依赖半径.")]
               :lines [["密度" (points (range 181) f)] ["当前方向" [[z (f z)]]] ["零线" [[0 0] [180 0]]]] :axes ["方向 / °" "联合密度"]})))

   "5.4-2"
   (model "从圆环求平均半径" "看半径密度与半径乘密度, 注意均值积分只在正半轴上进行."
          [["标准差 σ" 0.5 3 0.1 1] ["截断半径 / σ" 0.5 5 0.1 3]]
          (fn [[s t]]
            (let [f #(* (/ % (sq s)) (exp (* -0.5 (sq (/ % s)))))
                  xs (linspace 0 (* s t) 80) d (* s (sqrt (/ pi 2)))
                  integral (- (* d (dec (* 2 (cdf t)))) (* s t (exp (* -0.5 (sq t)))))]
              {:metrics [["半径均值" d] ["截断积分" integral] ["圈内概率" (- 1 (exp (* -0.5 (sq t))))]]
               :lines [["f(r)" (points xs f)] ["r f(r)" (points xs #(* % (f %)))]] :axes ["半径" "函数值"]
               :steps [(step "圆环" "面密度乘周长 2πr 得 r/σ² × exp(−r²/(2σ²)).")
                       (step "分部积分" "截至 " (fmt (* s t)) ", ∫ r f(r)dr ≈ " (fmt integral) ".")
                       (step "核对系数" "正半轴的高斯积分为整个积分的一半, 故均值 σ√(π/2) = " (fmt d) ".")]})))

   "5.4-3"
   (model "两个独立样本的距离" "将坐标差折叠到正半轴, 与上一个例子的圆盘半径作比较."
          [["共同标准差" 0.3 3 0.1 1] ["距离门槛" 0.1 3 0.1 1]]
          (fn [[s d]]
            (let [t (* (sqrt 2) s) f #(/ (* 2 (normal (/ % t))) t)]
              {:metrics [["差的标准差" t] ["距离期望" (/ (* 2 s) (sqrt pi))] ["门槛内" (dec (* 2 (cdf (/ d t))))]]
               :steps [(step "作差" "X−Y 的方差为 2σ² = " (fmt (* 2 (sq s))) ".")
                       (step "折叠" "绝对值把两半密度叠加, E|X−Y| = 2σ/√π.")
                       (step "门槛" "算对称区间的概率 2Φ(d/(√2σ))−1, d = " (fmt d) ".")]
               :lines [["距离密度" (points (linspace 0 (max d (* 4 t)) 90) f)] ["门槛" [[d 0] [d (f d)]]]]
               :axes ["距离" "密度"]})))

   "5.5"
   (model "50 个物理常数的首位数字" "柱高分别给出原表观察数与未取整的理论频数. 改动数字, 对比它们相差多少."
          [["首位 d" 1 9 1 1]]
          (fn [[d]]
            (let [obs [0 16 11 2 5 6 4 2 1 3] p #(Math/log10 (+ 1 (/ 1.0 %))) actual (obs (long d))]
              {:metrics [["首位概率" (p d)] ["观察数" actual] ["偏差" (- actual (* 50 (p d)))]]
               :steps [(step "对数区间" "log₁₀(" (inc d) ")−log₁₀(" d ") = " (fmt (p d)))
                       (step "期望频数" "概率乘 50 得 " (fmt (* 50 (p d))) ". 样本有限, 频数不必吻合.")]
               :bars (mapv (fn [i] [(str (when (== i d) "•") i) (obs i) (* 50 (p i))]) (base 9))
               :legend ["观察" "倒数分布"]})))

   "5.5-1"
   (model "乘积的三个原像区域" "以独立均匀尾数为例. 绿色是直接落入的区域, 橙色与蓝色是移位后落入的区域."
          [["进制 b" 2 16 1 10] ["门槛占区间" 5 95 5 40 "%"]]
          (fn [[b pctz]]
            (let [z (+ 1 (* 0.01 pctz (dec b))) xs (mapv #(+ 1 (* (- % 0.5) (/ (double (dec b)) 20))) (base 20))
                  a (/ (+ (* z (ln z)) 1 (- z)) (sq (dec b))) c (flatcdf b z)]
              {:grid (mapv (fn [y] (mapv (fn [x] (let [u (* x y)]
                                                   (cond (< u z) 1 (< u b) 0 (< u (* b z)) (if (< x z) 2 3) :else 0))) xs)) (reverse xs))
               :legend ["区间外" "直接" "移位且 x < z" "移位且 x ≥ z"]
               :metrics [["门槛 z" z] ["直接" a] ["累计" c]]
               :steps [(step "直接" "xy < z 的归一化面积为 (z ln z−z+1)/(b−1)² = " (fmt a) ".")
                       (step "移位" "b ≤ xy < bz 的两块面积占 " (pct (- c a)) ".")
                       (step "微分" "累计概率对 z 求导得当前密度 " (fmt (flatprod b z)) ". 网格只展示区域轮廓.")]})))

   "5.5-2"
   (model "分块积分仍给出倒数密度" "固定第二因子的倒数密度, 让第一因子的累计分布为 ((x−1)/9)ᵃ."
          [["指数 a" 0.5 4 0.25 1] ["尾数 z" 1 10 0.1 4]]
          (fn [[a z]]
            (let [f #(pow (/ (dec %) 9.0) a) r #(recip 10 %) g #(* (r %) (f %)) xs (linspace 1 10 90)]
              {:metrics [["直接项" (g z)] ["移位项" (- (r z) (g z))] ["合计" (r z)]]
               :steps [(step "消项" "代入 1/(y ln 10), 两段都留下公共因子 1/(z ln 10).")
                       (step "相加" "权重 " (fmt (f z)) " 与 " (fmt (- 1 (f z))) " 互补, 因此合计不随 a 变.")]
               :lines [["直接" (points xs g)] ["移位" (points xs #(- (r %) (g %)))] ["合计" (points xs r)] ["读数" [[z (r z)]]]]
               :axes ["z" "尾数密度"]})))

   "5.5-3"
   (model "移位和不移位" "规定 xy ≥ b 需要移位. 比较普通均匀与对数均匀两种输入."
          [["进制 b" 2 16 1 10]]
          (fn [[b]]
            (let [a (/ (+ (* b (ln b)) 1 (- b)) (sq (dec b)))]
              {:metrics [["平坦输入移位" (- 1 a)] ["倒数输入移位" 0.5]]
               :steps [(step "平坦输入" "双曲线下方积分给的是不移位概率 (b ln b−b+1)/(b−1)² = " (fmt a) ".")
                       (step "倒数输入" "两个对数在单位方形内均匀, 和大于等于 1 的三角形占一半.")]
               :bars [["平坦输入" a (- 1 a)] ["倒数输入" 0.5 0.5]] :legend ["不移位" "移位"]})))

   "5.5-4"
   (model "商的归一化与密度" "商小于 1 时乘以基数. 让分子均匀, 比较均匀分母及倒数分布分母."
          [["进制 b" 2 16 1 10] ["门槛位置" 5 95 5 40 "%"]]
          (fn [[b u]]
            (let [z (+ 1 (* 0.01 u (dec b))) xs (linspace 1 b 90)
                  f #(/ (+ (* b (dec (sq %))) (- (sq b) (sq %))) (* 2.0 (sq %) (sq (dec b))))]
              {:metrics [["尾数 z" z] ["均匀分母密度" (f z)] ["倒数分母密度" (recip b z)]]
               :steps [(step "均匀分母" "两段积分的分子分别为 b(z²−1) 与 b²−z², 合除 2z²(b−1)² 得 " (fmt (f z)) ".")
                       (step "倒数分母" "分母密度消去雅可比里的 x, 合计为 1/(z ln b) = " (fmt (recip b z)) ".")]
               :lines [["均匀分母" (points xs f)] ["倒数分母" (points xs #(recip b %))]
                       ["当前差" [[z (f z)] [z (recip b z)]]]] :axes ["尾数" "密度"]})))

   "5.6"
   (model "多少个因子开始接近倒数分布" "将等可能尾数与倒数尾数混合. 只要至少一个因子来自倒数分布, 结果就落在倒数分布中."
          [["单次取平坦分布概率 p" 0.1 1 0.05 0.8] ["因子个数" 1 20 1 5]]
          (fn [[p n]]
            (let [w (pow p n)]
              {:metrics [["全平坦分量权重" w] ["已知倒数分量权重" (- 1 w)]]
               :steps [(step "独立选择" "所有因子都走平坦分支的概率为 pⁿ = " (fmt w) ".")
                       (step "保持性" "剩余 " (pct (- 1 w)) " 的混合分量已知服从倒数分布. 全平坦分量自身也可能逼近它.")]
               :lines [["全平坦分量" (points (base n) #(pow p %))]
                       ["含倒数分量" (points (base n) #(- 1 (pow p %)))]] :axes ["因子数" "混合权重"]})))

   "5.6-1"
   (model "两个平坦因子相乘" "观察直接积分与移位积分怎样相加为一条对数曲线."
          [["基数 b" 2 16 1 10] ["尾数位置" 0 100 5 50 "%"]]
          (fn [[b u]]
            (let [z (+ 1 (* 0.01 u (dec b))) t (/ (ln z) (sq (dec b))) xs (linspace 1 b 70)]
              {:metrics [["尾数 z" z] ["两因子密度" (flatprod b z)] ["倒数密度" (recip b z)]]
               :steps [(step "第一段" "∫₁ᶻ dx/x 除以 (b−1)² 得 " (fmt t) ".")
                       (step "第二段" "∫ᶻᵇ b dx/x 除以 (b−1)² 得 " (fmt (- (flatprod b z) t)) ".")]
               :lines [["两个平坦因子" (points xs #(flatprod b %))] ["倒数" (points xs #(recip b %))]
                       ["当前位置" [[z (flatprod b z)]]]] :axes ["尾数 z" "密度"]})))

   "5.6-2"
   (model "最大相对偏差会放大吗" "在十进制下设 g 为平坦与倒数密度的混合, 再乘一个独立平坦因子. 图中横轴为尾数的对数."
          [["平坦权重" 0 100 5 70 "%"]]
          (fn [[w]]
            (let [line (fn [n] (points (linspace 0 1 200) #(* 0.01 w (rel-at 10 n %))))
                  maxd (fn [n] (apply max (map #(abs (second %)) (line n))))]
              {:metrics [["乘前距离" (maxd 1)] ["乘后距离" (maxd 2)]]
               :steps [(step "分解" "相对偏差为平坦项相对偏差的 " w "%, 倒数项不增加误差.")
                       (step "取上界" "乘法把偏差变成加权平均, 绝对值不会超过乘前的 " (fmt (maxd 1)) ". 图中含端点单侧极限.")]
               :lines [["乘前" (line 1)] ["乘后" (line 2)]] :axes ["log₁₀ z" "相对偏差"]})))

   "5.6-3"
   (model "核查连乘收敛表" "从 1 个平坦因子加到 4 个. 对数尾数小数部分相加, 可用周期卷积计算密度."
          [["因子个数" 1 8 1 4] ["基数" 2 16 1 10]]
          (fn [[n b]]
            (let [e (points (linspace 0 1 300) #(rel-at b n %)) d (apply max (map #(abs (second %)) e))
                  d1 (rel-at b 1 1)]
              {:metrics [["估计距离" d] ["初始距离" d1] ["剩余比例" (pct (/ d d1))]]
               :steps [(step "初始值" "平坦尾数密度 1/(b−1), 故初始最大偏差为 b ln b/(b−1)−1 = " (fmt d1) ".")
                       (step "连乘" "对数尾数做模 1 加法. 前两项用解析解, 其余取 50 个傅里叶谐波近似周期卷积.")
                       (step "测距" "在 301 个点比较 |h/r−1|, 最大值约为 " (fmt d) ".")]
               :lines [["相对偏差" e] ["倒数分布基线" [[0 0] [1 0]]]] :axes ["logᵦ z" "相对偏差"]})))

   "5.6-4"
   (model "中点枚举与连续积分" "档位 1, 2, 3 分别对应 9, 99, 999 个等长区间. 用精确整数比较首位数字分界线."
          [["划分档位" 1 3 1 1] ["首位数字" 1 9 1 1]]
          (fn [[i d]]
            (let [m ([9 99 999] (dec (long i))) ns (counts m) obs #(/ (ns (long %)) (sq m))
                  thy #(- (flatcdf 10 (inc %)) (flatcdf 10 %))]
              {:bars (mapv (fn [j] [(str j) (obs j) (thy j)]) (base 9)) :legend ["枚举" "积分"]
               :metrics [["有序组合" (* m m)] ["命中" (ns (long d))] ["枚举频率" (obs d)] ["理论值" (thy d)]]
               :steps [(step "网格" "各因子从 [1,10) 中取 " m " 个区间中点, 组合总数应为 " (long (sq m)) ".")
                       (step "分组" "乘积若达到 10 就除以 10, 再统计首位为 " d " 的组合.")
                       (step "积分核对" "h 在 [" d "," (inc d) ") 的积分为 " (fmt (thy d)) ", 与枚举相差 " (fmt (abs (- (thy d) (obs d)))) ".")]})))

   "5.7"
   (model "等候时间能否分段?" "把观测期拆成前后两段. 固定总长度, 观察无事件概率如何相乘."
          [["每小时事件率 a" 0.1 3 0.1 1] ["总时长 t" 0.2 4 0.1 1 "h"] ["前段占比" 0 100 1 40 "%"]]
          (fn [[a t r]]
            (let [s (* t 0.01 r) u (- t s) f #(exp (* (- a) %))]
              {:lines [["无事件概率" (points (linspace 0 t 90) f)]
                       ["切分时刻" [[s (f s)]]] ["终点" [[t (f t)]]]] :axes ["时长 / h" "P₀"]
               :metrics [["前段" (f s)] ["后段" (f u)] ["全程" (f t)]]
               :steps [(step "分段" "两段平均事件数为 " (fmt (* a s)) " 与 " (fmt (* a u)) ".")
                       (step "独立" "两个区间都没有事件的概率为 " (fmt (f s)) " × " (fmt (f u)) " = " (fmt (* (f s) (f u))) ".")
                       (step "合并" "按恒定率直接算 e^(−at) = " (fmt (f t)) ", 与分割位置无关.")]})))

   "5.7-1"
   (model "正弦运动的驻留时间" "拖动观测带靠近振幅端点. 时间均匀取样, 同样宽的带内会留下更多位置样本."
          [["观测带中心" -1 1 0.01 0.8] ["带宽" 0.02 0.8 0.02 0.2]]
          (fn [[c w]]
            (let [l #(max -1.0 (- % (/ w 2.0))) r #(min 1.0 (+ % (/ w 2.0)))
                  dt #(- (Math/asin (r %)) (Math/asin (l %))) f #(/ (dt %) pi)]
              {:lines [["在带内的概率" (points (linspace -1 1 200) f)] ["当前位置" [[c (f c)]]]]
               :axes ["带中心" "概率"]
               :metrics [["实际带宽" (- (r c) (l c))] ["停留时间" (dt c)] ["带内概率" (f c)]]
               :steps [(step "截取" "把位置限制在振幅内, 观测区间是 [" (fmt (l c)) ", " (fmt (r c)) "].")
                       (step "反解时间" "在单调半周期上 t = arcsin y, 两端时间差为 " (fmt (dt c)) ".")
                       (step "除以 π" "位置密度 1/(π√(1−y²)) 在区间内的积分是 " (pct (f c)) ".")]})))

   "5.7-2"
   (model "从时间格子到 Poisson 极限" "固定平均事件数, 逐渐缩小格子. 留意同一个 k 在两种模型下的差值."
          [["平均事件数 at" 0.1 5 0.1 1] ["时间格数 N" 10 300 10 20] ["事件数 k" 0 10 1 1]]
          (fn [[a n k]]
            (let [p (/ (double a) n) exact #(binom n p %) lim #(pois a %)]
              {:bars (mapv (fn [j] [(str j) (exact j) (lim j)]) (range 13))
               :legend ["每格至多一次" "Poisson 极限"]
               :metrics [["每格概率" p] ["二项分布" (exact k)] ["极限" (lim k)] ["绝对差" (abs (- (exact k) (lim k)))]]
               :steps [(step "细分" "共 " n " 格. 每格以 at/N = " (fmt p) " 的概率记录一次事件.")
                       (step "计数" "C(N,k) pᵏ(1−p)^(N−k) = " (fmt (exact k)) ".")
                       (step "取极限" "N 增大时, 空格项趋向 e^(−at) = " (fmt (exp (- a))) ", 其余因子趋向 (at)ᵏ/k! = " (fmt (/ (pow a k) (fac k))) ".")]})))

   "5.7-3"
   (model "每块饼干有几粒巧克力豆?" "调高平均用量, 检查一粒都没有的概率. 最右一栏汇总书中表格之外的所有情况."
          [["平均粒数 a" 0.5 9 0.5 4] ["查看粒数 k" 0 10 1 4]]
          (fn [[a k]]
            (let [p #(pois a %) tail (- 1 (sum (map p (range 11))))]
              {:bars (conj (mapv (fn [j] [(str j) (p j)]) (range 11)) [">10" tail])
               :metrics [["空饼干" (p 0)] ["正好 k 粒" (p k)] ["超过 10 粒" tail]]
               :steps [(step "起点" "随机混合且各粒位置独立时, P₀ = e^(−a) = " (fmt (p 0)) ".")
                       (step "递推" "P(k+1) = P(k) × a/(k+1). 从 " k " 粒到下一档, 概率变为 " (fmt (p (inc k))) ".")
                       (step "补足" "累加 0 到 10 粒得 " (pct (- 1 tail)) ", 剩下 " (pct tail) " 在尾部.")]})))

   "5.8"
   (model "计数器恢复之前" "设死时间内的新事件不会延长恢复期. 比较真实事件率和仪器的长期读数."
          [["真实率 a" 10 1000 10 400 "/s"] ["死时间 τ" 0 10 0.1 1 "ms"]]
          (fn [[a ms]]
            (let [t (* 0.001 ms) f #(/ % (inc (* t %))) u (* a t)]
              {:lines [["记录率" (points (linspace 0 1000 100) f)] ["理想仪器" [[0 0] [1000 1000]]] ["工作点" [[a (f a)]]]]
               :axes ["真实率 / s⁻¹" "记录率 / s⁻¹"]
               :metrics [["记录率" (f a) "/s"] ["漏计比例" (pct (/ u (inc u)))] ["双次/单次" (if (zero? t) "未定义" (/ u 2.0))]]
               :steps [(step "窗口" "一个恢复期内平均到达 " (fmt u) " 次. " (if (zero? t) "此时没有漏计." (str "Poisson 双次与单次概率比为 aτ/2 = " (fmt (/ u 2.0)) ".")))
                       (step "周期" "每次记录后先等待 " (fmt ms) " ms 恢复, 再平均等待 " (fmt (/ 1000.0 a)) " ms.")
                       (step "取倒数" "长期记录率 1/(τ+1/a) = " (fmt (f a)) " 次每秒.")]})))

   "5.9"
   (model "计数概率怎样变成时间密度?" "把 n 设为 0 得到首个事件的等待时间. 观察截止时刻之前的面积."
          [["状态 n" 0 10 1 2] ["发生率 a" 0.5 3 0.1 1] ["截止时刻 T" 0 10 0.1 3]]
          (fn [[n a t]]
            (let [f #(* a (pois (* a %) n)) ts (linspace 0 (max t (/ (+ n 5 (* 3 (sqrt n))) a)) 135)
                  left (sum (map #(pois (* a t) %) (range (inc n)))) prob (max 0.0 (- 1 left))]
              {:lines [["时间密度" (points ts f)] ["截止线" [[t 0] [t (f t)]]]] :axes ["时间" "pₙ(t)"]
               :metrics [["到达序号" (inc n)] ["截止点密度" (f t)] ["已到达概率" prob] ["平均到达时间" (/ (inc n) (double a))]]
               :steps [(step "单位" "在 T 时恰有 " n " 次事件的概率是 " (fmt (pois (* a t) n)) ". 乘以发生率 a, 得到下一次到达的时间密度.")
                       (step "累计" "第 " (inc n) " 次到达不晚于 T, 等价于 N(T)>n. 取补集得 1−" (fmt left) " = " (fmt prob) ".")
                       (step "总面积" "令 x = at, 总面积是 ∫ xⁿ e^(−x) dx / n! (0 到 ∞). 分部积分 " n " 次, 得 J(0) = 1.")]})))

   "5.9-1"
   (model "峰值和两个拐点" "保持发生率, 增大状态编号. 比较主峰的绝对宽度和相对宽度."
          [["状态 n" 2 70 1 8] ["发生率 a" 0.5 3 0.1 1]]
          (fn [[n a]]
            (let [m (/ (double n) a) h (/ (sqrt n) a) l (- m h) r (+ m h)
                  f #(* a (pois (* a %) n)) approx (/ a (sqrt (* 2 pi n)))]
              {:lines [["时间密度" (points (linspace 0 (+ m (* 5 h)) 180) f)]
                       ["峰顶" [[m (f m)]]] ["左拐点" [[l (f l)]]] ["右拐点" [[r (f r)]]]]
               :axes ["时间" "pₙ(t)"]
               :metrics [["峰值位置" m] ["峰高" (f m)] ["Stirling 估计" approx] ["相对半宽" (/ h m)]]
               :steps [(step "一阶导数" "n/t−a = 0 给出 t = " (fmt m) ", 代入得峰高 " (fmt (f m)) ".")
                       (step "近似" "a/√(2πn) 比峰高多 " (pct (dec (/ approx (f m)))) ".")
                       (step "二阶导数" "解 (at−n)² = n, 得 t = " (fmt l) " 和 " (fmt r) ". 两点距峰顶均为 " (fmt h) ".")]})))

   "5.10"
   (model "单服务台的稳态队长" "把负载推近 100%, 看队长分布的尾部如何变化. 系统人数包含正在接受服务的人."
          [["服务率 s" 2 30 1 10 "/h"] ["负载 r/s" 5 99 1 80 "%"] ["人数门槛 k" 1 20 1 5]]
          (fn [[s u k]]
            (let [r (* 0.01 u s) rho (/ r s) p #(* (- 1 rho) (pow rho %))]
              {:bars (conj (mapv (fn [j] [(str j) (p j)]) (range 20)) ["≥20" (pow rho 20)])
               :metrics [["到达率 r" r "/h"] ["空闲概率" (p 0)] ["至少 k 人" (pow rho k)] ["平均人数" (/ rho (- 1 rho))]]
               :steps [(step "平衡" "服务率为每小时 " (fmt s) " 人, 平均用时 " (fmt (/ 60.0 s)) " 分钟. 相邻状态满足 sP₁ = rP₀.")
                       (step "归一化" "每增加一人, 概率乘 " (fmt rho) ". 几何级数求和得 P₀ = " (fmt (p 0)) ".")
                       (step "尾概率" "从 k = " k " 往后求和得到 (r/s)ᵏ = " (fmt (pow rho k)) ".")]})))

   "5.11"
   (model "有限容量的生灭系统" "每个占用中的席位独立释放. 满员后停止接收, 观察增加一个席位对满员概率的影响."
          [["席位 K" 1 16 1 6] ["到达率 r" 1 20 1 8] ["每席释放率 μ" 0.5 5 0.5 2]]
          (fn [[k r u]]
            (let [ws (reductions (fn [x j] (* x (/ r (* u j)))) 1.0 (base k)) z (sum ws)
                  ps (mapv #(/ % z) ws) avg (sum (map-indexed * ps))]
              {:bars (mapv (fn [i p] [(str i) p]) (range) ps)
               :metrics [["空系统" (first ps)] ["满员" (peek ps)] ["平均占用" avg] ["接收率" (* r (- 1 (peek ps)))]]
               :steps [(step "局部平衡" "从 0 到 1 的概率比是 r/μ = " (fmt (second ws)) ", 从 K−1 到 K 降为 " (fmt (/ (double r) (* k u))) ".")
                       (step "归一化" "令 w₀ = 1, 递推 wⱼ = wⱼ₋₁ r/(jμ). 权重总和为 " (fmt z) ", 故 P₀ = " (fmt (first ps)) ".")
                       (step "校验" "平均释放率 μE[N] = " (fmt (* u avg)) ", 与未满时的总接收率相同.")]})))

   "5.12"
   (model "同一个圆, 三种随机点" "改变内圆半径, 比较均匀选择半径, 均匀选择面积和二维正态抽样."
          [["内圆半径 r" 0 1 0.01 0.5] ["正态坐标标准差 σ" 0.1 2 0.05 0.5]]
          (fn [[r s]]
            (let [g #(- 1 (exp (* -0.5 (sq (/ % s))))) f #(/ (g %) (g 1)) xs (linspace 0 1 90)]
              {:lines [["半径均匀" [[0 0] [1 1]]] ["面积均匀" (points xs sq)] ["截断正态" (points xs f)] ["内圆" [[r 0] [r 1]]]]
               :axes ["半径" "落入内圆的概率"]
               :metrics [["半径均匀" r] ["面积均匀" (sq r)] ["截断正态" (f r)]]
               :steps [(step "一维" "在 [0,1] 上均匀挑选半径, 落在 [0,r] 的比例为 " (pct r) ".")
                       (step "二维" "在单位圆中按面积均匀选点, 面积比为 πr²/π = " (fmt (sq r)) ".")
                       (step "条件化" "独立正态坐标落在单位圆的概率为 " (fmt (g 1)) ". 只保留这些点, 内圆占比为 " (pct (f r)) ".")]})))})

