(ns hamming.prob.m09
  (:require [hamming.prob.math :refer :all]))

(defn- lab [title hint params run]
  {:title title :hint hint :params params :run run})
(defn- interval [n lo hi d]
  (let [m (* 0.5 n) s (* 0.5 (sqrt n)) a (/ (- lo d m) s) b (/ (+ hi d (- m)) s)
        ks (range (inc n)) mass #(binom n 0.5 %)
        prob (sum (map mass (range lo (inc hi)))) approx (- (cdf b) (cdf a))]
    {:bars (mapv (fn [k] (if (<= lo k hi) [(str k) (mass k) 0] [(str k) 0 (mass k)])) ks)
     :legend ["区间内" "区间外"] :axes ["正面计数 j" "概率质量"]
     :metrics [["精确" prob] ["正态近似" approx] ["近似减精确" (- approx prob)]]
     :steps [["直接加总" (str "j 从 " lo " 到 " hi ", 二项系数和为 " (fmt (* (pow 2 n) prob)) ", 再除以 2^" n ".")]
             ["连续化" (str "向两侧各扩 " (fmt d) ", 标准化后为 [" (fmt a) ", " (fmt b) "].")]
             ["查累积概率" (str "Φ(b)−Φ(a) = " (fmt (cdf b)) " − " (fmt (cdf a)) " = " (fmt approx))]]}))
(defn- gamma-f [k x] (if (neg? x) 0.0 (/ (* (pow x (dec k)) (exp (- x))) (fac (dec k)))))
(defn- density [mu sd x] (/ (normal (/ (- x mu) sd)) sd))
(defn- uniform-sum [n x]
  ;; Independent U[-1,1], expressed via the positive-part Irwin-Hall polynomial.
  (let [u (/ (- n (abs x)) 2.0)]
    (if (<= u 0) 0.0
        (/ (sum (for [k (range (inc (long u)))]
                  (* (if (even? k) 1 -1) (choose n k) (pow (- u k) (dec n)))))
           2.0 (fac (dec n))))))

