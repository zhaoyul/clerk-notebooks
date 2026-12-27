(ns hamming.prob.m07
  "Shannon 熵. 以 bit 为单位计算, 处理零概率极限, 并通过指数族求解约束下的最大熵分布."
  (:require [hamming.prob.math :refer :all]
            [clojure.string :as str]))

(defn- model [title hint params run] {:title title :hint hint :params params :run run})
(defn- step [a & words] [a (apply str words)])
(defn- binary [p] [p (- 1.0 p)])
(defn- hb [p] (entropy (binary p)))
(defn- info [p] (- (log2 p)))
(defn- term [p] (if (pos? p) (* p (info p)) 0.0))
(defn- prod [p q] (vec (for [a (binary p) b (binary q)] (* a b))))
(defn- states [n] (range 1 (inc (long n))))
(defn- normalize [ws] (let [z (sum ws)] (mapv #(/ % z) ws)))
(defn- moment [ps order] (sum (map (fn [i p] (* (pow i order) p)) (states (count ps)) ps)))
(defn- comparison [ps qs]
  (mapv (fn [i p q] [(str i) p q]) (states (count ps)) ps qs))

;; Convert a pair of Lagrange multipliers to probabilities with a stable normalizer.
(defn- tilt [n t u]
  (let [logs (mapv #(+ (* t %) (* u % %)) (states n)) top (apply max logs)]
    (normalize (mapv #(exp (- % top)) logs))))
(defn- solve [f target lo hi]
  (loop [l lo r hi i 0]
    (let [x (* 0.5 (+ l r)) y (f x)]
      (cond (or (= i 50) (< (abs (- target y)) 1.0e-12)) x
            (< y target) (recur x r (inc i))
            :else (recur l x (inc i))))))
(defn- solve-mean [n m u]
  (let [bound (+ 20 (* 2 n (abs u))) t (solve #(moment (tilt n % u) 1) m (- bound) bound)]
    {:t t :u u :ps (tilt n t u)}))
(defn- solve-both [n m s]
  ;; At fixed mean, the second moment is increasing in u.
  (let [u (solve #(moment (:ps (solve-mean n m %)) 2) s -30.0 30.0)]
    (solve-mean n m u)))

(def ^:private partials
  ;; At powers of two accumulate Σw and Σ w log₂(1/w). Bound the remaining mass by integrals.
  (delay
    (loop [j 2 stop 2 a 0.0 b 0.0 result []]
      (let [w (/ 1.0 (* j (sq (ln j)))) x (+ a w) y (+ b (term w))
            result (if (= j stop) (conj result [j x y]) result)]
        (if (= j 131072)
          {:items result :upper (+ x (/ 1.0 (ln j))) :lower (+ x (/ 1.0 (ln (inc j))))}
          (recur (inc j) (if (= j stop) (* 2 stop) stop) x y result))))))

(def models
  {"7.1"
   (model "状态数和熵的单位" "比较等可能微观状态下的 S/k 和均匀信源的 bit 数. 把状态数翻倍, 观察两个数各增加多少."
          [["等可能状态数 W" 1 64 1 8]]
          (fn [[w]]
            (let [ws (states 64)]
              {:lines [["ln W" (points ws ln)] ["log₂ W" (points ws log2)] ["所选状态数" [[w (ln w)] [w (log2 w)]]]]
               :axes ["W" "对数值"]
               :metrics [["单个状态的概率" (/ 1.0 w)] ["S/k" (ln w)] ["均匀信源 H" (log2 w) "bit"]]
               :steps [(step "统计力学" "P = 1/W, 代入 S = k ln(1/P), 得 S/k = " (fmt (ln w)) ".")
                       (step "信息量" "均匀信源的平均信息量为 ln W/ln 2 = " (fmt (log2 w)) " bit. 两者在这里有相似的数学形式, 物理意义不同.")
                       (step "翻倍" "若有 " (fmt (* 2 w)) " 个状态, S/k 增加 ln 2, 而信源熵增至 " (fmt (log2 (* 2 w))) " bit.")]})))

   "7.2"
   (model "一个结果给总熵贡献多少?" "让 p 逼近 0, 比较单次遇到它的信息量和它对平均信息量的贡献."
          [["结果概率 p" 0 1 0.001 0.25] ["另一独立事件概率 q" 0.01 1 0.01 0.5]]
          (fn [[p q]]
            (let [x (exp -1)]
              {:lines [["单项贡献" (points (linspace 0 1 180) term)] ["p" [[p (term p)]]] ["pq" [[(* p q) (term (* p q))]]] ["最大值" [[x (term x)]]]]
               :axes ["结果概率" "对熵的贡献 / bit"]
               :metrics [["I(p)" (if (zero? p) "∞" (info p))] ["pI(p)" (term p)]
                         ["I(pq)" (if (zero? p) "∞" (info (* p q)))] ["pqI(pq)" (term (* p q))]]
               :steps [(step "可加性" (if (pos? p)
                                          (str "−log₂(pq) = " (fmt (info p)) " + " (fmt (info q)) " = " (fmt (info (* p q))) " bit.")
                                          "p = 0 时事件不会出现, 可用 p 趋近零的极限理解无穷大的信息量."))
                       (step "加权" "p log₂(1/p) = " (fmt (term p)) ". 在零点按极限取 0.")
                       (step "极值" "单项导数为 −(1+ln p)/ln 2, 当 p = 1/e 时贡献最大, 为 " (fmt (term x)) " bit.")]})))

   "7.2-1"
   (model "四项加权平均" "默认权重给出 1/2, 1/4, 1/8, 1/8. 把较大的权重降到 1, 观察总熵."
          [["第一项权重" 1 10 1 4] ["第二项权重" 1 10 1 2] ["第三项权重" 1 10 1 1] ["第四项权重" 1 10 1 1]]
          (fn [ws]
            (let [ps (normalize ws) h (entropy ps) terms (mapv term ps)]
              {:bars (comparison ps terms) :legend ["概率" "对熵的贡献 / bit"]
               :metrics [["权重之和" (sum ws)] ["平均信息量" h "bit"] ["加权几何平均" (pow 2 (- h))]]
               :steps [(step "归一化" "各权重除以 " (fmt (sum ws)) ", 得 " (str/join ", " (map fmt ps)) ".")
                       (step "自信息" "依次计算 −log₂pᵢ 得 " (str/join ", " (map (comp fmt info) ps)) " bit.")
                       (step "平均" (str/join " + " (map fmt terms)) " = " (fmt h) " bit, 所以 ∏pᵢ^pᵢ = 2^(−H) = " (fmt (pow 2 (- h))) ".")]})))

   "7.2-2"
   (model "一次公平掷骰的信息量" "先选 6 个面, 再与 4 面和 8 面比较. 哪些面数对应整数 bit?"
          [["面数 n" 2 64 1 6]]
          (fn [[n]]
            (let [k (long (Math/floor (log2 n))) h (log2 n)]
              {:lines [["均匀分布" (points (states 64) log2)] ["2 的幂" (points [1 2 4 8 16 32 64] log2)] ["当前" [[n h]]]]
               :axes ["等可能结果数 n" "每次试验的熵 / bit"]
               :metrics [["各面概率" (/ 1.0 n)] ["各面贡献" (/ h n)] ["总熵" h "bit"]]
               :steps [(step "每面" "任意一面出现时, 信息量都是 log₂ " (fmt n) " = " (fmt h) " bit.")
                       (step "求和" (fmt n) " 项相加, 每项为 " (fmt (/ h n)) " bit, 得 H = " (fmt h) " bit.")
                       (step "比较" "相对于 " (fmt (pow 2 k)) " 个等可能结果, 每次多得到 " (fmt (- h k)) " bit.")]})))

   "7.3"
   (model "混合分布的熵" "混合两枚正面概率不同的硬币. 知道用了哪一枚, 与只看到结果相比, 不确定性会减少多少?"
          [["硬币 A 的正面概率" 0 1 0.01 0.2] ["硬币 B 的正面概率" 0 1 0.01 0.8] ["抽到 A 的概率" 0 1 0.01 0.5]]
          (fn [[p q w]]
            (let [mix (fn [a b t] (+ (* a t) (* b (- 1 t))))
                  x (mix p q w) y (mix (hb p) (hb q) w)]
              {:lines [["二元熵" (points (linspace 0 1 120) hb)] ["两点连线" [[p (hb p)] [q (hb q)]]]
                       ["未知硬币" [[x (hb x)]]] ["已知硬币" [[x y]]]]
               :axes ["正面概率" "熵 / bit"]
               :metrics [["混合正面概率" x] ["未知硬币" (hb x)] ["已知硬币" y] ["减少量" (max 0.0 (- (hb x) y))]]
               :steps [(step "先混合" "正面概率 wp + (1−w)q = " (fmt x) ", 对应熵 " (fmt (hb x)) " bit.")
                       (step "先求熵" "两枚硬币各自的熵分别为 " (fmt (hb p)) " 和 " (fmt (hb q)) ", 加权平均 " (fmt y) " bit.")
                       (step "凹性" "曲线在弦的上方或与它重合. 在当前混合比例下, 高度差为 " (fmt (max 0.0 (- (hb x) y))) " bit.")]})))

   "7.3-1"
   (model "用切线检验对数不等式" "取 x = 2 检查原书的符号, 再移到 x = 1 查看相切点."
          [["自变量 x" 0.05 4 0.01 2]]
          (fn [[x]]
            (let [l (ln x) t (dec x)]
              {:lines [["ln x" (points (linspace 0.05 4 160) ln)] ["切线 x−1" [[0.05 -0.95] [4 3]]]
                       ["原书 1−x" [[0.05 0.95] [4 -3]]] ["当前差距" [[x l] [x t]]]]
               :axes ["x" "函数值"]
               :metrics [["ln x" l] ["x−1" t] ["切线高出" (- t l)] ["原式在此成立" (if (<= l (- t)) "是" "否")]]
               :steps [(step "斜率" "ln x 在 1 处的导数是 1, 切线在 x = " (fmt x) " 处的值为 " (fmt t) ".")
                       (step "上界" "二阶导数 −1/x² = " (fmt (/ -1.0 (sq x))) " < 0. 正确不等式为 ln x ≤ x−1.")
                       (step "排印核对" "原式右端 1−x = " (fmt (- t)) ". " (if (> x 1) "此处小于 ln x, 已构成反例." "将 x 调到 1 的右侧即可见反例."))]})))

   "7.3-2"
   (model "逐项验证 Gibbs 不等式" "让两个二元分布相同, 再逐渐分开. 检查相加后能否达到零上界."
          [["分布 P 的首项 p" 0.01 0.99 0.01 0.7] ["分布 Q 的首项 q" 0.01 0.99 0.01 0.4]]
          (fn [[p q]]
            (let [ps (binary p) qs (binary q)
                  terms (mapv (fn [a b] (* a (ln (/ b a)))) ps qs)
                  bounds (mapv - qs ps)
                  g #(sum (map (fn [a b] (* a (ln (/ b a)))) ps (binary %)))]
              {:lines [["Σ pᵢ ln(qᵢ/pᵢ)" (points (linspace 0.01 0.99 130) g)] ["上界" [[0.01 0] [0.99 0]]]
                       ["当前" [[q (g q)]]] ["等号" [[p 0]]]]
               :axes ["q" "加权对数和 / nat"]
               :metrics [["第一项" (first terms)] ["第二项" (second terms)] ["总和" (sum terms)] ["D(P‖Q)" (max 0.0 (/ (- (sum terms)) (ln 2))) "bit"]]
               :steps [(step "套用切线" "ln(qᵢ/pᵢ) ≤ qᵢ/pᵢ−1, 因此乘 pᵢ 后, 两个上界分别是 " (fmt (first bounds)) " 和 " (fmt (second bounds)) ".")
                       (step "加总" "Σ(qᵢ−pᵢ) = 0. 实际对数和为 " (fmt (sum terms)) ", 仅 P = Q 时取等号.")]})))

   "7.3-3"
   (model "独立的两个结果一起记录" "把其中一个变量调成确定事件, 比较联合熵和另一个变量的熵."
          [["P(X=1)" 0 1 0.01 0.5] ["P(Y=1)" 0 1 0.01 0.25]]
          (fn [[p q]]
            (let [ps (prod p q)]
              {:bars (mapv (fn [k a] [k a (term a)]) ["11" "10" "01" "00"] ps)
               :legend ["联合概率" "对熵的贡献 / bit"]
               :metrics [["H(X)" (hb p)] ["H(Y)" (hb q)] ["联合熵" (entropy ps)] ["两熵之和" (+ (hb p) (hb q))]]
               :steps [(step "乘积" "X 和 Y 独立, P(1,1) = " (fmt p) " × " (fmt q) " = " (fmt (first ps)) ".")
                       (step "拆对数" "对非零项, −log₂(pᵢqⱼ) = −log₂pᵢ − log₂qⱼ. 前一部分对 j 求和后乘 Σqⱼ = 1.")
                       (step "合计" "两部分相加为 " (fmt (hb p)) " + " (fmt (hb q)) " = " (fmt (entropy ps)) " bit, 与直接计算四项一致.")]})))

   "7.3-4"
   (model "合并 A 和 B 的代价" "固定两项的总概率, 改变两项之间的分配. 何时丢失的信息最多?"
          [["A 与 B 合计概率 m" 0.01 1 0.01 0.5] ["A 在两者中的占比 x" 0 1 0.01 0.5]]
          (fn [[m x]]
            (let [a (* m x) b (- m a) f #(* m (hb %)) h (entropy [a b (- 1 m)])]
              {:lines [["损失 mH(x)" (points (linspace 0 1 120) f)] ["当前" [[x (f x)]]]]
               :axes ["A 在合并项中的占比" "损失 / bit"]
               :metrics [["合并前" h] ["合并后" (hb m)] ["损失" (f x)] ["最大损失" m]]
               :steps [(step "合并前" "A 和 B 的概率分别为 " (fmt a) " 和 " (fmt b) ", 共贡献 " (fmt (+ (term a) (term b))) " bit.")
                       (step "合并后" "两者合成的单项只贡献 " (fmt (term m)) " bit. 其他项保持不变.")
                       (step "差值" "损失等于遇到合并项的概率乘其内部二元熵, 即 " (fmt m) " × " (fmt (hb x)) " = " (fmt (f x)) " bit.")]})))

   "7.4"
   (model "知道输入后, 输出还剩多少不确定性?" "设 Y 以固定概率把 X 翻转. 将翻转概率设为 1/2, 检查知道 X 是否仍有帮助."
          [["输入取 1 的概率 p" 0 1 0.01 0.7] ["翻转概率 e" 0 1 0.01 0.1]]
          (fn [[p e]]
            (let [q (+ (* p (- 1 e)) (* (- 1 p) e)) hx (hb p) hy (hb q) c (hb e)
                  var (sum (for [a (binary q) :when (pos? a)] (* a (sq (- (info a) hy)))))]
              {:bars [["H(X)" hx] ["H(Y)" hy] ["H(Y|X)" c] ["H(X,Y)" (+ hx c)]] :axes ["信息量" "bit"]
               :metrics [["输出取 1" q] ["条件熵" c "bit"] ["互信息" (max 0.0 (- hy c)) "bit"] ["输出自信息方差" var "bit²"]]
               :steps [(step "输出分布" "P(Y=1) = p(1−e) + (1−p)e = " (fmt q) ".")
                       (step "条件化" "已知 X 时, 两种输入的条件熵都是 H(e) = " (fmt c) " bit. 联合熵 H(X) + H(Y|X) = " (fmt (+ hx c)) " bit.")
                       (step "波动" "输出自信息以 H(Y) = " (fmt hy) " 为均值, 加权平方偏差为 " (fmt var) " bit².")]})))

   "7.4-1"
   (model "偏向一个结果会损失多少熵?" "保持其他结果等可能, 把第一项权重调回 1. 观察 H 和 log₂n 的差距."
          [["结果数 n" 2 16 1 6] ["首项相对权重" 0 12 0.1 3]]
          (fn [[n w]]
            (let [u (/ 1.0 n) ps (normalize (cons w (repeat (long (dec n)) 1))) h (entropy ps)
                  gap (max 0.0 (- (log2 n) h))]
              {:bars (comparison ps (repeat u)) :legend ["当前分布" "均匀分布"]
               :metrics [["首项概率" (first ps)] ["当前熵" h] ["最大熵" (log2 n)] ["差距" gap "bit"]]
               :steps [(step "比较" "Gibbs 不等式中令 qᵢ = 1/n = " (fmt u) ".")
                       (step "移项" "D(P‖U) = Σ pᵢ log₂(npᵢ) = log₂ n − H(P) = " (fmt gap) " bit.")
                       (step "等号" (if (== w 1) "各项相等, 当前已达到最大熵." "只有全部权重相同时差距才归零."))]})))

   "7.4-2"
   (model "一次二元选择的两份贡献" "左右对称地移动 p. 两个单项互换位置时, 总熵怎样变化?"
          [["成功概率 p" 0 1 0.01 0.5]]
          (fn [[p]]
            (let [q (- 1 p) xs (linspace 0 1 160)]
              {:lines [["成功项" (points xs term)] ["失败项" (points xs #(term (- 1 %)))]
                       ["总熵" (points xs hb)] ["当前" [[p (hb p)]]]]
               :axes ["p" "bit"]
               :metrics [["成功项" (term p)] ["失败项" (term q)] ["H(p)" (hb p)] ["H(1−p)" (hb q)]]
               :steps [(step "两项" "p log₂(1/p) + q log₂(1/q) = " (fmt (term p)) " + " (fmt (term q)) " = " (fmt (hb p)) " bit.")
                       (step "对称" "交换概率后, 成功率变为 " (fmt q) ", 熵仍为 " (fmt (hb q)) " bit.")
                       (step "峰值" "内部导数 log₂(q/p) 在 p = 1/2 时为零. 当前距最大值还差 " (fmt (- 1 (hb p))) " bit.")]})))

   "7.4-3"
   (model "记录完整序列或只记成功次数" "一条柱组对应 k 次成功. 在同一组内丢掉顺序, 比较两种记录的熵贡献."
          [["试验次数 n" 1 20 1 6] ["成功概率 p" 0.01 0.99 0.01 0.5]]
          (fn [[n p]]
            (let [ks (range (inc (long n))) prob #(binom n p %)
                  seqprob #(* (pow p %) (pow (- 1 p) (- n %)))
                  full #(* (choose n %) (term (seqprob %))) h (entropy (map prob ks))
                  k (long (Math/floor (* n p)))]
              {:bars (mapv (fn [i] [(str i) (full i) (term (prob i))]) ks)
               :legend ["完整序列贡献" "计数贡献"]
               :metrics [["序列数" (pow 2 n)] ["序列熵" (* n (hb p))] ["计数熵" h] ["丢失顺序" (max 0.0 (- (* n (hb p)) h)) "bit"]]
               :steps [(step "分组" "例如 k = " k ", 共有 " (fmt (choose n k)) " 条序列, 每条概率为 " (fmt (seqprob k)) ".")
                       (step "保留次序" "按单条序列的概率算熵再求和, 得 " (fmt (sum (map full ks))) " bit. 这与 nH(p) 一致.")
                       (step "合并" "只记次数时, 同组概率先相加. 第 " k " 组概率为 " (fmt (prob k)) ", 全部计数的熵为 " (fmt h) " bit.")]})))

   "7.4-4"
   (model "等到首次失败的时间" "拖动停止观察的轮次. 比较前几轮的熵贡献和无穷级数的总和."
          [["每轮成功概率 p" 0.01 0.99 0.01 0.75] ["观察轮次 N" 1 100 1 10]]
          (fn [[p n]]
            (let [q (- 1 p) h (/ (hb p) q) tail (pow p n)
                  ps (mapv #(* q (pow p (dec %))) (states 100))
                  hs (vec (reductions + 0.0 (map term ps))) y (hs (long n))]
              {:lines [["前 N 项" (mapv vector (range 101) hs)] ["无穷和" [[0 h] [100 h]]] ["当前" [[n y]]]]
               :axes ["轮次 N" "累计熵贡献 / bit"]
               :metrics [["平均轮次" (/ 1.0 q)] ["尚未失败" tail] ["前 N 项" y "bit"] ["总熵" h "bit"]]
               :steps [(step "概率" "第 N 轮首次失败需先连续成功 N−1 轮. p^(N−1)q = " (fmt (ps (dec (long n)))) ".")
                       (step "期望" "失败之前平均成功 p/q = " (fmt (/ p q)) " 次. 故 H = −log₂q − (p/q)log₂p = " (fmt h) " bit.")
                       (step "尾部" "后续各项还贡献 " (fmt (max 0.0 (- h y))) " bit. 这里没有把未失败的情况合并为一项.")]})))

   "7.4-5"
   (model "概率和收敛, 熵却发散" "让截断位置 N 按 2 的幂增加. 即使质量已接近 1, 熵的下界仍会无止境地增大."
          [["截断指数 k, N = 2ᵏ" 3 17 1 12]]
          (fn [[k]]
            (let [{:keys [upper lower items]} @partials a (* 0.5 (+ upper lower))
                  hs (mapv (fn [[n w b]] (/ (+ b (* w (log2 a))) a)) items)
                  bound (fn [i] (max 0.0 (/ (ln (/ (ln (inc (pow 2 i))) (ln 3))) (* upper (ln 2)))))
                  j (dec (long k)) [n w] (items j)]
              {:lines [["熵的部分和" (mapv vector (states 17) hs)] ["积分下界" (points (states 17) bound)] ["当前" [[k (hs j)]]]]
               :axes ["k = log₂ N" "bit"]
               :metrics [["截断位置 N" n] ["已计概率" (/ w a)] ["熵的部分和" (hs j)] ["下界" (bound k)]]
               :steps [(step "归一化" "令 wₙ = 1/(n ln²n). 累加到 2¹⁷ 后用积分夹住尾项, 得 A ≈ " (fmt a) ", 估计误差 ≤ " (fmt (* 0.5 (- upper lower))) ".")
                       (step "比较" "pₙ = wₙ/A. 对 n ≥ 3, A ln²n > 1, 故单项熵至少是 1/(A ln 2 · n ln n).")
                       (step "积分" "从 3 积到 N+1 得到下界 ln(ln(N+1)/ln 3)/(A ln 2) ≈ " (fmt (bound k)) ". 分子按 ln ln N 增长, 没有有限上限.")]})))

   "7.5"
   (model "已知均值还能有多少种分布?" "三个结果取值为 1, 2, 3, 均值固定为 2. 调整两端的总权重, 看哪个分布熵最大."
          [["中间结果相对权重" 0 10 0.05 2]]
          (fn [[w]]
            (let [[x y z :as ps] (normalize [1 w 1]) h #(entropy [% (- 1 (* 2 %)) %]) u (/ 1.0 3)]
              {:lines [["可行分布的熵" (points (linspace 0 0.5 120) h)] ["当前" [[x (h x)]]] ["最大熵" [[u (h u)]]]]
               :axes ["单端概率 x" "熵 / bit"]
               :metrics [["每端概率" x] ["中间概率" y] ["均值" (moment ps 1)] ["熵" (h x) "bit"]]
               :steps [(step "约束" "均值方程减去两倍归一化方程, 得 p₃ − p₁ = 0. 当前 p₁ = p₃ = " (fmt z) ".")
                       (step "剩余自由度" "令 p₁ = x, 则 p₂ = 1−2x = " (fmt y) ". 每个 0 ≤ x ≤ 1/2 都可行.")
                       (step "选取" "x = 1/3 恰好满足约束, 达到 log₂3 = " (fmt (log2 3)) " bit. 当前差距为 " (fmt (max 0.0 (- (log2 3) (h x)))) " bit.")]})))

   "7.5-1"
   (model "固定行和与列和" "调节关联强度. 当它回到 0 时, 对比联合熵和两个边缘熵之和."
          [["第一行和 R" 0.05 0.95 0.01 0.6] ["第一列和 C" 0.05 0.95 0.01 0.4] ["向可行边界移动" -100 100 1 50 "%"]]
          (fn [[r c d]]
            (let [lo (max 0.0 (dec (+ r c))) hi (min r c) u (* r c)
                  x (+ u (* 0.01 (abs d) (- (if (neg? d) lo hi) u)))
                  ps (mapv #(max 0.0 %) [x (- r x) (- c x) (+ (- 1 r c) x)])
                  qs (prod r c) h (entropy ps) maxh (+ (hb r) (hb c))]
              {:bars (mapv vector ["(1,1)" "(1,2)" "(2,1)" "(2,2)"] ps qs)
               :legend ["当前联合概率" "独立时的概率"]
               :metrics [["左上格" x] ["独立时左上格" u] ["联合熵" h] ["最大熵" maxh "bit"]]
               :steps [(step "可行区间" "若左上格为 x, 其他三格为 R−x, C−x, 1−R−C+x. 非负性给出 " (fmt lo) " ≤ x ≤ " (fmt hi) ".")
                       (step "独立" "按行列边缘概率相乘得到 x = RC = " (fmt u) ", 这时 H = H(R)+H(C) = " (fmt maxh) " bit.")
                       (step "比较" "Gibbs 不等式给出与独立分布的相对熵非负. 当前差距为 " (fmt (max 0.0 (- maxh h))) " bit.")]})))

   "7.5-2"
   (model "Jaynes 的六面骰子" "先复算平均点数 4.5 的例子, 再把均值调到 3.5, 看公比 x 如何回到 1."
          [["指定平均点数 M" 1.1 5.9 0.1 4.5]]
          (fn [[m]]
            (let [{:keys [t ps]} (solve-mean 6 m 0.0) x (exp t) z (sum (map #(pow x %) (states 6)))]
              {:bars (comparison ps (repeat (/ 1.0 6))) :legend ["最大熵解" "公平骰子"]
               :metrics [["公比 x" x] ["归一化 A" z] ["复算均值" (moment ps 1)] ["熵" (entropy ps) "bit"]]
               :steps [(step "乘子" "均值和归一化约束使 ln pᵢ 关于 i 呈线性, 即 pᵢ = xⁱ/A. 相邻概率比恒为 x.")
                       (step "求根" "消去 A, 令 Σ(i−" (fmt m) ") x^(i−1) = 0. 对 ln x 二分求得 x = " (fmt x) ".")
                       (step "代回" "A = Σxⁱ = " (fmt z) ". 因此 p₁ = " (fmt (first ps)) ", p₆ = " (fmt (peek ps)) ".")
                       (step "验证" "重新计算 Σ i pᵢ = " (fmt (moment ps 1)) ". 当 x = 1 时, 六项都是 1/6.")]})))

   "7.5-3"
   (model "再指定二阶矩" "让均值固定, 调节二阶矩在可行区间中的位置. 比较只约束均值与同时约束两个矩时的分布."
          [["状态数 N" 3 12 1 6] ["均值在 [1,N] 的位置" 10 90 1 70 "%"] ["二阶矩在区间中的位置" 5 95 1 40 "%"]]
          (fn [[n a b]]
            (let [m (+ 1 (* 0.01 a (dec n))) v (- m (Math/floor m))
                  lo (+ (sq m) (* v (- 1 v))) hi (+ (sq m) (* (dec m) (- n m))) s (+ lo (* 0.01 b (- hi lo)))
                  {:keys [t u ps]} (solve-both n m s) prior (:ps (solve-mean n m 0.0))]
              {:bars (comparison ps prior) :legend ["固定 M 和 S" "只固定 M"]
               :metrics [["复算均值 M" (moment ps 1)] ["复算二阶矩 S" (moment ps 2)] ["方差" (- s (sq m))] ["熵" (entropy ps) "bit"]]
               :steps [(step "边界" "均值 M = " (fmt m) ". 集中在最近整数上时 S 最小为 " (fmt lo) ", 集中在两端时最大为 " (fmt hi) ". 此处目标 S = " (fmt s) ".")
                       (step "两重求根" "令 pᵢ ∝ xⁱ y^(i²). 固定 y, 二分求 x 使均值达到 M. 再二分调整 y 使二阶矩达到 S.")
                       (step "解" "x = " (fmt (exp t)) ", y = " (fmt (exp u)) ". 相邻概率比变为 x y^(2i+1), y = 1 时退回几何级数.")
                       (step "比较" "只限制均值时 S = " (fmt (moment prior 2)) ". 再加入二阶矩约束, 最大熵减少 " (fmt (max 0.0 (- (entropy prior) (entropy ps)))) " bit.")]})))

   "7.6"
   (model "从已知事实到初始概率" "仍用六面骰子. 依次加入均值和分布宽度的信息, 比较三种约束下允许的最大熵."
          [["均值 M" 1.5 5.5 0.1 4.5] ["二次项系数 u" -1 1 0.05 -0.5]]
          (fn [[m u]]
            (let [a (:ps (solve-mean 6 m 0.0)) b (:ps (solve-mean 6 m u))
                  h (log2 6) ha (entropy a) hb2 (entropy b)]
              {:bars [["无约束" h] ["固定均值" ha] ["固定两矩" hb2]] :axes ["已知量" "最大熵 / bit"]
               :metrics [["均匀熵" h] ["仅均值" ha] ["均值与二阶矩" hb2] ["总减少量" (max 0.0 (- h hb2)) "bit"]]
               :steps [(step "仅知六面" "均匀分布的均值为 3.5, 最大熵为 " (fmt h) " bit.")
                       (step "加入均值" "要求均值为 " (fmt m) " 后, 最大熵解的二阶矩为 " (fmt (moment a 2)) ", 熵为 " (fmt ha) " bit.")
                       (step "再加一条事实" "用 ln pᵢ 中 i² 的系数 u 指定另一可行二阶矩 " (fmt (moment b 2)) ". 在这个约束下最多有 " (fmt hb2) " bit. u = 0 时两种解重合.")]})))})

