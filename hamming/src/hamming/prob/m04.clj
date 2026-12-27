(ns hamming.prob.m04
  (:require [hamming.prob.math :refer :all]))

(defn- lab [title hint params run] {:title title :hint hint :params params :run run})
(defn- harmonic [n] (sum (map #(/ 1.0 %) (range 1 (inc n)))))
(defn- coupon-mean [n] (* n (harmonic n)))
(defn- coupon-var [n] (sum (for [k (range 1 (inc n)) :let [m (/ (double n) k)]] (- (sq m) m))))
(defn- coupon-cdf [j]
  (if (< j 6) 0.0
      (sum (for [k (range 7)] (* (if (even? k) 1 -1) (choose 6 k) (pow (- 1 (/ k 6.0)) j))))))
(defn- collect-six [u]
  (loop [mask 0 i 0]
    (if (== mask 63) i (recur (bit-set mask (long (* 6 (u)))) (inc i)))))
(defn- geom [p k] (* p (pow (- 1 p) (dec k))))
(defn- head-freq [u n]
  (frequencies (repeatedly n #(loop [i 1] (if (< (u) 0.5) i (recur (inc i)))))))
(defn- moments [freq n]
  (let [mu (/ (sum (map (fn [[k x]] (* k x)) freq)) n)
        ms (/ (sum (map (fn [[k x]] (* k k x)) freq)) n)]
    [mu ms (- ms (sq mu))]))
(defn- chance [s] (/ (- 6 (abs (- 7 s))) 36.0))
(defn- point-win [s]
  (cond (#{7 11} s) 1.0 (#{2 3 12} s) 0.0
        :else (/ (chance s) (+ (chance s) (chance 7)))))
(defn- scan [n f] (points (range 1 (inc n)) f))
(defn- states [r p n]
  ;; Trailing runs of length 0 ... r-1, first hit now, and previous hits.
  (let [initial (into [1.0] (repeat (inc r) 0.0))
        step (fn [v]
               (let [live (subvec v 0 r)]
                 (conj (into [(* (- 1 p) (sum live))] (map #(* p %) live))
                       (+ (v r) (peek v)))))]
    (vec (take (inc n) (iterate step initial)))))
(defn- run-gf [r p t]
  (let [x (* p t)] (/ (pow x r) (- 1 (* (- 1 p) t (sum (map #(pow x %) (range r))))))))
(defn- three-moments [p]
  ;; Differentiate D(t)G(t) = p³t³ twice and evaluate at 1.
  (let [d (pow p 3) d1 (- (* 3 d) (sq p) p 1) d2 (- (* 6 d) (* 4 p p) (* 2 p))
        mu (- 3 (/ d1 d)) g2 (- 6 (/ (+ d2 (* 2 d1 mu)) d))]
    [mu g2 (max 0 (- (+ g2 mu) (sq mu)))]))

(def models
  {"4.1"
   (lab "首次出现正面的无限样本空间" "每行是一条互斥路径. 右栏显示该行概率的百分数. 最后一行尚未成功, 包含了所有更长的路径."
        [["正面概率 p" 5 95 5 50 "%"] ["最多抛掷 n" 2 12 1 5]]
        (fn [[x n]]
          (let [n (long n) p (/ x 100.0) q (- 1 p) tail (pow q n)
                rows (mapv (fn [k] (mapv #(cond (< % k) 2 (= % k) 1 :else 0) (range 1 (inc n))))
                           (range 1 (+ n 2)))]
            {:metrics [["第 n 次首次成功" (geom p n)] ["前 n 次内成功" (- 1 tail)] ["剩余概率" tail]]
             :steps [["一条路径" (str "先有 " (dec n) " 个 T, 再有 1 个 H. 概率 qⁿ⁻¹p = " (fmt (geom p n)) ".")]
                     ["截断" (str "p(1 + q + … + qⁿ⁻¹) = 1 − qⁿ = " (fmt (- 1 tail)) ".")]
                     ["补足" (str n " 次都是 T 的概率为 " (fmt tail) ". 继续增加 n, 这一项趋于 0.")]]
             :grid (mapv #(conj % 3) rows)
             :cells (mapv (fn [row k]
                            (let [v (* 100 (if (<= k n) (geom p k) tail))]
                              (conj (mapv ["" "H" "T"] row) (if (< v 0.01) "<0.01" (fmt (/ (Math/round (double (* v 100))) 100.0))))))
                          rows (range 1 (+ n 2)))
             :legend ["已停止" "正面" "反面" "概率 (%)"]})))
   "4.1-side"
   (lab "对等比级数重复施加 x d/dx" "每施加一次算子就给第 k 项乘一个 k. 试试负的 x, 观察部分和怎样交错逼近."
        [["x" -0.9 0.9 0.05 0.5] ["作用次数" 0 2 1 1] ["最高幂 n" 2 80 1 12]]
        (fn [[x j n]]
          (let [j (long j) x (double x) d (- 1 x)
                exact (nth [(/ 1.0 d) (/ x (sq d)) (/ (* x (inc x)) (pow d 3))] j)
                parts (vec (reductions + (for [k (range (inc n))] (* (pow k j) (pow x k)))))]
            {:metrics [["级数和" exact] ["部分和" (peek parts)] ["尚差" (- exact (peek parts))]]
             :steps [["算子" (str "从 Σxᵏ 开始, 第 " j " 阶的系数为 " (nth ["1" "k" "k²"] j) ".")]
                     ["闭式" (str (nth ["1/(1−x)" "x/(1−x)²" "x(1+x)/(1−x)³"] j) " = " (fmt exact) ".")]
                     ["末项" (str "从 k=0 加到 k=" (long n) ", 最后加入 " (fmt (* (pow n j) (pow x n))) ".")]]
             :lines [["部分和" (points (range (inc n)) parts)] ["无穷和" [[0 exact] [n exact]]]]
             :axes ["最高幂" "和"]})))
   "4.2"
   (lab "独立试验与首次成功" "试验的成功率不随历史改变. 对照每轮仍在等待的比例和当轮首次成功的比例."
        [["单次成功率" 5 95 5 50 "%"] ["试验轮数 n" 2 16 1 6]]
        (fn [[x n]]
          (let [p (/ x 100.0) q (- 1 p) surv (pow q (dec n))]
            {:metrics [["进入第 n 轮" surv] ["首次成功于 n" (* surv p)] ["条件成功率" p]]
             :steps [["进入" (str "此前 " (long (dec n)) " 轮全失败, 概率 qⁿ⁻¹ = " (fmt surv) ".")]
                     ["独立" (str "首次成功的无条件概率为 " (fmt surv) " × " (fmt p) " = " (fmt (* p surv)) ".")]
                     ["除去历史" (str "只看进入第 n 轮的路径, 比例又回到 " (pct p) ".")]]
             :bars (mapv (fn [k] [(str k) (pow q (dec k)) (geom p k) p]) (range 1 (inc n)))
             :legend ["仍在等待" "当轮首次成功" "条件成功率"]})))
   "4.2-1"
   (lab "从首次成功的生成函数读出矩" "拖动 p, 沿图 4.2-1 的三条曲线寻找 p=1 的退化分布."
        [["单次成功率 p" 10 100 1 50 "%"]]
        (fn [[x]]
          (let [p (/ x 100.0) q (- 1 p) xs (linspace 0.1 1.0 90)
                mu #(/ 1.0 %) v #(/ (- 1 %) (sq %)) g2 (/ (* 2 q) (sq p))]
            {:metrics [["均值" (mu p)] ["方差" (v p)] ["标准差" (sqrt (v p))]]
             :steps [["求和" (str "G(t) = pt/(1−qt), 其中 q = " (fmt q) ". G(1) = 1.")]
                     ["两次求导" (str "G′(1) = 1/p = " (fmt (mu p)) ", G″(1) = 2q/p² = " (fmt g2) ".")]
                     ["换算" (str "E[X²] = G″(1)+G′(1) = " (fmt (+ g2 (mu p))) ", 减去均值平方得 " (fmt (v p)) ".")]]
             :lines [["均值" (points xs mu)] ["方差" (points xs v)] ["标准差" (points xs #(sqrt (v %)))]
                     ["当前均值" [[p (mu p)]]]]
             :axes ["单次成功率 p" "等待时间的矩与标准差"]})))
   "4.2-2"
   (lab "复算两次抛掷实验" "默认使用原表两列频数. 改变样本量或种子会重做两次模拟, 两组各自记录第一次出现正面的位置."
        [["每组试验" 100 3000 100 100] ["随机种子" 0 50 1 0]]
        (fn [[n seed]]
          (let [n (long n) book (and (= n 100) (zero? seed)) u (rng seed)
                [a b] (if book [(zipmap (range 1 7) [53 24 13 8 1 1])
                                (zipmap (range 1 13) [52 27 10 5 3 1 1 0 0 0 0 1])]
                          [(head-freq u n) (head-freq u n)])
                [ma sa va] (moments a n) [mb sb vb] (moments b n)
                bucket (fn [freq k] (if (< k 12) (freq k 0) (sum (for [[j f] freq :when (>= j 12)] f))))]
            {:metrics [["第一组均值" ma] ["第一组方差" va] ["第二组均值" mb] ["第二组方差" vb]]
             :steps [["频数" (str (if book "读取原表" "用伪随机数复现试验") ". 两组最晚分别在第 " (apply max (keys a)) " 和 " (apply max (keys b)) " 次出现正面.")]
                     ["平方均值" (str "按频数加权计算 Σk²fₖ/" n ", 分别得到 " (fmt sa) " 和 " (fmt sb) ".")]
                     ["方差" (str "各自减去均值的平方得 " (fmt va) " 和 " (fmt vb) ". 原表方差栏可用这一步复核.")]
                     ["理论" "公平硬币给出 E[X]=2, E[X²]=6. 故方差为 6−2²=2, 原表的 4 与定义不符."]]
             :bars (mapv (fn [k] [(if (= k 12) "≥12" (str k)) (* n (pow 0.5 (min 11 k)))
                                   (bucket a k) (bucket b k)]) (range 1 13))
             :legend ["理论频数" "第一组" "第二组"]})))
   "4.2-3"
   (lab "从第一面等到最后一面" "骰子各面等可能. 沿横轴逐个收集新面, 观察哪个阶段占用的时间最长."
        [["骰子面数 m" 2 16 1 6]]
        (fn [[m]]
          (let [m (long m) xs (mapv #(/ (double m) %) (range m 0 -1))]
            {:metrics [["期望次数" (sum xs)] ["方差" (coupon-var m)] ["最短完成概率" (/ (fac m) (pow m m))]]
             :steps [["拆成阶段" (str "还差 k 面时, 单次命中率为 k/" m ", 这一段平均等待 " m "/k 次.")]
                     ["均值相加" (str "m Hₘ = " (fmt (sum xs)) ", 最后一面独占 " (pct (/ m (sum xs))) ".")]
                     ["方差相加" (str "各段独立, 加总 (m/k)²−m/k 得 " (fmt (coupon-var m)) ".")]]
             :bars (mapv (fn [i v] [(str i) v]) (range 1 (inc m)) xs)
             :axes ["第几个新面" "该段平均等待次数"]})))
   "4.2-4"
   (lab "一千次集齐骰面的模拟" "每次从空集合开始, 真正掷到六面齐全为止. 比较原表, 重新模拟和容斥计算的累计概率."
        [["模拟次数" 100 5000 100 1000] ["随机种子" 1 99 1 17]]
        (fn [[n seed]]
          (let [n (long n) u (rng seed) trials (vec (repeatedly n #(collect-six u)))
                f (frequencies trials) c (vec (reductions + 0 (map #(f % 0) (range 1 (inc (max 35 (apply max trials)))))))
                empirical #(/ (double (c %)) n) med (first (drop-while #(< (empirical %) 0.5) (range)))
                a (empirical (dec med)) b (empirical med) frac (+ (dec med) (/ (- 0.5 a) (- b a)))]
            {:metrics [["模拟均值" (/ (sum trials) n)] ["离散中位数" med] ["插值位置" frac] ["理论均值" 14.7]]
             :steps [["中位数" (str "F(" (dec med) ") = " (fmt a) ", F(" med ") = " (fmt b) ". 后者首次达到一半.")]
                     ["插值" (str (dec med) " + (0.5−" (fmt a) ")/(" (fmt b) "−" (fmt a) ") = " (fmt frac) ". 原表插值约 12.816.")]
                     ["容斥" (str "扣除缺某一面的事件, 交集交替加减. Σ(−1)ᵏC(6,k)(1−k/6)ⁿ 在 n=" med " 时为 " (fmt (coupon-cdf med)) ".")]]
             :lines [["理论" (scan 35 coupon-cdf)] ["本次模拟" (scan 35 empirical)]
                     ["原表" (mapv vector (range 10 21) [0.272 0.356 0.438 0.514 0.583 0.644 0.698 0.745 0.785 0.819 0.848])]
                     ["一半" [[1 0.5] [35 0.5]]]]
             :axes ["掷骰次数 n" "已集齐的比例"]})))
   "4.2-5"
   (lab "集齐一套卡片的代价" "把等概率卡片的种类从 6 种增到 100 种. N ln N 只保留了均值的首项."
        [["卡片种类 N" 2 100 1 6]]
        (fn [[n]]
          (let [n (long n) mu (coupon-mean n) v (coupon-var n) a (* n (ln n))]
            {:metrics [["期望张数" mu] ["方差" v] ["首项近似" a] ["相对低估" (pct (/ (- mu a) mu))]]
             :steps [["等待" (str "每还差 k 种, 平均再买 N/k 张. Hₙ = " (fmt (harmonic n)) ".")]
                     ["求和" (str "NHₙ = " (fmt mu) ". 用 ln N 替代 Hₙ 会少算 " (fmt (- mu a)) " 张.")]
                     ["核对方差" (str "每段方差等于均值平方减均值. 总和 N²Σ1/k² − NHₙ = " (fmt v) ". 若把第二项也平方则得 " (fmt (- (+ v mu) (sq mu))) ", 不可能为负.")]]
             :lines [["精确期望" (scan n coupon-mean)] ["N ln N" (scan n #(* % (ln %)))]] :axes ["卡片种类" "平均张数"]})))
   "4.2-6"
   (lab "等过 m 次后还要等多久" "高亮的条件只保留前 m 次全失败的路径. 改变 m, 检查余下的等待分布."
        [["单次成功率" 5 90 5 50 "%"] ["已经失败 m 次" 0 16 1 4] ["再等 n 次" 1 16 1 3]]
        (fn [[x m n]]
          (let [q (- 1 (/ x 100.0)) a (pow q m) b (pow q (+ m n)) c (pow q n)]
            {:metrics [["已等待概率" a] ["联合概率" b] ["条件概率" (/ b a)] ["从头等待" c]]
             :steps [["乘法" (str "前 " (long m) " 次和后 " (long n) " 次独立. qᵐ qⁿ = " (fmt b) ".")]
                     ["归一化" (str "P(T>m+n | T>m) = " (fmt b) " / " (fmt a) " = " (fmt c) " = qⁿ.")]]
             :lines [["联合概率" (points (range 17) #(pow q (+ m %)))]
                     ["条件概率" (points (range 17) #(pow q %))] ["从头等 n 次" [[n c]]]]
             :axes ["再等的次数" "仍未成功的概率"]})))
   "4.2-7"
   (lab "把两段失败等待时间卷积" "选定第二次失败的时刻 k. 沿横轴考察第一次失败的所有可能时刻, 每根柱子是一种分拆."
        [["单次失败率 p" 5 100 5 50 "%"] ["第二次失败时刻 k" 2 18 1 4]]
        (fn [[x k]]
          (let [p (/ x 100.0) q (- 1 p) k (long k) term (* (sq p) (pow q (- k 2)))]
            {:metrics [["首次恰在 k" (geom p k)] ["第二次恰在 k" (* (dec k) term)] ["第二次均值" (/ 2 p)] ["第二次方差" (/ (* 2 q) (sq p))]]
             :steps [["分拆" (str "若第一次在 i, 第二段长度就是 " k "−i. 相乘得到 p²qᵏ⁻² = " (fmt term) ".")]
                     ["卷积" (str "G(t)² 的 tᵏ 系数是这 " (dec k) " 项之和, 即 (k−1)p²qᵏ⁻² = " (fmt (* (dec k) term)) ".")]
                     ["检查" (str "两段独立, 均值相加得 2/p = " (fmt (/ 2 p)) ", 方差也加倍.")]]
             :bars (mapv (fn [i] [(str i) (* (geom p i) (geom p (- k i)))]) (range 1 k))
             :axes ["第一次失败时刻 i" "联合概率"]})))
   "4.2-8"
   (lab "按家庭平均和按孩子平均" "沿用书中独立出生、遇到第一个男孩即停止的假设. 观察两种抽样单位怎样改变答案."
        [["生男孩概率 p" 1 100 1 50 "%"]]
        (fn [[x]]
          (let [p (/ x 100.0) avg (fn [v] (if (== v 1) 1.0 (/ (* v (ln v)) (- v 1))))
                xs (linspace 0.01 1.0 99)]
            {:metrics [["家庭平均" (pct (avg p))] ["人口比例" (pct p)] ["平均孩子数" (/ 1 p)]]
             :steps [["汇总孩子" (str "每家恰有一个男孩, 平均 " (fmt (/ 1 p)) " 名孩子. 总体比例为 1/E[K] = " (fmt p) ".")]
                     ["等权家庭" (str "有 k 个孩子的家庭贡献 1/k, 按 pqᵏ⁻¹ 加权得到 E[1/K] = " (fmt (avg p)) ".")]
                     ["积分" (if (== p 1) "p=1 时每个家庭都只有一个孩子, 两种比例均为 1."
                                  (str "对 1/(1−q) 积分得 Σqᵏ/k = −ln p. 乘以 p/q 得 " (fmt (avg p)) "."))]]
             :lines [["家庭平均" (points xs avg)] ["总体比例" [[0 0] [1 1]]] ["当前家庭平均" [[p (avg p)]]]]
             :axes ["p" "男孩比例"]})))
   "4.2-9"
   (lab "先到的是 A 还是 B" "固定 A 与 B 的相对权重, 增大 C 的概率. 前几轮未决的机会会改变, 最终先后顺序的概率保持不变."
        [["A 的权重" 1 10 1 2] ["B 的权重" 1 10 1 3] ["C 的概率" 0 95 5 50 "%"] ["观察轮数 n" 2 30 1 8]]
        (fn [[x y z n]]
          (let [r (/ (double x) (+ x y)) c (/ z 100.0) a (* r (- 1 c)) b (* (- 1 r) (- 1 c)) tail (pow c n)]
            {:metrics [["A 最终先到" r] ["B 最终先到" (- 1 r)] ["n 轮仍未决" tail]]
             :steps [["本轮" (str "P(A) = " (fmt a) ", P(B) = " (fmt b) ", P(C) = " (fmt c) ".")]
                     ["有限轮" (str "C 可以先出现 0 到 " (long (dec n)) " 次. A 先到的概率和为 P(A)(1−cⁿ)/(1−c) = " (fmt (* r (- 1 tail))) ".")]
                     ["极限" (str "cⁿ 趋于零, 剩下 P(A)/(P(A)+P(B)) = " (fmt r) ".")]]
             :lines [["A 已先到" (scan n #(* r (- 1 (pow c %))))] ["B 已先到" (scan n #(* (- 1 r) (- 1 (pow c %))))]
                     ["尚未决" (scan n #(pow c %))]] :axes ["轮数" "概率"]})))
   "4.2-10"
   (lab "两枚骰子的首掷分支" "按首掷点数和拆分样本空间. 切换首掷分支, 检查直接结束和继续等待的规则."
        [["首掷点数和" 2 12 1 6]]
        (fn [[s]]
          (let [s (long s) sums (range 2 13) w (point-win s) win #(* (chance %) (point-win %))
                total (sum (map win sums))]
            {:metrics [["出现该和" (chance s)] ["条件胜率" w] ["该项贡献" (win s)] ["总概率" total]]
             :steps [["首掷" (str s " 有 " (- 6 (abs (- 7 s))) " 种有序组合, 除以 36 得 " (fmt (chance s)) ".")]
                     ["分支" (cond (#{7 11} s) "7 和 11 直接获胜." (#{2 3 12} s) "2, 3, 12 直接失败."
                                   :else (str "此后只比较 " s " 和 7 谁先来, 条件胜率为 p(" s ")/(p(" s ")+p(7)) = " (fmt w) "."))]
                     ["全概率" (str "逐项乘以首掷概率, 求和得 8/36 + 2Σᵢ₌₄⁶ p(i)²/(p(i)+p(7)) = 244/495 ≈ " (fmt total) ".")]]
             :bars (mapv (fn [i] [(str i) (chance i) (win i) (if (= i s) (win i) 0.0)]) sums)
             :legend ["首掷概率" "获胜贡献" "所选项贡献"]})))
   "4.3"
   (lab "有限差分留下了哪些项" "以 x³ 为例, 把前向差商与导数逐点对照. 缩小步长 h, 看哪一部分消失."
        [["步长 h" 0.05 1 0.05 1] ["取值 x" 0 5 0.25 2]]
        (fn [[h x]]
          (let [slope #(* 3 (sq %)) diff #(/ (- (pow (+ % h) 3) (pow % 3)) (double h))
                extra (+ (* 3 x h) (sq h)) xs (linspace 0 5 50)]
            {:metrics [["前向差商" (diff x)] ["导数" (slope x)] ["多出的项" extra]]
             :steps [["展开" (str "[(x+h)³−x³]/h = 3x² + 3xh + h² = " (fmt (diff x)) ".")]
                     ["余项" (str "3xh = " (fmt (* 3 x h)) ", h² = " (fmt (sq h)) ". 对固定整数步长, 两项都应保留.")]
                     ["取极限" (str "当 h → 0, 差商才化为 3x² = " (fmt (slope x)) ".")]]
             :lines [["前向差商" (points xs diff)] ["导数" (points xs slope)] ["当前差商" [[x (diff x)]]]]
             :axes ["x" "变化率"]})))
   "4.4"
   (lab "沿状态图逐次抛掷" "每移动一轮, 跟踪四个状态中的概率. 先看首次达到 HH 的一轮, 再看下一轮概率流向哪里."
        [["轮数 n" 1 30 1 3] ["正面概率" 5 100 5 50 "%"]]
        (fn [[n x]]
          (let [n (long n) p (/ x 100.0) q (- 1 p) hist (states 2 p n)
                prev (hist (dec n)) [a b c d :as now] (hist n)
                node (fn [cx label color prob]
                       (str "<circle cx='" cx "' cy='128' r='52' fill='" color "' fill-opacity='" (+ 0.06 (* 0.55 prob))
                            "' stroke='" color "' stroke-width='2'/><text x='" cx "' y='122'>" label "</text><text x='"
                            cx "' y='148' font-size='15'>" (pct prob) "</text>"))]
            {:metrics [["仍在等待" (+ a b)] ["本轮达到" c] ["此前达到" d] ["守恒检查" (sum now)]]
             :steps [["初态" "抛掷前以概率 1 处在连续正面数为 0 的状态. 一旦达到 HH, 下一步进入溢出状态."]
                     ["更新" (str "反面使两条未完成路径归零, q(S₁+S₂) = " (fmt a) ". 正面使 S₂ 前进到 S₃, pS₂ = " (fmt c) ".")]
                     ["溢出" (str "上一轮的 S₃ + S₄ = " (fmt (prev 2)) " + " (fmt (prev 3)) " = " (fmt d) ".")]]
             :svg (str "<g font-family='sans-serif' text-anchor='middle' font-size='17' fill='#ecf5f8'>"
                       "<g stroke='#9cb4c9' stroke-width='2' fill='none'>"
                       "<path d='M137 128H206l-9 -6m9 6l-9 6 M313 128H382l-9 -6m9 6l-9 6 M489 128H558l-9 -6m9 6l-9 6'/>"
                       "<path d='M261 180C261 265 85 265 85 180l-6 9m6 -9l6 9 M53 87C0 7 170 7 117 87l-1 -10m1 10l10 -4 M581 87C528 7 698 7 645 87l-1 -10m1 10l10 -4'/></g>"
                       "<text x='85' y='24'>q=" (fmt q) "</text><text x='173' y='265'>q=" (fmt q) "</text>"
                       "<text x='173' y='112'>" (fmt p) "</text><text x='349' y='112'>" (fmt p) "</text>"
                       "<text x='525' y='112'>1</text><text x='613' y='24'>1</text>"
                       (node 85 "T / 起点" "#66d4b5" a) (node 261 "H" "#66d4b5" b)
                       (node 437 "HH" "#ffbd73" c) (node 613 "溢出" "#89b5ff" d) "</g>")
             :legend ["未完成" "本轮首次 HH" "此前已完成"]})))
   "4.4-1"
   (lab "连续两个正面与特征根" "用两根的闭式核对逐轮递推, 再看只保留主根的误差. p 越接近 1, 另一根越难忽略."
        [["正面概率 p" 5 99 1 50 "%"] ["观察轮次 n" 2 30 1 5]]
        (fn [[x n]]
          (let [p (/ x 100.0) q (- 1 p) n (long n) r (sqrt (+ (sq q) (* 4 p q)))
                a (/ (+ q r) 2) b (/ (- q r) 2) factor (/ (sq p) r)
                closed #(* factor (- (pow a (dec %)) (pow b (dec %))))
                asym #(* factor (pow a (dec %)))
                s (states 2 p 30) pmf (fn [j] ((s j) 2))]
            {:metrics [["正根" a] ["负根" b] ["本轮首达概率" (pmf n)] ["主根近似" (asym n)]]
             :steps [["二阶递推" (str "S₃(1)=0, S₃(2)=p²=" (fmt (sq p)) ". 其后 S₃(n)=qS₃(n−1)+pqS₃(n−2).")]
                     ["解根" (str "r²−qr−pq=0, R=√(q²+4pq)=" (fmt r) ". 按式 (4.4-4) 取 (q±R)/2.")]
                     ["初值定系数" (str "S₃(n)=p²(r₁ⁿ⁻¹−r₂ⁿ⁻¹)/R = " (fmt (closed n)) ", 逐轮递推为 " (fmt (pmf n)) ".")]
                     ["去掉次根" (str "被略去的项为 " (fmt (* (- factor) (pow b (dec n)))) ", 符号随奇偶交替.")]]
             :lines [["闭式" (scan 30 closed)] ["主根近似" (scan 30 asym)] ["状态图核对" [[n (pmf n)]]]]
             :axes ["n" "首次达到 HH 的概率"]})))
   "4.4-2"
   (lab "连续三个正面的五个状态" "拖动轮次比较相邻两步. 第三轮之前, 所有概率都在前三个状态中."
        [["轮次 n" 1 50 1 3] ["正面概率" 10 100 5 50 "%"]]
        (fn [[n x]]
          (let [n (long n) p (/ x 100.0) q (- 1 p) s (states 3 p n)
                prev (s (dec n)) now (s n) [mu g2 v] (three-moments p)]
            {:metrics [["本轮首次 HHH" (now 3)] ["总概率" (sum now)] ["平均轮数" mu] ["方差" v]]
             :steps [["推进" (str "H, HH, HHH 三个状态由前一状态乘 p 得到. 例如 pS₃(n−1) = " (fmt p) " × " (fmt (prev 2)) " = " (fmt (now 3)) ".")]
                     ["汇合" (str "尾部归零的概率 q(S₁+S₂+S₃) = " (fmt (now 0)) ". 上轮已完成的全部进入 S₅, 得 " (fmt (now 4)) ".")]
                     ["生成函数" (str "G(t)=p³t³/(1−qt−pqt²−p²qt³), 分母前三个扣减系数为 " (fmt q) ", " (fmt (* p q)) ", " (fmt (* p p q)) ".")]
                     ["读出矩" (str "G′(1) = " (fmt mu) ", G″(1) = " (fmt g2) ". 方差 = G″(1)+G′(1)−G′(1)² = " (fmt v) ".")]]
             :bars (mapv vector ["0 个 H" "H" "HH" "HHH" "溢出"] prev now)
             :legend [(str "第 " (dec n) " 轮") (str "第 " n " 轮")]})))
   "4.5"
   (lab "将状态图压缩成一个有理函数" "要求连续 r 次正面. 比较逐轮累加的概率生成函数和闭式, 尤其留意 t=1 时的缺口."
        [["目标连续数 r" 1 5 1 3] ["正面概率" 10 100 5 50 "%"] ["截到第 n 轮" 5 100 5 20] ["t" 0.05 1 0.05 1]]
        (fn [[r x n t]]
          (let [p (/ x 100.0) r (long r) n (long n) s (states r p n)
                g #(run-gf r p %) part (fn [v] (sum (for [i (range r (inc n))] (* ((s i) r) (pow v i)))))
                xs (linspace 0 1 50)]
            {:metrics [["闭式 G(t)" (g t)] ["截断式" (part t)] ["尚未计入" (max 0 (- (g t) (part t)))] ["G(1)" (g 1)]]
             :steps [["回到起点" (str "先出现 j 个正面, 再出现反面. j=0,…," (dec r) " 的这些回路总权重是 qtΣ(pt)ʲ.")]
                     ["首次到达" (str "连续 " r " 次正面的权重是 (pt)ʳ = " (fmt (pow (* p t) r)) ".")]
                     ["消元" (str "令 G = (pt)ʳ + qtΣ(pt)ʲG, 移项得 G(t) = " (fmt (g t)) ".")]
                     ["核验" (str "当 t=1, 已列系数之和是 " (fmt (part 1)) ", 剩余部分等于本轮仍未达到目标的概率.")]]
             :lines [["闭式" (points xs g)] ["截断" (points xs part)] ["指定 t" [[t (g t)]]]]
             :axes ["生成函数变量 t" "G(t)"]})))
   "4.5-1"
   (lab "从骰面状态图算对数导数" "每个已见面数 j 对应一个自环. 逐个查看这些自环怎样增加等待次数."
        [["骰子面数 m" 2 12 1 6] ["t" 0.1 1 0.05 1]]
        (fn [[m t]]
          (let [m (long m) js (range 1 m) d (fn [v] (reduce * 1.0 (map #(- 1 (/ (* v %) (double m))) js)))
                cost (fn [j v] (/ (double j) (- m (* j v)))) accum #(sum (map (fn [j] (cost j %)) js))
                g (/ (* (pow t m) (d 1)) (d t))]
            {:metrics [["D(t)" (d t)] ["G(t)" g] ["−D′(t)/D(t)" (accum t)] ["平均次数 G′(1)" (+ m (accum 1))]]
             :steps [["分母" (str "已有 j 面时, 重复概率为 j/" m ". 连乘各因子 1−jt/m, 得 D(t)=" (fmt (d t)) ".")]
                     ["分子" (str "最短路径的概率 m!/mᵐ = " (fmt (d 1)) ". 所以 G(t)=D(1)tᵐ/D(t).")]
                     ["对数求导" (str "G′(t)/G(t)=m/t+Σj/(m−jt) = " (fmt (+ (/ m (double t)) (accum t))) ".")]
                     ["在 1 处" (str "G(1)=1, 所以均值是 " m " + " (fmt (accum 1)) " = " (fmt (coupon-mean m)) ".")]]
             :bars (mapv (fn [j] [(str j) (cost j t) (cost j 1)]) js)
             :axes ["已见面数 j" "j/(m−jt)"] :legend ["当前 t" "t=1"]})))
   "4.6"
   (lab "把共轭根展开为实系数" "改变根的模和相角. 角为 0° 或 180° 时两根重合, 此时改用重根极限."
        [["根的模 A" 0.1 1 0.05 0.8] ["相角 θ" 0 180 5 60 "°"] ["最高项 k" 3 30 1 12]]
        (fn [[a angle k]]
          (let [k (long k) theta (Math/toRadians (double angle)) p (* 2 a (Math/cos theta)) q (sq a)
                coeff (fn [j] (if (or (zero? angle) (== angle 180))
                                (* (inc j) (pow (/ p 2) j))
                                (* (pow a j) (/ (Math/sin (* (inc j) theta)) (Math/sin theta)))))
                rec (vec (take (inc k) (map first (iterate (fn [[x y]] [y (- (* p y) (* q x))]) [1.0 p]))))]
            {:metrics [["p" p] ["q" q] ["解析系数" (coeff k)] ["递推系数" (peek rec)]]
             :steps [["分母" (str "1−pt+qt², 其中 p=2A cos θ = " (fmt p) ", q=A² = " (fmt q) ".")]
                     ["部分分式" (if (or (zero? angle) (== angle 180))
                                  (str "两根均为 " (fmt (/ p 2)) ". (1−rt)⁻² 的系数为 (k+1)rᵏ.")
                                  (str "两个共轭项相加, Aᵏsin((k+1)θ)/sin θ = " (fmt (coeff k)) "."))]
                     ["长除" (str "另取 c₀=1, c₁=p, 迭代 cₖ=pcₖ₋₁−qcₖ₋₂, 算得 c" k " = " (fmt (peek rec)) ".")]]
             :lines [["部分分式系数" (points (range (inc k)) coeff)] ["递推核对" [[k (peek rec)]]]]
             :axes ["幂次" "实系数"]})))
   "4.7"
   (lab "穷举路径核对连续成功" "用状态递推和逐条检查二进制路径两种算法, 核对首次达到目标的概率. 可以把 p 推到 0 或 1."
        [["连续正面数 r" 1 4 1 3] ["抛掷数 n" 4 10 1 6] ["正面概率 p" 0 100 5 50 "%"]]
        (fn [[r n x]]
          (let [p (/ x 100.0) r (long r) n (long n) s (states r p n)
                tally (reduce (fn [acc bits]
                                (let [c (Long/bitCount (long bits))
                                      weight (* (pow p c) (pow (- 1 p) (- n c)))
                                      hit (loop [i 0 streak 0]
                                            (cond (= r streak) i (= i n) 0
                                                  :else (recur (inc i) (if (bit-test bits i) (inc streak) 0))))]
                                  (update acc hit + weight)))
                              (vec (repeat (inc n) 0.0)) (range (bit-shift-left 1 n)))
                err (apply max (for [i (range 1 (inc n))] (abs (- (tally i) ((s i) r)))))]
            {:metrics [["路径条数" (bit-shift-left 1 n)] ["本轮首次" (tally n)] ["尚未完成" (tally 0)] ["最大绝对差" err]]
             :steps [["枚举" (str "对每条长度 " n " 的序列寻找第一次连续 " r " 个 H 的终点. 含 j 个 H 的序列权重为 pʲqⁿ⁻ʲ.")]
                     ["递推" (str "从状态图逐轮前进, 最后一轮进入目标状态的概率为 " (fmt ((s n) r)) ".")]
                     ["核对" (str "把未完成的路径也计入, 总权重为 " (fmt (sum tally)) ". 两种方法逐轮的最大差为 " (fmt err) ".")]]
             :bars (mapv (fn [j] [(str j) (tally j) ((s j) r)]) (range 1 (inc n))) :legend ["枚举" "状态递推"]})))
   "4.7-1"
   (lab "连续三次成功的均值和方差" "纵轴用 log₁₀(1+数值) 同时展示均值和方差. 将 p 依次调到 0, 0.5, 1 做边界检查."
        [["成功率 p" 0 100 1 50 "%"]]
        (fn [[x]]
          (let [p (/ x 100.0) [mu g2 v] (when (pos? p) (three-moments p))
                d (pow p 3) d2 (- (* 6 d) (* 4 p p) (* 2 p))
                scale #(Math/log10 (inc (double %))) xs (linspace 0.01 1.0 99)]
            {:metrics [["均值" (or mu "∞")] ["方差" (or v "未定义")] ["D″(1)" d2]]
             :steps (if (zero? p)
                      [["零概率" "p³=0, 任何有限轮数内都不可能出现连续三次成功."]
                       ["极限" "p 从正值趋于 0 时均值与方差都发散. p=0 时等待时间恒为无穷, 没有有限方差."]]
                      [["分母" (str "从 D(t)=1−qt−pqt²−p²qt³ 求导得 D″(1)=6p³−4p²−2p = " (fmt d2) ".")]
                       ["一阶矩" (str "G′(1)=(1+p+p²)/p³ = " (fmt mu) ".")]
                       ["二阶矩" (str "对 DG=p³t³ 再求导得 G″(1) = " (fmt g2) ". 加均值后再减均值平方, 得方差 " (fmt v) ".")]])
             :lines (cond-> [["均值" (points xs #(scale (first (three-moments %))))]
                              ["方差" (points xs #(scale (last (three-moments %))))]]
                      (pos? p) (conj ["所选均值" [[p (scale mu)]]] ["所选方差" [[p (scale v)]]]))
             :axes ["单次成功率 p" "log₁₀(1+数值)"]})))
   "4.8"
   (lab "截断后再看无限期望" "每次只保留前 n 个可能的支付项. 比较每项贡献为 1 和贡献为 1/k 时, 两种部分和怎样增长."
        [["支付项数 n" 2 80 1 20]]
        (fn [[n]]
          (let [n (long n) h (harmonic n)]
            {:metrics [["St. Petersburg" n] ["Castle Point" h] ["最后一项之比" n]]
             :steps [["等额贡献" (str "第 k 项的概率与金额相乘得到 1. 取前 " n " 项, 期望恰为 " n ".")]
                     ["调和贡献" (str "改成 1/k 后, 第 " n " 项只增加 " (fmt (/ 1.0 n)) ", 合计 " (fmt h) ".")]
                     ["下界" (str "后一种部分和仍不小于 ln(n+1) = " (fmt (ln (inc n))) ", 没有有限上界.")]]
             :lines [["每项 1" (scan n identity)] ["每项 1/k" (scan n harmonic)]]
             :axes ["截断项数" "期望部分和"]})))
   "4.8-1"
   (lab "St. Petersburg 的有限支付" "规定第 n 次以后不再支付. 比较支付上限 2ⁿ, 期望 n 和金额严格超过指定门槛的概率."
        [["最迟支付轮 n" 2 30 1 20] ["门槛指数 b" 0 20 1 7]]
        (fn [[n b]]
          (let [n (long n) b (long b) limit (pow 2 n) threshold (pow 2 b)
                full (pow 0.5 b) actual (max 0.0 (- full (pow 0.5 n)))]
            {:metrics [["支付上限" limit] ["截断期望" n] ["金额门槛" threshold] ["超过门槛" actual]]
             :steps [["逐项相乘" (str "第 " n " 次首次正面的概率是 " (fmt (pow 0.5 n)) ", 乘 " (fmt limit) " 恰为 1.")]
                     ["有限资金" (str "前 " n " 项的期望为 log₂(" (fmt limit) ") = " n ".")]
                     ["严格超过" (str "2ᵏ 大于 " (fmt threshold) " 要求 k>" b ". 无截止时概率为 2⁻ᵇ = " (fmt full) ".")]
                     ["加上截止" (str "只计 b<k≤n 的结果, 概率是 max(0, 2⁻ᵇ−2⁻ⁿ) = " (fmt actual) ".")]]
             :lines [["全部期望" (scan n identity)] ["超过门槛部分的期望" (scan n #(max 0 (- % b)))]]
             :axes ["最迟支付轮" "累计期望"]})))
   "4.8-2"
   (lab "Castle Point 的幸运数" "数列 1 取 n, 2 取 n!, 3 取 (n!)^(n!). 图中改用 log₁₀ 表示幸运数, 避免直接计算巨额支付."
        [["数列" 1 3 1 3] ["第 n 个幸运数" 1 5 1 3]]
        (fn [[kind n]]
          (let [kind (long kind) n (long n)
                u (fn [i] (case kind 1 (double i) 2 (fac i) 3 (pow (fac i) (fac i))))
                k (u n) lg #(Math/log10 (double %)) prob-log (* (- k) (lg 2))
                duration (/ k 3.14e15)]
            {:metrics [["幸运数 u(n)" k] ["log₁₀ 概率" prob-log] ["本项期望" (/ 1.0 n)] ["累计期望" (harmonic n)]]
             :steps [["等待" (str "用数列 " (nth ["" "n" "n!" "(n!)^(n!)"] kind) ", 第 " n " 项要求首次正面落在第 " (fmt k) " 次.")]
                     ["极小概率" (str "概率为 2 的负 u(n) 次幂. 若每微秒抛一次, 仅完成这些抛掷就需要约 " (fmt duration) " 个世纪.")]
                     ["先约去幂" (str "将 2ᵘ/n 与 2⁻ᵘ 相乘, 留下 1/" n ". 不必先求这两个极端数值.")]
                     ["部分和" (str "H" n " = " (fmt (harmonic n)) ". 变换幸运数的疏密, 前 n 项期望仍相同.")]]
             :bars (mapv (fn [i] [(str i) (lg (u i)) (if (= i n) (lg k) 0.0)]) (range 1 6))
             :legend ["log₁₀ u(i)" "所选项"]})))
   "4.8-3"
   (lab "几乎必然抽到, 平均却要等无穷久" "罐中起初一黑一白. 抽到黑球就放回并多加一颗黑球, 直到首次白球. 比较完成概率与期望部分和."
        [["截断次数 n" 2 200 1 20]]
        (fn [[n]]
          (let [n (long n) p (/ 1.0 (inc n)) h (dec (harmonic (inc n)))]
            {:metrics [["截至 n 抽到白球" (- 1 p)] ["仍未抽到" p] ["已完成的期望贡献" h] ["E[min(K,n)]" (harmonic n)]]
             :steps [["幸存" (str "连续 " n " 次黑球的概率 (1/2)(2/3)…(n/(n+1)) = " (fmt p) ".")]
                     ["首白" (str "P(K=n)=1/n−1/(n+1) = " (fmt (/ p n)) ". 这些概率从 k=1 开始累加后趋于 1.")]
                     ["等待贡献" (str "乘上 k 后每项为 1/(k+1), Σ kP(K=k) 截到 n 得 " (fmt h) ", 随 n 发散.")]
                     ["强制停止" (str "若第 n 次无论如何都停, 还须计入未完成路径的 nP(K>n) = " (fmt (* n p)) ".")]]
             :lines [["已抽到白球的概率" (scan n #(- 1 (/ 1.0 (inc %))))]
                     ["期望部分和" (scan n #(dec (harmonic (inc %))))]]
             :axes ["抽取上限" "概率 / 次数"]})))
   "4.9"
   (lab "用尾概率复核等待时间" "把状态图中还没完成的概率逐轮加起来. 再用生成函数求出的均值检查截断误差."
        [["连续正面 r" 1 5 1 3] ["正面概率" 25 100 5 50 "%"] ["轮数 n" 5 150 5 40]]
        (fn [[r x n]]
          (let [r (long r) p (/ x 100.0) n (long n) s (states r p n)
                mu (sum (map #(pow p (- %)) (range 1 (inc r))))
                live #(sum (subvec (s %) 0 r)) means (vec (reductions + 0.0 (map live (range n))))]
            {:metrics [["生成函数均值" mu] ["截断均值" (peek means)] ["剩余期望" (max 0 (- mu (peek means)))] ["仍未完成" (live n)]]
             :steps [["概率守恒" (str "第 " n " 步, 未完成, 刚完成和以前完成三部分之和为 " (fmt (sum (s n))) ".")]
                     ["尾和公式" (str "每条长度 K 的路径对前 K 个尾概率各贡献一次. Σ P(K>j) 从 j=0 加至 n−1 等于 " (fmt (peek means)) ".")]
                     ["生成函数" (str "G′(1)=1/p+1/p²+…+1/pʳ = " (fmt mu) ". 两个值的差来自第 n 步以后的等待.")]]
             :lines [["尾概率部分和" (scan n means)] ["精确期望" [[1 mu] [n mu]]]]
             :axes ["截断轮数" "平均等待时间"]})))
   "4.A"
   (lab "用两根复原 Fibonacci 数" "先按递推算整数, 再比较两个特征根的贡献. 从 n=0 和 1 检查闭式的指数."
        [["下标 n" 0 30 1 8]]
        (fn [[n]]
          (let [n (long n) d (sqrt 5) u (/ (+ 1 d) 2) v (/ (- 1 d) 2)
                fib (vec (take (inc (max 5 n)) (map first (iterate (fn [[a b]] [b (+ a b)]) [0 1]))))
                exact #(/ (- (pow u %) (pow v %)) d)
                approx #(/ (pow u %) d) js (range (count fib))]
            {:metrics [["递推值" (fib n)] ["闭式" (exact n)] ["主根项" (approx n)] ["另一根贡献" (- (/ (pow v n) d))]]
             :steps [["特征方程" (str "代入 fₙ=rⁿ, 得 r²−r−1=0. 两根为 " (fmt u) " 和 " (fmt v) ".")]
                     ["初值" (str "f₀=0 使 C₂=−C₁. f₁=1 使 C₁=1/(r₁−r₂)=" (fmt (/ 1 d)) ".")]
                     ["代入" (str "指数取 n, (r₁ⁿ−r₂ⁿ)/√5 = " (fmt (exact n)) ". 取 n−1 会让 f₁ 等于 0.")]
                     ["抵消" (str "两项中含 √5 的部分相消. 与整数递推的浮点差为 " (fmt (abs (- (exact n) (fib n)))) ".")]]
             :lines [["Fibonacci" (points js fib)] ["主根近似" (points js approx)] ["闭式核对" [[n (exact n)]]]]
             :axes ["n" "fₙ"]})))})