(def models
  {"9.1"
   (lab "用两次累计求区间概率" "固定 n=20. 先把下界设为 0, 再逐格删去左尾. 绿色折线每一步的增量就是一个二项概率."
        [["成功率" 5 95 5 40 "%"] ["下界" 0 10 1 5] ["上界" 10 20 1 12]]
        (fn [[r lo hi]]
          (let [p (/ r 100.0) f #(sum (map (partial binom 20 p) (range (inc %)))) a (f (dec lo)) b (f hi)]
            {:lines [["累积概率" (points (range -1 21) f)] ["相减的两点" [[(dec lo) a] [hi b]]]]
             :axes ["计数 k" "F(k)"] :metrics [["左尾" a] ["右端累计" b] ["区间" (- b a)]]
             :steps [["左端开一格" (str "下界也计入, 所以只扣掉 F(" (dec lo) ").")]
                     ["相减" (str (fmt b) " − " (fmt a) " = " (fmt (- b a)))]]})))
   "9.2"
   (lab "正态密度的峰和拐点" "拖动标准化位置, 看一阶和二阶导数何处变号."
        [["标准位置 x" -3.5 3.5 0.1 1]]
        (fn [[x]]
          (let [d #(* (- %) (normal %)) dd #(* (dec (sq %)) (normal %)) xs (linspace -4 4 140)]
            {:lines [["密度" (points xs normal)] ["一阶导数" (points xs d)] ["二阶导数" (points xs dd)] ["当前位置" [[x (normal x)]]]]
             :metrics [["Φ(x)" (cdf x)] ["φ′" (d x)] ["φ″" (dd x)]]
             :steps [["求导" (str "φ′ = −xφ = " (fmt (d x)) ", x=0 时斜率为零.")]
                     ["再求导" (str "φ″ = (x²−1)φ = " (fmt (dd x)) ", x=±1 是拐点.")]]})))
   "9.2-1"
   (lab "在对数密度峰顶做 Taylor 展开" "选取归一化的 Gamma(k,1) 作具体单峰例子. 只匹配峰高和曲率, 不再强制近似面积为 1."
        [["形状 k" 2 10 1 4] ["离峰距离" -1 4 0.1 1.5]]
        (fn [[k d]]
          (let [m (dec k) x (+ m d) f #(gamma-f k %) a (f m)
                g #(* a (exp (/ (sq (- % m)) (* -2 m)))) xs (linspace 0 (+ k 9) 150)]
            {:lines [["原密度" (points xs f)] ["峰顶二次近似" (points xs g)] ["检查点" [[x (f x)]]]]
             :metrics [["众数" m] ["对数曲率" (/ -1.0 m)] ["近似误差" (- (g x) (f x))]]
             :steps [["找驻点" (str "g′=(k−1)/x−1, 峰位 a=" m ".")]
                     ["去掉一次项" (str "峰高 " (fmt a) ", g″(a)=−1/a.")]
                     ["取指数" (str "在 a+" (fmt d) " 处, 峰高乘 exp(−d²/2a) 得 " (fmt (g x)))]]})))
   "9.3"
   (lab "从中间项往两端递推" "偶数阶 n=2m. 对照中间项 C(2m,m) 和近似 1/√(πm), 再看偏离峰值 j 格后的比值."
        [["半阶 m" 2 80 1 15] ["距中心的格数" 0 10 1 2]]
        (fn [[m j]]
          (let [a (binom (* 2 m) 0.5 m) b (/ 1.0 (sqrt (* Math/PI m)))
                ratio #(/ (binom (* 2 m) 0.5 (+ m %)) a) approx #(exp (/ (- (sq %)) m))
                xs (range (inc (max m j)))]
            {:lines [["精确比值" (points xs ratio)] ["指数近似" (points xs approx)] ["指定偏移" [[j (ratio j)]]]]
             :metrics [["峰高" a] ["峰高近似" b] ["第 j 项比值" (ratio j)]]
             :steps [["中心系数" (str "C(" (* 2 m) "," m ") / 4ᵐ = " (fmt a))]
                     ["相邻消去" (str "依次乘 (m−i+1)/(m+i), 越出支撑集后取 0. 乘积为 " (fmt (ratio j)))]
                     ["展开对数" (str "主项 −j²/m 对应 exp(−j²/m) = " (fmt (approx j)))]]})))
   "9.3-1"
   (lab "对称二项和与半格修正" "两端各去掉同样多的格子. 取 0 即全区间校验, 与书中 a=−(n+1)/√n 的推导一致. 表中舍入值和重算值可能不同."
        [["总次数 n" 8 40 1 9] ["各去掉格数" 0 4 1 0] ["左右修正量" 0 0.5 0.5 0.5]]
        (fn [[n j d]] (interval n j (- n j) d)))
   "9.3-2"
   (lab "复算非对称区间 3 到 7" "原例 n=9. 精确分子为 456. 保留未舍入的 a=−4/3, b=2, 比较开关半格修正的误差."
        [["下界" 0 4 1 3] ["上界" 5 9 1 7] ["左右修正量" 0 0.5 0.5 0.5]]
        (fn [[lo hi d]] (interval 9 lo hi d)))
   "9.4"
   (lab "同一分布的两种拟合" "用 Gamma(k,1) 同时试验局部峰顶拟合与全局矩匹配. 横轴是原始变量, 误差在图示区间内用梯形法估计."
        [["形状 k" 2 15 1 4]]
        (fn [[k]]
          (let [m (dec k) f #(gamma-f k %) g #(density k (sqrt k) %)
                h #(* (f m) (exp (/ (sq (- % m)) (* -2 m))))
                xs (linspace 0 (+ k 15) 180)
                err (fn [q] (let [v (map #(abs (- (q %) (f %))) xs)]
                              (* (/ (+ k 15) 180.0) (- (sum v) (* 0.5 (+ (first v) (last v)))))))]
            {:lines [["原密度" (points xs f)] ["峰顶" (points xs h)] ["矩匹配" (points xs g)]]
             :metrics [["峰顶法绝对误差积分" (err h)] ["矩匹配绝对误差积分" (err g)]]
             :steps [["局部" (str "众数为 " m ", 峰高为 " (fmt (f m)) ".")]
                     ["全局" (str "均值与方差均为 " k ", 正态近似标准差为 " (fmt (sqrt k)) ".")]]})))
   "9.4-1"
   (lab "把表 9.4-1 还原到同一条横轴" "p(x)=x³e⁻ˣ/6. 对比标准化后的密度和 φ(t). 变换时别漏掉 2 倍的尺度因子."
        [["原位置 x" 0 12 0.25 4]]
        (fn [[x]]
          (let [t (/ (- x 4) 2.0) f #(* 2 (gamma-f 4 (+ 4 (* 2 %)))) xs (linspace -2 4 120)]
            {:lines [["标准化密度" (points xs f)] ["标准正态" (points xs normal)] ["查表位置" [[t (f t)]]]]
             :axes ["t = (x−4)/2" "密度"] :metrics [["t" t] ["2p(x)" (f t)] ["φ(t)" (normal t)]]
             :steps [["匹配矩" "E[X]=4, E[X²]=20, 方差 20−16=4, 标准差 2."]
                     ["换元" (str "p(x)dx = 2p(4+2t)dt. 两个密度之差为 " (fmt (- (f t) (normal t))))]]})))
   "9.4-2"
   (lab "偏斜二项的正态近似" "从 n=10, p=1/5 开始. 使用 σ=√1.6, 比较每个整数格精确概率和左右半格之间的正态面积."
        [["试验 n" 5 80 1 10] ["成功率" 5 95 5 20 "%"]]
        (fn [[n r]]
          (let [p (/ r 100.0) m (* n p) s (sqrt (* m (- 1 p))) f #(binom n p %)
                g #(- (cdf (/ (- (+ % 0.5) m) s)) (cdf (/ (- % 0.5 m) s))) xs (range (inc n))]
            {:lines [["二项质量" (points xs f)] ["格内面积" (points xs g)]]
             :metrics [["均值" m] ["标准差" s] ["最大绝对差" (apply max (map #(abs (- (f %) (g %))) xs))]]
             :steps [["算矩" (str "方差 npq = " (fmt (sq s)) ", 开方得 " (fmt s) ".")]
                     ["取整格" (str "零格近似 " (fmt (g 0)) ", 精确值 " (fmt (f 0)) ".")]]})))
   "9.5"
   (lab "把矩形连续卷积" "取 n 个独立的 [−1,1] 均匀变量. n=2 得三角形, n=3 对照表 9.5-1. 这里按分段多项式精确计算."
        [["相加个数" 2 10 1 3] ["检查位置" 0 3 0.2 0]]
        (fn [[n x]]
          (let [s (sqrt (/ n 3.0)) f #(uniform-sum n %) g #(density 0 s %) xs (linspace (* -4 s) (* 4 s) 160)]
            {:lines [["卷积" (points xs f)] ["匹配的正态" (points xs g)] ["检查点" [[x (f x)]]]]
             :metrics [["真实密度" (f x)] ["正态近似" (g x)] ["差" (- (f x) (g x))]]
             :steps [["独立相加" (str "总方差 n/3 = " (fmt (sq s)) ".")]
                     ["卷积" (str "第 " n " 次相加等于在 [x−1,x+1] 内对上一次密度做积分再除以 2.")]
                     ["支撑" (str "和不会越出 ±" n ", 正态近似仍有尾巴.")]]})))
   "9.6"
   (lab "叠加独立事件流" "用具有独立均匀初相的周期源作示意. 从随机时刻起, 每源下次发生时间在 [0,1] 均匀. 看最小等待时间经缩放后的极限."
        [["源数 m" 1 100 1 8] ["缩放时间 t" 0 5 0.1 1]]
        (fn [[m t]]
          (let [f #(pow (max 0 (- 1 (/ (double %) m))) m) g #(exp (- %)) xs (linspace 0 5 100)]
            {:lines [["全部未到达" (points xs f)] ["指数极限" (points xs g)] ["所选时间" [[t (f t)]]]]
             :metrics [["物理时间" (/ (double t) m)] ["未到达" (f t)] ["指数极限" (g t)]]
             :steps [["单源" (str "经过 t/m 后尚未发生的概率为 " (fmt (max 0 (- 1 (/ (double t) m)))))]
                     ["相乘" (str "取 " m " 次幂得到 " (fmt (f t)) ". 此计算只讨论下一次到达, 不保证后续间隔独立.")]]})))
   "9.7"
   (lab "按排名检查 Zipf 直线" "改变幂指数, 在双对数坐标下看斜率变化. α=1 时排名与频率之积为常数."
        [["α" 0.4 2 0.1 1] ["检查排名" 1 100 1 10]]
        (fn [[a k]]
          (let [z (sum (map #(pow % (- a)) (range 1 101))) p #(/ (pow % (- a)) z)
                at #(vector (ln %) (ln (p %)))]
            {:lines [["100 个排名" (mapv at (range 1 101))] ["选中排名" [(at k)]]] :axes ["ln 排名" "ln 频率"]
             :metrics [["频率" (p k)] ["排名 × 频率" (* k (p k))] ["斜率" (- a)]]
             :steps [["归一化" (str "Σr⁻ᵅ = " (fmt z))]
                     ["取对数" (str "ln p = −" (fmt a) " ln r − " (fmt (ln z)) ".")]]})))
   "9.8"
   (lab "小误差也能改变尾部结论" "二项试验成功率固定在 1/2. 比较连续性修正后的正态右尾与精确右尾, 留意相对误差."
        [["门槛 k" 10 20 1 16]]
        (fn [[k]]
          (let [f #(sum (map (partial binom 20 0.5) (range % 21))) g #(cdf (/ (- 10.5 %) (sqrt 5)))
                xs (range 10 21)]
            {:lines [["精确" (points xs #(ln (f %)))] ["近似" (points xs #(ln (g %)))] ["检查点" [[k (ln (f k))]]]]
             :axes ["门槛" "ln 右尾概率"] :metrics [["精确" (f k)] ["近似" (g k)] ["相对误差" (pct (/ (abs (- (f k) (g k))) (f k)))]]
             :steps [["累加" (str "Σ b(j,20,0.5), j 从 " k " 到 20.")]
                     ["标准化" (str "左边界 k−0.5, z=" (fmt (/ (- k 10.5) (sqrt 5))) ", 右尾 Φ(−z).")]]})))})
