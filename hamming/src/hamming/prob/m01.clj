(ns hamming.prob.m01
  "有限样本空间. 图和推导共用同一次枚举的结果."
  (:require [hamming.prob.math :refer :all]))

(defn- lab [title hint params run]
  {:title title :hint hint :params params :run #(run (mapv long %))})

(defn- ratio-text [x n] (str x "/" n " = " (pct (/ (double x) n))))

(defn- matrix [nr nc f]
  (mapv (fn [i] (mapv (partial f i) (range 1 (inc nc)))) (range 1 (inc nr))))

(defn- heads [n i]
  (apply str (for [j (reverse (range n))] (if (bit-test (long i) j) "H" "T"))))

(defn- hand [suits ranks highlight]
  (let [marks ["♠" "♥" "♣" "♦"]]
    {:grid (matrix suits ranks (fn [i j] (if (highlight i j) 1 0)))
     :cells (matrix suits ranks (fn [i j] (str (marks (dec i)) (case j 1 "A" 11 "J" 12 "Q" 13 "K" j))))
     :legend ["其余牌" "符合条件"]}))

(defn- unique-seq [n m]
  (vec (reductions * 1.0 (map #(max 0.0 (- 1 (/ (double %) n))) (range m)))))

(defn- bounds [kind n skip]
  (let [a (inc skip)
        [f integ df] (case kind
                       1 [#(/ 1.0 %) ln #(/ -1.0 (sq %))]
                       2 [#(/ 1.0 (sq %)) #(/ -1.0 %) #(/ -2.0 (pow % 3))]
                       3 [ln #(* % (dec (ln %))) #(/ 1.0 %)])
        exact (sum (map f (range 1 (inc n))))
        head (sum (map f (range 1 a)))
        trap (+ head (- (integ n) (integ a)) (* 0.5 (+ (f a) (f n))))
        tangent (+ trap (/ (- (df n) (df a)) 8.0))
        mid (+ head (- (integ (+ n 0.5)) (integ (- a 0.5))))]
    [(min trap tangent) exact (max trap tangent) mid]))

(def models
  {"1.1"
   (lab "相位差决定干涉项" "两条路径对同一出口各贡献大小 1/2 的振幅. 移动相位, 比较相干叠加与无干涉的结果."
        [["相位差" 0 360 5 90 "°"]]
        (fn [[d]]
          (let [f (fn [x] (+ 0.5 (* 0.5 (Math/cos (Math/toRadians (double x))))))
                p (f d)]
            {:metrics [["出口概率" p] ["无干涉" 0.5] ["交叉项" (- p 0.5)]]
             :steps [["单项平方" "两个模平方相加, 1/4 + 1/4 = 1/2."]
                     ["复振幅" (str "另加 2 × (1/2)² cos(" d "°) = " (fmt (- p 0.5)) ".")]
                     ["取模平方" (str "|(1 + exp(iφ))/2|² = " (fmt p) ".")]]
             :lines [["相干" (points (range 0 361 3) f)] ["无干涉" [[0 0.5] [360 0.5]]] ["当前" [[d p]]]]
             :axes ["相位差 / °" "概率"]})))
   "1.2"
   (lab "同一观察支持多少种模型" "固定抛掷 20 次. 改变观察到的正面次数, 比较两种候选模型对这次观察的预测."
        [["观察到的正面次数" 0 20 1 12] ["模型 B 正面率" 10 90 5 70 "%"]]
        (fn [[k r]]
          (let [p (/ r 100.0) xs (range 21) a (binom 20 0.5 k) b (binom 20 p k)]
            {:metrics [["公平模型" a] ["模型 B" b] ["似然比 B/A" (/ b a)]]
             :steps [["约定" "假设每次独立, 各模型内部的正面率相同."]
                     ["预测" (str "正好 " k " 次正面有 " (long (choose 20 k)) " 种次序, 每种按 pᵏ(1−p)²⁰⁻ᵏ 赋权.")]
                     ["比较" (str "两者对本次结果给出的概率之比为 " (fmt (/ b a)) ". 仍有其他模型与数据相容.")]]
             :lines [["公平" (points xs #(binom 20 0.5 %))] ["模型 B" (points xs #(binom 20 p %))]
                     ["观测位置" [[k a] [k b]]]]
             :axes ["正面次数" "概率"]})))
   "1.3"
   (lab "有限频率能告诉我们什么" "保持种子不变再增加试验次数, 观察频率如何围绕给定的正面概率波动."
        [["投掷次数" 10 300 5 100] ["种子" 1 100 1 8] ["正面率" 5 95 5 50 "%"]]
        (fn [[n seed r]]
          (let [p (/ r 100.0) u (rng seed)
                counts (reductions + (repeatedly n #(if (< (u) p) 1 0)))
                freqs (mapv (fn [j k] [j (/ (double k) j)]) (range 1 (inc n)) counts)]
            {:metrics [["正面次数" (last counts)] ["频率" (second (peek freqs))] ["设定概率" p]]
             :steps [["建模" (str "预先设 p = " (fmt p) ", 每个均匀样本小于 p 时记作正面.")]
                     ["观测" (str "f = " (ratio-text (last counts) n) ". 这条有限记录没有决定后续无限次试验的结果.")]]
             :lines [["累计频率" freqs] ["设定概率" [[1 p] [n p]]]] :axes ["试验次数" "正面比例"]})))
   "1.4"
   (lab "把多次投掷合成一次试验" "一次掷出多枚可区分的骰子. 比较完整的有序结果数和只记录点数和时的记录种类."
        [["骰子枚数" 1 5 1 4] ["每枚面数" 2 8 1 6]]
        (fn [[n m]]
          (let [size #(long (pow m %)) kinds #(inc (* (dec m) %))]
            {:metrics [["有序结果" (size n)] ["可能总和" (kinds n)] ["最小总和" n] ["最大总和" (* m n)]]
             :steps [["区分骰子" (str "每个位置可填 " m " 种面值, " n " 个位置共 " (size n) " 种.")]
                     ["只取总和" (str "从 " n " 到 " (* n m) " 共 " (kinds n) " 种记录. 多个有序结果可能合成一种记录.")]]
             :bars (mapv (fn [k] [(str k " 枚") (size k) (kinds k)]) (range 1 (inc n)))
             :legend ["有序结果" "总和种数"]})))
   "1.5"
   (lab "交换标签以后" "给第一个面额外权重, 再想象交换第一面和第二面的号码. 什么情况下概率保持不变?"
        [["面数" 2 12 1 6] ["第一面权重" 1 6 1 1]]
        (fn [[n w]]
          (let [z (+ w (dec n)) p (/ 1.0 z)]
            {:metrics [["第一面" (* w p)] ["第二面" p] ["交换前后差" (* (dec w) p)]]
             :steps [["归一化" (str "权重之和为 " w " + " (dec n) " = " z ".")]
                     ["可交换性" (str "号码 1 的概率由 " (pct (* w p)) " 变为 " (pct p) ". 权重都为 1 时得到 1/" n ".")]]
             :bars (mapv (fn [k] [(str k) (* p (if (= k 1) w 1)) (* p (if (= k 2) w 1))]) (range 1 (inc n)))
             :legend ["原标签" "交换 1 和 2"]})))
   "1.5-1"
   (lab "骰面上的两个事件" "上行标出不超过门槛的面, 下行标出偶数面. 两行能同时选中同一列."
        [["门槛" 1 6 1 4] ["面数" 6 12 1 6]]
        (fn [[k n]]
          (let [e (quot n 2)]
            {:metrics [["不超过门槛" (/ (double k) n)] ["偶数面" (/ (double e) n)] ["两者兼有" (quot k 2) "面"]]
             :steps [["逐面相加" (str "共有 " k " 个面不超过 " k ", 概率为 " (ratio-text k n) ".")]
                     ["改选偶数" (str "2, 4, …, " (* 2 e) " 共 " e " 面, 概率为 " (ratio-text e n) ".")]]
             :grid (matrix 2 n (fn [i j] (if (= i 1) (if (<= j k) 1 0) (if (even? j) 2 0))))
             :cells (matrix 2 n (fn [_ j] (str j))) :legend ["未选中" "不超过门槛" "偶数"]})))
   "1.5-2"
   (lab "四种花色里的同一点数" "每行一种花色, 每列一个点数. 改变目标点数或保留的点数种类."
        [["目标点数" 1 9 1 7] ["每种花色牌数" 9 13 1 13]]
        (fn [[k n]]
          (merge (hand 4 n (fn [_ j] (= j k)))
                 {:metrics [["牌数" (* 4 n)] ["合格牌" 4] ["概率" (/ 1.0 n)]]
                  :steps [["按列选牌" (str "点数 " k " 在四行各出现一次, 每张概率均为 1/" (* 4 n) ".")]
                          ["消去花色" (str "4/(" n "×4) = 1/" n " = " (pct (/ 1.0 n)) ".")]]})))
   "1.5-3"
   (lab "一整行黑桃" "让牌组保留前若干种花色. 黑桃始终在第一行, 观察分母怎样变化."
        [["保留花色数" 1 4 1 4] ["每种花色牌数" 4 13 1 13]]
        (fn [[m n]]
          (merge (hand m n (fn [i _] (= i 1)))
                 {:metrics [["黑桃" n "张"] ["总牌数" (* n m)] ["概率" (/ 1.0 m)]]
                  :steps [["按行选牌" (str "命中整行 " n " 个点数, 其余 " (* n (dec m)) " 张都排除.")]
                          ["归一化" (str (ratio-text n (* m n)) ". 改变每种花色牌数不改变概率.")]]})))
   "1.6"
   (lab "硬币与骰子的直积" "两行分别表示正反面. 先看公平硬币, 再改变正面率, 此时仍假设硬币与骰子独立."
        [["骰子面数" 2 8 1 6] ["正面率" 10 90 5 50 "%"]]
        (fn [[n r]]
          (let [p (/ r 100.0) a (/ p n) b (/ (- 1 p) n)]
            {:metrics [["有序结果" (* 2 n)] ["正面且掷出 1" a] ["反面且掷出 1" b]]
             :steps [["相乘" (str "P(H,1) = " (fmt p) " × 1/" n " = " (fmt a) ".")]
                     ["边缘概率" (str "每列上下相加得到 " (fmt (+ a b)) ", 与硬币偏置无关.")]]
             :grid [(vec (repeat n 1)) (vec (repeat n 2))]
             :cells (matrix 2 n (fn [i _] (pct (if (= i 1) a b)))) :legend ["空" "正面" "反面"]})))
   "1.6-1"
   (lab "有序骰子对" "横向读第二枚骰子, 纵向读第一枚. 互换两个点数一般会落在不同格子."
        [["第一枚面数" 2 8 1 6] ["第二枚面数" 2 8 1 6]]
        (fn [[n m]]
          (let [z (* n m) k (min n m)]
            {:metrics [["有序对" z] ["每格概率" (/ 1.0 z)] ["同点概率" (/ (double k) z)]]
             :steps [["展开" (str n " 行各 " m " 格, 总计 " z " 格.")]
                     ["对角线" (str "相同点数可取 1 到 " k ", 同点概率 " (ratio-text k z) ".")]]
             :grid (matrix n m #(if (= %1 %2) 2 1)) :cells (matrix n m #(str %1 "," %2))
             :legend ["空" "不同点" "同点"]})))
   "1.6-2"
   (lab "把硬币结果排成表" "H 是正面, T 是反面. 每增加一次投掷, 每个原有结果分成两个."
        [["投掷次数" 1 5 1 3]]
        (fn [[n]]
          (let [z (bit-shift-left 1 n) m (min 4 z) r (quot z m)]
            {:metrics [["结果数" z] ["每串概率" (/ 1.0 z)]]
             :steps [["编码" (str "从全 T 到全 H 为 " n " 个二选一位置, 共有 2^" n " 种.")]
                     ["赋权" (str "每次独立取 1/2, 所以每串概率为 " (ratio-text 1 z) ".")]]
             :grid (matrix r m (fn [_ j] (if (even? j) 1 2)))
             :cells (matrix r m (fn [i j] (heads n (+ (* (dec i) m) (dec j)))))
             :legend ["空" "末次 H" "末次 T"]})))
   "1.6-3"
   (lab "从 A 到 D 逐段选路" "每段都独立等概率选择一条线. 改变一个路段的备选数, 看整条路线的概率."
        [["A 到 B" 1 9 1 6] ["B 到 C" 1 9 1 7] ["C 到 D" 1 9 1 5]]
        (fn [[a b c]]
          (let [z (* a b c)]
            {:metrics [["到 C 的路径" (* a b)] ["到 D 的路径" z] ["指定路径概率" (/ 1.0 z)]]
             :steps [["组合" (str a " × " b " × " c " = " z ". 每到一个新站都可以再独立选择.")]
                     ["相乘" (str "1/" a " × 1/" b " × 1/" c " = " (pct (/ 1.0 z)) ".")]]
             :svg (str
                   (apply str (for [[x n color] [[50 a "#69e3ca"] [250 b "#ffb878"] [450 c "#91bbff"]] i (range n)]
                                (str "<path d='M" x " 136 q100 " (* (- (* 2 i) (dec n)) 27) " 200 0' stroke='" color "' fill='none' stroke-width='2'/>")))
                   (apply str (map-indexed (fn [i s] (str "<g transform='translate(" (+ 50 (* i 200)) " 136)'><circle r='18' fill='#f4f7f9'/><text y='6' text-anchor='middle' fill='#102337' font-size='17'>" s "</text></g>")) "ABCD")))
             :legend [(str a " 条") (str b " 条") (str c " 条")]})))
   "1.7"
   (lab "两个子集的并与交" "在 1 到 24 中选两个倍数集合. 若直接相加, 相交的格子就会计算两次."
        [["集合 A 的因数" 2 8 1 2] ["集合 B 的因数" 2 8 1 3]]
        (fn [[a b]]
          (let [code (fn [k] (+ (if (zero? (mod k a)) 1 0) (if (zero? (mod k b)) 2 0)))
                h (frequencies (map code (range 1 25))) ab (h 3 0) u (- 24 (h 0 0))
                pos (fn [i j] (+ (* 6 (dec i)) j))]
            {:metrics [["交集大小" ab] ["并集大小" u] ["并集概率" (/ u 24.0)]]
             :steps [["分开数" (str "A 有 " (quot 24 a) " 个, B 有 " (quot 24 b) " 个.")]
                     ["去重复" (str "减掉重叠的 " ab " 个, 得到 " (ratio-text u 24) ".")]]
             :grid (matrix 4 6 #(code (pos %1 %2))) :cells (matrix 4 6 #(str (pos %1 %2)))
             :legend ["均不满足" "仅 A" "仅 B" "同时满足"]})))
   "1.7-1"
   (lab "给三次抛掷的结果着色" "移动正面数门槛, 看恰好命中的有序串. 投掷总次数固定为 3."
        [["恰好几个正面" 0 3 1 1]]
        (fn [[k]]
          (let [n (long (choose 3 k)) idx (fn [i j] (+ (* 4 (dec i)) (dec j)))]
            {:metrics [["命中序列" n] ["全部序列" 8] ["概率" (/ n 8.0)]]
             :steps [["挑位置" (str "选 " k " 个位置放 H, 其余位置填 T, 得到 " n " 种.")]
                     ["相加" (str "各占 1/8, 合并后为 " (ratio-text n 8) ".")]]
             :grid (matrix 2 4 #(if (= (Long/bitCount (long (idx %1 %2))) k) 1 0))
             :cells (matrix 2 4 #(heads 3 (idx %1 %2))) :legend ["排除" "命中"]})))
   "1.7-2"
   (lab "骰子和的反对角线" "改变目标和. 只有和为 7 时, 每一行都恰好有一格命中."
        [["目标和" 2 12 1 7]]
        (fn [[s]]
          (let [lo (max 1 (- s 6)) hi (min 6 (dec s)) n (inc (- hi lo))]
            {:metrics [["命中格数" n] ["概率" (/ n 36.0)]]
             :steps [["固定第一枚" (str "第二枚必须为 " s " − x, 且在 1 至 6 之间.")]
                     ["限制 x" (str "x 从 " lo " 到 " hi ", 得 " (ratio-text n 36) ".")]]
             :grid (matrix 6 6 #(if (= (+ %1 %2) s) 2 0)) :cells (matrix 6 6 #(str (+ %1 %2)))
             :legend ["其余" "保留" "命中"]})))
   "1.7-side"
   (lab "为什么概率用 0 到 1" "两个事件互斥, 滑块给出占 100 格的数量. 比较先相加再取倒数与先取倒数再相加."
        [["事件 A" 1 50 1 20 "格"] ["事件 B" 1 50 1 30 "格"]]
        (fn [[a b]]
          (let [x (/ 100.0 a) y (/ 100.0 b) z (/ 100.0 (+ a b))]
            {:metrics [["并集概率" (/ (+ a b) 100.0)] ["倒数之和" (+ x y)] ["并集的倒数" z]]
             :steps [["公用分母" (str "(" a " + " b ")/100 = " (fmt (/ (+ a b) 100.0)) ".")]
                     ["换尺度" (str "1/P(A∪B) = " (fmt z) ", 但 1/P(A) + 1/P(B) = " (fmt (+ x y)) ".")]]
             :bars [["1/P(A)" x] ["1/P(B)" y] ["倒数之和" (+ x y)] ["并集倒数" z]]})))
   "1.8"
   (lab "变换条件就要换分母" "把 1 到 30 中的数等概率抽一个. 已知它是 b 的倍数, 再求它是 a 的倍数的概率."
        [["因数 a" 2 10 1 4] ["条件 b" 1 10 1 2]]
        (fn [[a b]]
          (let [index (fn [i j] (+ (* 6 (dec i)) j))
                code (fn [k] (cond (pos? (mod k b)) 0 (zero? (mod k a)) 2 :else 1))
                n (quot 30 b) k (count (filter #(= 2 (code %)) (range 1 31)))]
            {:metrics [["原样本量" 30] ["新分母" n] ["共同命中" k] ["条件概率" (/ (double k) n)]]
             :steps [["按 b 过滤" (str "保留 " b " 的 " n " 个倍数, 排除其余 " (- 30 n) " 个数.")]
                     ["在保留项中再数" (str "同时为 " a " 的倍数者占 " (ratio-text k n) ".")]]
             :grid (matrix 5 6 #(code (index %1 %2))) :cells (matrix 5 6 #(str (index %1 %2)))
             :legend ["条件外" "仅满足条件" "命中"]})))
   "1.8-1"
   (lab "已知有正面, 再要至少两次" "先排除全反面. 观察恰好一个正面这一项在分母和分子中的不同地位."
        [["投掷次数" 2 18 1 10]]
        (fn [[n]]
          (let [den (dec (bit-shift-left 1 n)) hit (- den n)]
            {:metrics [["有至少一个正面" den] ["至少两个正面" hit] ["条件概率" (/ (double hit) den)]]
             :steps [["筛选" (str "2^" n " − 1 = " den " 个序列仍然可能.")]
                     ["直接计数" (str "只在分子再扣掉 " n " 个单正面序列, 得 " (ratio-text hit den) ".")]
                     ["补事件" (str "1 − " n "/" den " 也给出相同的答案.")]]
             :bars (mapv (fn [k] [(str k) (if (>= k 2) (choose n k) 0) (if (= 1 k) n 0) (if (zero? k) 1 0)]) (range (inc n)))
             :legend ["成功" "条件内失败" "条件外"] :axes ["正面数" "序列数"]})))
   "1.8-2"
   (lab "至少一枚偶数时的点数和" "依正文检验点数和为 8 的问题. 保留至少一枚偶数的格子, 然后改变目标和."
        [["目标点数和" 2 12 1 8] ["至少几枚偶数" 0 2 1 1]]
        (fn [[s k]]
          (let [g (matrix 6 6 (fn [i j] (cond (< (count (filter even? [i j])) k) 0 (= (+ i j) s) 2 :else 1)))
                h (frequencies (mapcat identity g)) den (- 36 (h 0 0)) hit (h 2 0)]
            {:metrics [["保留" den "格"] ["符合点数和" hit "格"] ["条件概率" (/ (double hit) den)]]
             :steps [["筛掉条件外" (str "从 36 格去掉 " (h 0 0) " 格, 还剩 " den " 格.")]
                     ["查对角线" (str "和为 " s " 的有效格子所占比例为 " (ratio-text hit den) ".")]]
             :grid g :cells (matrix 6 6 #(str (+ %1 %2))) :legend ["条件外" "仅满足条件" "符合目标"]})))
   "1.8-3"
   (lab "四次抛掷, 先筛选再定位" "同一排有 4 个有序结果. 改动已知下限与要求的正面次数, 观察哪些结果仍有效."
        [["已知至少几次正面" 0 4 1 2] ["要求恰好几次" 0 4 1 3]]
        (fn [[a b]]
          (let [idx (fn [i j] (+ (* 4 (dec i)) (dec j)))
                den (long (sum (map #(choose 4 %) (range a 5))))
                hit (if (>= b a) (long (choose 4 b)) 0)]
            {:metrics [["条件样本数" den] ["合格序列" hit] ["条件概率" (/ (double hit) den)]]
             :steps [["排除" (str "从 16 个结果去掉正面次数少于 " a " 的 " (- 16 den) " 个结果.")]
                     ["取交集" (str (if (< b a) "目标与条件矛盾. " (str "C(4," b ") = " hit ". ")) (ratio-text hit den) ".")]]
             :grid (matrix 4 4 #(let [x (Long/bitCount (long (idx %1 %2)))] (cond (< x a) 0 (= x b) 2 :else 1)))
             :cells (matrix 4 4 #(heads 4 (idx %1 %2))) :legend ["条件外" "条件内" "命中"]})))
   "1.9"
   (lab "分布均匀就能叫随机吗" "顺次取 1 到 6n 对 6 的余数. 与同样长度的模拟投掷相比, 两种序列在相邻位置上有何区别?"
        [["循环轮数 n" 1 8 1 4] ["模拟种子" 1 90 1 26]]
        (fn [[n seed]]
          (let [m (* 6 n) xs (range 1 (inc m)) u (rng seed) ys (mapv (fn [_] (long (* 6 (u)))) xs)
                right (count (filter (fn [[a b]] (= (mod (inc a) 6) b)) (partition 2 1 ys)))]
            {:metrics [["各余数频数" n] ["循环预测命中" (dec m)] ["模拟预测命中" right] ["可预测步数" (dec m)]]
             :steps [["看边际" (str "循环法的每个余数都出现 " n " 次, 比例恰为 1/6.")]
                     ["看相邻" (str "用前项加一再取余来预测, 循环法全中, 模拟投掷只中 " (ratio-text right (dec m)) ".")]]
             :lines [["循环取余" (points xs #(mod % 6))] ["模拟投掷" (mapv vector xs ys)]] :axes ["位置" "余数"]})))
   "1.9-1"
   (lab "金币被看见的机会" "三行依次代表双金, 金银, 双银抽屉, 两列为两种取出顺序. 比较首枚为金与至少有金两种条件."
        [["信息 1 首枚金, 2 至少一金" 1 2 1 1] ["每种顺序复制数" 1 1000 1 1000]]
        (fn [[mode copies]]
          (let [k (if (= mode 1) 3 4) den (* k copies)]
            {:metrics [["初始卡片" (* 6 copies)] ["保留卡片" den] ["双金比例" (/ 2.0 k)]]
             :steps [["按顺序筛" (str (if (= mode 1) "排除银金和两个双银顺序" "只排除双银的两个顺序") ", 留下 " k " 种.")]
                     ["抽屉权重" (str "两种双金顺序合计 " (* 2 copies) " 张, 比例为 " (ratio-text (* 2 copies) den) ".")]]
             :grid [[2 2] [1 (if (= mode 1) 0 1)] [0 0]] :cells [["金₁ 金₂" "金₂ 金₁"] ["金 银" "银 金"] ["银₁ 银₂" "银₂ 银₁"]]
             :legend ["排除" "保留" "双金"]})))
   "1.9-2"
   (lab "看见男孩与听说至少一男" "两次出生互相独立. 第一种观察先随机看到一个孩子, 第二种观察只报告家庭中是否有男孩."
        [["男孩概率" 10 90 5 50 "%"] ["条件 1 首位, 2 至少一位" 1 2 1 1]]
        (fn [[r mode]]
          (let [p (/ r 100.0) q (- 1.0 p) den (if (= mode 1) p (- 1 (sq q))) k (sq p)]
            {:metrics [["双男原概率" k] ["条件概率质量" den] ["双男占比" (/ k den)]]
             :steps [["列联合概率" (str "双男 " (pct k) ", 两种混合各 " (pct (* p q)) ", 双女 " (pct (sq q)) ".")]
                     ["重新归一化" (str "按观察顺序删去" (if (= mode 1) "首位为女的两格" "双女一格") ", 所求为 " (fmt k) "/" (fmt den) ".")]]
             :grid [[2 1] [(if (= mode 1) 0 1) 0]] :cells [["男 男" "男 女"] ["女 男" "女 女"]] :legend ["排除" "保留" "双男"]})))
   "1.9-3"
   (lab "四张牌, 多知道一种颜色" "第一张决定行, 第二张决定列. 不放回抽两张, 加入颜色条件后再数双方点数都为 1 的结果."
        [["条件 1 有点数 1, 2 有 R1" 1 2 1 1]]
        (fn [[mode]]
          (let [labels ["R1" "B1" "R2" "B2"] den (if (= mode 1) 10 6)]
            {:metrics [["可行有序对" 12] ["条件内" den] ["另一张为 1" (/ 2.0 den)]]
             :steps [["禁止重复" "把 4 × 4 对角线去掉, 每个剩余格的初始概率为 1/12."]
                     ["约束信息" (str "限定" (if (= mode 1) "点数" "点数和颜色") "后, 仅 R1 与 B1 的两种次序成功, 得 " (ratio-text 2 den) ".")]]
             :grid (matrix 4 4 (fn [i j] (cond (= i j) 3 (<= (max i j) 2) 2 (<= (min i j) (- 3 mode)) 1 :else 0)))
             :cells (matrix 4 4 #(if (= %1 %2) "×" (str (labels (dec %1)) " " (labels (dec %2)))))
             :legend ["条件外" "仅满足条件" "命中" "不可重复"]})))
   "1.9-4"
   (lab "连续正面与双正面硬币" "袋中只有一枚双正面硬币. 先随机取一枚再反复抛掷, 横轴给出已观察到的连续正面次数."
        [["袋中硬币数" 2 1000 1 101] ["连续正面" 0 18 1 7]]
        (fn [[n k]]
          (let [f #(/ 1.0 (inc (* (dec n) (pow 0.5 %)))) p (f k)]
            {:metrics [["双正面后验" p] ["后验比值" (/ (pow 2 k) (dec n))] ["等可能临界次数" (log2 (dec n))]]
             :steps [["观察证据" (str "在普通币下, 全正面概率 " (fmt (pow 0.5 k)) ". 双正面币给出 1.")]
                     ["比较两类" (str "先验比 1/" (dec n) " 乘 2^" k ", 再将比值 r 换算为 r/(1+r) = " (pct p) ".")]]
             :lines [["后验概率" (points (range 19) f)] ["一半" [[0 0.5] [18 0.5]]] ["当前" [[k p]]]] :axes ["连续正面" "后验概率"]})))
   "1.9-5"
   (lab "抽走几张牌却不查看" "牌组中有一张指定牌. 抽走的牌保持隐藏, 比较它仍在牌堆的机会与下一张命中的机会."
        [["牌组大小 n" 26 52 1 52] ["抽走张数 k" 0 25 1 1]]
        (fn [[n k]]
          (let [left (- n k) xs (range 0 n)]
            {:metrics [["仍在牌堆" (/ (double left) n)] ["若仍在, 下次命中" (/ 1.0 left)] ["无条件命中" (/ 1.0 n)]]
             :steps [["分两路" (str "指定牌被抽走的概率是 " k "/" n ", 这一路再抽必然落空.")]
                     ["全概率" (str left "/" n " × 1/" left " + " k "/" n " × 0 = 1/" n ".")]]
             :lines [["仍在" (points xs #(/ (double (- n %)) n))]
                     ["若仍在则命中" (points xs #(/ 1.0 (- n %)))]
                     ["无条件命中" [[0 (/ 1.0 n)] [(dec n) (/ 1.0 n)]]] ["当前" [[k (/ (double left) n)]]]]
             :axes ["抽走张数" "概率"]})))
   "1.9-6"
   (lab "生日第一次越过一半" "从 22 人切换到 23 人. 保持日期等可能, 各人生日独立, 再改变一年中的可选日期数."
        [["人数" 1 80 1 23] ["日期数" 80 366 1 365]]
        (fn [[k n]]
          (let [qs (unique-seq n 80) f #(- 1.0 (qs %)) threshold (first (filter #(> (f %) 0.5) (range 1 81)))]
            {:metrics [["无重复" (qs k)] ["有重合" (f k)] ["首次超过一半" threshold "人"]]
             :steps [["补事件" (str "第 " k " 人需避开 " (dec k) " 个日期. 乘上 " (- n k -1) "/" n " 后 Q = " (fmt (qs k)) ".")]
                     ["越界" (str "人数 " (dec threshold) " 时为 " (pct (f (dec threshold))) ", 增至 " threshold " 时为 " (pct (f threshold)) ".")]]
             :lines [["重合概率" (points (range 1 81) f)] ["一半" [[1 0.5] [80 0.5]]] ["当前" [[k (f k)]]]] :axes ["人数" "概率"]})))
   "1.9-7"
   (lab "不重复概率的指数上界" "比较精确连乘和逐项以指数替代的结果. 读出最陡处和概率为一半时的位置, 两者一般不同."
        [["类别数 n" 80 1000 1 365] ["有放回抽取次数 k" 1 80 1 23]]
        (fn [[n k]]
          (let [q (unique-seq n 80) b #(exp (/ (* -0.5 % (dec %)) n))
                root #(* 0.5 (inc (sqrt (inc (* 4 n %)))))]
            {:metrics [["精确 Q" (q k)] ["指数上界" (b k)] ["最陡位置约" (root 1)] ["上界半高位置" (root (* 2 (ln 2)))]]
             :steps [["连乘" (str "将 i 从 0 取到 " (dec k) ", 逐个相乘 (1 − i/" n "), 得 " (fmt (q k)) ".")]
                     ["界" (str "每项不超过 exp(−i/n), 相乘为 exp(−" (quot (* k (dec k)) 2) "/" n ").")]
                     ["二阶差分" (str "k²−k=n 的正根为 " (fmt (root 1)) ". 上界半高点对应 k²−k=2n ln 2.")]]
             :lines [["不重复" (points (range 1 81) q)] ["上界" (points (range 1 81) b)] ["当前" [[k (q k)]]]] :axes ["抽取次数" "概率"]})))
   "1.9-8"
   (lab "主持人是否知道奖品位置" "先选错时, p 是主持人开空门的概率. 先选对时必开空门. 已看到空门后, 比较坚持与换门."
        [["可选时开空门概率" 0 100 5 100 "%"]]
        (fn [[r]]
          (let [p (/ r 100.0) stay #(/ 1.0 (inc (* 2 %))) xs (linspace 0 1 40)]
            {:metrics [["开空门" (/ (inc (* 2 p)) 3.0)] ["坚持获胜" (stay p)] ["换门获胜" (- 1 (stay p))]]
             :steps [["保留分支" (str "原来选对且开空门的权重为 1/3, 选错且开空门为 2p/3 = " (fmt (/ (* 2 p) 3.0)) ".")]
                     ["条件化" (str "坚持的胜率为 1/(1+2p) = " (pct (stay p)) ". 忽略换门费用, p 大于 1/2 时才值得换.")]]
             :lines [["坚持" (points xs stay)] ["换门" (points xs #(- 1 (stay %)))] ["当前坚持" [[p (stay p)]]]]
             :axes ["可选时开空门概率" "条件胜率"]})))
   "1.10"
   (lab "截断一个无限样本空间" "一直抛到首次正面. 只枚举前 n 次时, 单独保留还没有结束的事件才能维持总概率为 1."
        [["截止次数" 1 16 1 6] ["正面概率" 10 90 5 50 "%"]]
        (fn [[n r]]
          (let [p (/ r 100.0) q (- 1.0 p) tail (pow q n)]
            {:metrics [["已结束" (- 1 tail)] ["尾部质量" tail] ["总概率" 1]]
             :steps [["枚举" (str "第 j 次首次成功的概率为 " (fmt q) "^(j−1) × " (fmt p) ".")]
                     ["补足" (str "前 " n " 次均为反面的质量 " (fmt tail) " 代表所有更长的等待.")]]
             :bars (conj (mapv (fn [i] [(str i) (* p (pow q (dec i))) 0]) (range 1 (inc n))) ["更晚" 0 tail])
             :legend ["首次正面" "未结束"]})))
   "1.A"
   (lab "用积分夹住有限和" "函数编号 1 为 1/x, 2 为 1/x², 3 为 ln x. 改变预先精确求和的项数, 比较近似与实际和的差."
        [["函数编号" 1 3 1 1] ["末项 N" 10 100 1 10] ["已精确求和项数" 0 9 1 0]]
        (fn [[mode n k]]
          (let [[low s hi mid] (bounds mode n k) f (["" "1/x" "1/x²" "ln x"] mode)
                delta (fn [j] (points (range 10) (fn [i] (- (nth (bounds mode n i) j) s))))]
            {:metrics [["下界" low] ["精确和" s] ["上界" hi] ["中点近似" mid]]
             :steps [["积分" (str "f(x) = " f ". 对 [" (inc k) ", " n "] 积分, 加回首尾半权和前 " k " 项.")]
                     ["曲率" (str (if (= mode 3) "凹函数使界反向" "凸函数给出下界") ". 两界相距 |f′(N)−f′(k+1)|/8 = " (fmt (- hi low)) ".")]
                     ["中点" (str "改用半格外扩的积分, 与真值相差 " (fmt (- mid s)) ".")]]
             :lines [["下界差" (delta 0)] ["上界差" (delta 2)] ["中点差" (delta 3)] ["所选中点差" [[k (- mid s)]]]]
             :axes ["先精确求和的项数" "相对真值的有符号差"]})))
   "1.B"
   (lab "指数函数与零点切线" "将 x 移到原点两边, 观察曲线和切线的距离. 只有 x=0 时两者相等."
        [["横坐标的百分之一单位数" -100 150 5 50]]
        (fn [[r]]
          (let [x (/ r 100.0) f #(exp (- %)) t #(- 1.0 %) xs (linspace -1 1.5 80)]
            {:metrics [["x" x] ["指数值" (f x)] ["切线值" (t x)] ["两者之差" (- (f x) (t x))]]
             :steps [["定切线" (str "f(0)=1, f′(0)=−1, 故 t(" (fmt x) ") = " (fmt (t x)) ".")]
                     ["看凸性" (str "f″(x)=exp(−x)>0, 曲线在切线上方或与之相切. 此处差 " (fmt (- (f x) (t x))) ".")]]
             :lines [["exp(−x)" (points xs f)] ["1−x" (points xs t)] ["当前差距" [[x (t x)] [x (f x)]]]]
             :axes ["x" "y"]})))})
