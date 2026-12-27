(ns hamming.prob.m03
  (:require [hamming.prob.math :refer :all]))

(defn- lab [title hint params run] {:title title :hint hint :params params :run run})
(defn- dist [f n] (mapv (fn [i] [(str i) (f i)]) (range (inc n))))
(defn- lift [n] (/ (fac n) (pow n n)))
(defn- stirling [n] (* (sqrt (* 2 Math/PI n)) (exp (- n))))
(defn- win [a b p]
  ;; A needs a points and B needs b. Unplayed rounds are integrated out.
  (cond (zero? a) 1.0 (zero? b) 0.0
        :else (let [n (dec (+ a b))] (sum (map #(binom n p %) (range a (inc n)))))))
(defn- matching [n]
  (sum (for [k (range (inc n))] (/ (if (odd? k) -1.0 1.0) (fac k)))))
(defn- ruin [n t p] (if (= p 0.5) (/ (double n) t)
                         (let [r (/ (- 1 p) p)] (/ (dec (pow r n)) (dec (pow r t))))))
(defn- distinct-probs [n amp]
  ;; D[j] = j! times the jth elementary symmetric polynomial over processed days.
  (let [d (double-array (inc n))]
    (aset-double d 0 1.0)
    (dotimes [i n]
      (let [p (+ (/ 1.0 n) (* amp (Math/sin (/ (* 2 Math/PI i) n))))]
        (loop [j (inc i)]
          (when (pos? j)
            (aset-double d j (+ (aget d j) (* j p (aget d (dec j)))))
            (recur (dec j))))))
    (vec d)))
(defn- expected-time [d] (sum d))
(defn- waiting-stats [d]
  (let [mu (expected-time d) ms (sum (map-indexed (fn [j p] (* (inc (* 2 j)) p)) d))]
    [mu (or (first (keep-indexed (fn [i p] (when (<= p 0.5) i)) d)) (count d))
     (sqrt (max 0 (- ms (sq mu))))]))
(defn- capture [a b c] (/ (* 1.0 a b) c))

(def models
  {"3.1"
   (lab "精确计数和 Stirling 近似" "乘客和楼层同步增多. 对照表 3.1-2, 注意相对误差和概率本身的变化速度."
        [["人数及楼层数" 1 15 1 3]]
        (fn [[n]]
          (let [v (lift n) w (stirling n)]
            {:metrics [["精确概率" v] ["近似值" w] ["相对误差" (pct (/ (- v w) v))]]
             :steps [["列分数" (str (fmt (fac n)) " 种排列除以 " n "^" n ".")]
                     ["约去幂" (str "n! ≈ √(2πn) (n/e)ⁿ, 因而 P ≈ √(2πn) e⁻ⁿ = " (fmt w) ".")]
                     ["核对" (str "真值比近似值大 " (fmt (- v w)) ".")]]
             :lines [["n! / nⁿ" (points (range 1 16) lift)] ["Stirling" (points (range 1 16) stirling)]
                     ["所选人数" [[n v]]]] :axes ["人数" "每层一人概率"]})))
   "3.1-1"
   (lab "五条路径算出同一个概率" "每人独立等概率选楼层. 柱高是前面各层成功后, 这一层恰好一人下车的条件概率."
        [["乘客及楼层数 n" 2 8 1 3]]
        (fn [[n]]
          (let [n (long n) f #(if (= % 1) 1.0 (pow (/ (dec %) (double %)) (dec %)))
                a (mapv f (range n 0 -1))
                ie (sum (for [k (range (inc n))] (* (if (odd? k) -1 1) (choose n k) (pow (- 1 (/ (double k) n)) n))))]
            {:metrics [["有序选择" (pow n n)] ["成功排列" (fac n)] ["成功概率" (lift n)]]
             :steps [["① 总样本" (str n " 个人各有 " n " 个选择, 共 " (long (pow n n)) " 项.")]
                     ["② 枚举" (str "每选一层就少一个位置, 故恰有 " n "! = " (long (fac n)) " 项不重合.")]
                     ["③ 历史" (str "沿楼层相乘 " (apply str (interpose " × " (map fmt a))) " ≈ " (fmt (reduce * a)) ".")]
                     ["④ 递归" (str "第一层恰下一人的概率为 " (fmt (first a)) ", 乘上 P(" (dec n) ") = " (fmt (lift (dec n))) ".")]
                     ["⑤ 指示量" (str "展开所有层都非空的指示量. 对指定 k 层空置的概率 (1−k/n)ⁿ 按 (−1)ᵏ C(n,k) 加权, 得 " (fmt ie) ".")]]
             :bars (mapv (fn [j v] [(str j " 层") v]) (range 1 (inc n)) a)})))
   "3.2"
   (lab "期望收支的平衡点" "投入 1 单位, 获胜时取回的数额已含投入. 调到两柱等高, 检查期望是否为零."
        [["成功率" 5 95 5 50 "%"] ["成功返还" 1 10 0.5 2]]
        (fn [[x r]]
          (let [p (/ x 100.0) w (* p (dec r)) l (- 1.0 p)]
            {:metrics [["单次期望" (- w l)] ["零期望返还" (/ 1.0 p)]]
             :steps [["净额" (str "胜时净增 " (dec r) ", 负时减少 1.")]
                     ["加权" (str (fmt w) " − " (fmt l) " = " (fmt (- w l)) ".")]]
             :bars [["期望收入" w] ["期望损失" l]]})))
   "3.2-1"
   (lab "累计偏差与单局平均" "两人各掷公平硬币. 一致时 A 得 1, 不一致时失 1. 增加局数, 观察分布展宽."
        [["局数" 1 20 1 10]]
        (fn [[n]]
          {:metrics [["累计期望" 0] ["累计标准差" (sqrt n)] ["平均标准差" (/ 1.0 (sqrt n))]]
           :steps [["四种结果" "HH 和 TT 各占 1/4, 故单局胜率 1/2, 方差为 1."]
                   ["累加方差" (str "独立局的方差相加得 " n ", 标准差为 " (fmt (sqrt n)) ".")]
                   ["除以局数" (str "平均值的标准差是 " (fmt (/ 1.0 (sqrt n))) ".")]]
           :bars (mapv (fn [j] [(str (- (* 2 j) n)) (binom n 0.5 j)]) (range (inc n))) :axes ["累计净额" "概率"]}))
   "3.2-2"
   (lab "两枚偏币的四格表" "横向是第二枚的正反面, 纵向是第一枚的正反面. 试着让其中一枚回到无偏."
        [["第一枚正面率" 5 95 1 55 "%"] ["第二枚正面率" 5 95 1 60 "%"]]
        (fn [[x y]]
          (let [p (/ x 100.0) q (/ y 100.0) v (* 2 (- p 0.5) (- q 0.5))]
            {:metrics [["一致" (+ 0.5 v)] ["不一致" (- 0.5 v)] ["相对 1/2 的偏差" v]]
             :steps [["对角线" (str "HH 占 " (pct (* p q)) ", TT 占 " (pct (* (- 1 p) (- 1 q))) ".")]
                     ["消去一阶项" (str "两项相加得 1/2 + 2ε₁ε₂, 修正量为 " (fmt v) ".")]]
             :grid [[1 2] [2 1]] :cells (mapv (fn [a] (mapv #(pct (* a %)) [q (- 1 q)])) [p (- 1 p)])
             :legend [" " "同面" "异面"]})))
   "3.2-3"
   (lab "固定总票数时的净期望" "总张数已包含手中票数. 将奖值调到等于总张数, 检查期望是否仍随持票数变化."
        [["总张数 n" 20 200 5 100] ["奖值 A" 10 200 5 100] ["手中张数 k" 1 20 1 5]]
        (fn [[n a k]]
          (let [p (/ (double k) n) g #(* % (- (/ (double a) n) 1))]
            {:metrics [["命中率" (pct p)] ["平均返还" (* p a)] ["净期望" (g k)]]
             :steps [["位置计数" (str k "/" n " = " (pct p) ".")]
                     ["扣成本" (str "A × k/n − k = " (fmt (g k)) ", 每张的期望固定为 " (fmt (g 1)) ".")]]
             :lines [["返还" [[0 0] [n a]]] ["成本" [[0 0] [n n]]] ["当前返还" [[k (* a p)]]]]
             :axes ["手中张数" "金额"]})))
   "3.2-4"
   (lab "分母也随变量增长" "模型假设其他人已停止购票. 将新增张数作为离散自变量, 对照连续近似与相邻整数."
        [["已有张数 n" 5 100 1 25] ["奖值 A" 10 100 1 100]]
        (fn [[n a]]
          (let [f #(- (/ (* 1.0 a %) (+ n %)) %) root (max 0 (- (sqrt (* n a)) n))
                j (long root) k (if (> (f (inc j)) (f j)) (inc j) j)]
            {:metrics [["连续峰位" root] ["整数峰位" k] ["峰值" (f k)]]
             :steps [["重建分母" (str "每加一张, 命中率变为 k/(" n "+k).")]
                     ["求导" (str "G′(k)=nA/(n+k)²−1. 在非负半轴的最大点为 " (fmt root) ".")]
                     ["回到整数" (str "G(" j ")=" (fmt (f j)) ", G(" (inc j) ")=" (fmt (f (inc j))) ".")]]
             :lines [["净期望" (points (range (max 12 (+ 6 (long (* 1.5 root))))) f)] ["整数峰值" [[k (f k)]]]]
             :axes ["新增张数" "净期望"]})))
   "3.3"
   (lab "三骰枚举的压缩率" "把排列转成非降序三元组. 同一代表可能对应 1, 3 或 6 个有序结果."
        [["骰子面数" 2 12 1 6]]
        (fn [[m]]
          (let [a m b (* m (dec m)) c (choose m 3)]
            {:metrics [["有序结果" (pow m 3)] ["代表总数" (+ a b c)] ["保留比例" (pct (/ (+ a b c) (pow m 3)))]]
             :steps [["分类" (str "全同 " a " 个, 恰两同 " b " 个, 全异 " (fmt c) " 个.")]
                     ["还原" (str "依次乘 1, 3, 6 后共 " (fmt (+ a (* 3 b) (* 6 c))) " 个有序结果.")]]
             :bars [["全同" a a] ["恰两同" b (* 3 b)] ["全异" c (* 6 c)]] :legend ["代表" "有序结果"]})))
   "3.3-1"
   (lab "期望命中一次, 能保证回本吗?" "令骰子数和面数相等, 每枚命中一个指定面. 改为 2 就是书中双币简化版."
        [["枚数及面数" 2 12 1 6] ["后续每次支付" 0 1 0.1 0.5]]
        (fn [[m r]]
          (let [p (/ 1.0 m) q0 (pow (- 1 p) m) g #(* (binom m p %) (if (zero? %) 0 (+ 1 (* r (dec %)))))]
            {:metrics [["零命中" q0] ["支付期望" (- 1 (* (- 1 r) q0))] ["命中期望" 1]]
             :steps [["计次" (str "K 服从二项分布, E[K]=" m " × 1/" m " = 1.")]
                     ["拆支付" (str "K>0 时支付 " (fmt (- 1 r)) " + " r "K, 零命中时支付 0.")]
                     ["求和" (str "期望支付 = (1−r)P(K>0)+rE[K] = " (fmt (sum (map g (range 1 (inc m))))) ".")]]
             :bars (mapv (fn [i] [(str i) (binom m p i) (g i)]) (range (inc m)))
             :legend ["概率" "加权支付"] :axes ["命中次数" "数值"]})))
   "3.3-2"
   (lab "从非降序三元组还原有序结果" "只保留 a≤b≤c 且总和未超过门槛的代表. 观察代表个数和加权后的差异."
        [["点数和上界" 3 18 1 7]]
        (fn [[s]]
          (let [freq (frequencies (for [a (range 1 7) b (range a 7) c (range b 7) :while (<= (+ a b c) s)]
                                    (nth [0 1 3 6] (count (set [a b c])))))
                n (sum (vals freq)) hits (sum (map (fn [[k v]] (* k v)) freq))]
            {:metrics [["代表数" n] ["有序结果" hits] ["概率" (/ hits 216.0)]]
             :steps [["回溯" (str "一旦 c > " s "−a−b 就换前一位, 共留下 " (fmt n) " 个代表.")]
                     ["展开" (str (freq 1 0) " + 3×" (freq 3 0) " + 6×" (freq 6 0) " = " (fmt hits) ", 再除以 216.")]]
             :bars (mapv (fn [i] [(str "倍数 " i) (freq i 0) (* i (freq i 0))]) [1 3 6]) :legend ["代表" "展开"]})))
   "3.4"
   (lab "比赛会在哪一局结束?" "从零比零开始, 两人先达目标分者获胜. 各局独立, 只对最后得分者之前的历史排列计数."
        [["目标分" 1 8 1 3] ["A 单局胜率" 10 90 5 50 "%"]]
        (fn [[n x]]
          (let [p (/ x 100.0) at (fn [r j] (* (choose (dec j) (dec n)) (pow r n) (pow (- 1 r) (- j n))))
                js (range n (* 2 n))]
            {:metrics [["A 获胜" (win n n p)] ["平均局数" (sum (map #(* % (+ (at p %) (at (- 1 p) %))) js))]]
             :steps [["结束条件" (str "结束于第 j 局时, 最后胜者在前 j−1 局恰得 " (dec n) " 分.")]
                     ["加权" (str "A 最快连胜的概率 pⁿ = " (fmt (pow p n)) ", 各个结束时刻互斥.")]]
             :bars (mapv (fn [j] [(str j) (at p j) (at (- 1 p) j)]) js) :legend ["A 先到" "B 先到"] :axes ["结束局次" "概率"]})))
   "3.4-1"
   (lab "从终局倒推分配比例" "先得 3 分. 横向为 B 当前得分, 纵向为 A 当前得分. 绿色格标出所选位置, 每一步取两个相邻后继的平均."
        [["A 当前分" 0 2 1 1] ["B 当前分" 0 2 1 0]]
        (fn [[a b]]
          (let [v (fn [i j] (win (- 3 i) (- 3 j) 0.5)) m (fn [f] (mapv (fn [i] (mapv #(f i %) (range 4))) (range 4)))]
            {:metrics [["A 份额" (v a b)] ["B 份额" (- 1 (v a b))]]
             :steps [["边界" "A 先达 3 分时值为 1, B 先达时为 0. 两人同时达标不可能."]
                     ["倒推" (str "A 下一局胜后值 " (fmt (v (inc a) b)) ", 败后值 " (fmt (v a (inc b))) ", 等权平均为 " (fmt (v a b)) ".")]]
             :grid (m (fn [i j] (cond (= i j 3) 0 (and (== i a) (== j b)) 1 (= i 3) 3 (= j 3) 2 :else 4)))
             :legend ["不可达" "当前" "B 胜" "A 胜" "未结束"]
             :cells (m (fn [i j] (if (= i j 3) "—" (fmt (v i j)))))})))
   "3.4-2"
   (lab "三分制对偏差的放大" "A 先得 3 分的路径可按 B 得 0, 1, 2 分分组. 看比赛胜率相对单局胜率偏向哪里."
        [["A 单局胜率" 0 100 1 60 "%"]]
        (fn [[x]]
          (let [p (/ x 100.0) q (- 1 p) f #(* (pow % 3) (+ 1 (* 3 (- 1 %)) (* 6 (sq (- 1 %)))))]
            {:metrics [["单局" p] ["全场" (f p)] ["差" (- (f p) p)]]
             :steps [["末局固定" "A 必须拿下最后一局. 此前的 2, 3, 4 局中各有 1, 3, 6 条路径能积 2 分."]
                     ["按概率相乘" (str "p³(1+3q+6q²) = " (fmt (pow p 3)) " × " (fmt (+ 1 (* 3 q) (* 6 (sq q)))) ".")]]
             :lines [["全场" (points (linspace 0 1 80) f)] ["单局" [[0 0] [1 1]]] ["当前" [[p (f p)]]]]
             :axes ["p" "A 获胜概率"]})))
   "3.4-3"
   (lab "从当前比分估计技巧" "先得 5 分. 用已经结束的各局估计固定胜率, 再与假定单局均势的结果比较. 样本很少时尤其不稳定."
        [["A 当前分" 1 4 1 2] ["B 当前分" 0 4 1 1]]
        (fn [[a b]]
          (let [p (/ (double a) (+ a b)) f #(win (- 5 a) (- 5 b) %)]
            {:metrics [["经验胜率" p] ["据此估算" (f p)] ["假定均势" (f 0.5)]]
             :steps [["估计" (str "p̂ = " a "/" (+ a b) " = " (fmt p) ".")]
                     ["代入" (str "A 还差 " (- 5 a) " 分, B 还差 " (- 5 b) " 分, 由此得到曲线上的一点.")]
                     ["敏感性" (str "若 p 恰为 1/2, A 的份额将变化 " (fmt (- (f 0.5) (f p))) ".")]]
             :lines [["剩余比赛" (points (linspace 0 1 60) f)] ["估计点" [[p (f p)]]] ["均势" [[0.5 (f 0.5)]]]]
             :axes ["单局概率假设" "全场概率"]})))
   "3.5"
   (lab "逐步检查初值与递推" "把正面累计次数的分布从 0 步向前推进, 对照二项式公式. 每一阶都应保持总概率为 1."
        [["步数 n" 1 16 1 5] ["正面率" 5 95 5 60 "%"]]
        (fn [[n x]]
          (let [p (/ x 100.0) step (fn [v] (mapv #(+ (* (- 1 p) %1) (* p %2)) (conj v 0.0) (cons 0.0 v)))
                v (nth (iterate step [1.0]) (long n))]
            {:metrics [["概率和" (sum v)] ["全正面" (peek v)] ["最大绝对差" (apply max (map-indexed (fn [j z] (abs (- z (binom n p j)))) v))]]
             :steps [["初值" "零步时只有 0 次正面, 权重为 1."]
                     ["递推" (str "每格向原位送出 " (pct (- 1 p)) ", 向右邻格送出 " (pct p) ".")]
                     ["检验" (str "最左格只接受原位路径, 应为 (1−p)ⁿ = " (fmt (pow (- 1 p) n)) ".")]]
             :bars (mapv (fn [j z] [(str j) z (binom n p j)]) (range) v) :legend ["逐步递推" "二项公式"]})))
   "3.5-1"
   (lab "排列的第一位" "先确定首位再排列其余对象. 每根柱代表一种首位选择, 合计给出完整排列数."
        [["对象数" 2 10 1 4]]
        (fn [[n]]
          (let [m (fac (dec n))]
            {:metrics [["子问题" m] ["分支数" n] ["总排列数" (* n m)]]
             :steps [["缩小" (str "固定首位后只剩 " (dec n) " 个对象, 可排 " (fmt m) " 种.")]
                     ["合并" (str n " 个分支互斥, P(n) = " n " × " (fmt m) " = " (fmt (* n m)) ".")]]
             :bars (mapv (fn [j] [(str j) m]) (range 1 (inc n))) :axes ["首位编号" "子排列数"]})))
   "3.5-2"
   (lab "从开头数连续正面" "只考察从第 1 投开始的连续串. 将恰好 n 个正面与至少 n 个正面分开."
        [["目标长度 n" 1 16 1 3] ["正面率" 10 95 5 50 "%"]]
        (fn [[n x]]
          (let [p (/ x 100.0) q (- 1 p) t #(pow p %)]
            {:metrics [["至少 n 个" (t n)] ["恰好 n 个" (* q (t n))] ["再延长" (t (inc n))]]
             :steps [["延长" (str "P(" n ") = p × " (fmt (t (dec n))) " = " (fmt (t n)) ".")]
                     ["终止" (str "下一投为反面, 概率降为 pⁿq = " (fmt (* q (t n))) ".")]]
             :lines [["至少 k 个" (points (range (inc n)) t)] ["恰好 k 个" (points (range (inc n)) #(* q (t %)))]]
             :axes ["连续长度" "概率"]})))
   "3.5-3"
   (lab "偶数次反面的偏差递推" "最后一枚单独设置. 若其中一枚公平, 正面数与 N 同奇偶的概率恰好为 1/2."
        [["硬币数 N" 2 14 1 4] ["前 N−1 枚正面率" 0 100 5 70 "%"] ["末枚正面率" 0 100 5 60 "%"]]
        (fn [[n x y]]
          (let [r (- (/ x 50.0) 1) s (- (/ y 50.0) 1)
                prev (* 0.5 (pow r (dec n))) bias (* prev s)]
            {:metrics [["末枚前偏差" prev] ["最终偏差" bias] ["成功概率" (+ 0.5 bias)]]
             :steps [["初值" "0 枚硬币有 0 个反面, P₀=1, 偏差 E₀=1/2."]
                     ["乘积" (str "每加入一枚, 偏差乘以 2p−1. 最后一次乘 " (fmt s) " 得 " (fmt bias) ".")]]
             :bars (mapv (fn [j] [(str j) (+ 0.5 (if (== j n) bias (* 0.5 (pow r j))))]) (range (inc n)))
             :axes ["硬币数" "偶数个反面的概率"]})))
   "3.5-4"
   (lab "分发筹码的奇偶翻转" "每次选人相互独立. 两组人数相同时立即平衡. 试将男性比例调到 100%, 再改变发放次数."
        [["男性占比" 0 100 5 60 "%"] ["筹码数" 1 16 1 5]]
        (fn [[x n]]
          (let [r (- 1 (/ x 50.0)) f #(* 0.5 (inc (pow r %)))]
            {:metrics [["前一步为偶数" (f (dec n))] ["本步为偶数" (f n)] ["本步为奇数" (- 1 (f n))]]
             :steps [["转移" (str "偶数变奇数和奇数变偶数的概率都是 " x "%.")]
                     ["去常数" (str "P(n)−1/2 是上一步偏差的 " (fmt r) " 倍.")]
                     ["核查幂次" (str "从初值 P(0)=1 走 " n " 步, 应取 " n " 次方, 固定为二次只会得到 " (fmt (f 2)) ".")]]
             :lines [["偶数" (points (range (inc n)) f)] ["奇数" (points (range (inc n)) #(- 1 (f %)))]] :axes ["筹码数" "概率"]})))
   "3.5-5"
   (lab "从当前资金向下一步推" "规定 p 为 A 赢得本局的概率. 令 p 大于 1/2, 检查哪条曲线给 A 更高的最终胜率."
        [["A 初值" 1 16 1 3] ["B 初值" 1 16 1 7] ["A 单局胜率" 10 90 1 50 "%"]]
        (fn [[a b x]]
          (let [t (+ a b) p (/ x 100.0) q (- 1 p) f #(ruin % t p)]
            {:metrics [["A 最终胜率" (f a)] ["A 破产" (- 1 (f a))] ["反向代入" (ruin a t q)]]
             :steps [["端点" (str "P(0)=0, P(" t ")=1.")]
                     ["按下一局条件化" (str "P(a)=pP(a+1)+qP(a−1) = " (fmt (* p (f (inc a)))) " + " (fmt (* q (f (dec a)))) ".")]
                     ["解差分" (if (== x 50) (str "重根给出线性解 a/T = " (fmt (/ a t)) ".")
                                    (str "r=q/p=" (fmt (/ q p)) ", P(a)=(rᵃ−1)/(rᵀ−1). 原式使用 p/q, 等于互换胜负方向."))]]
             :lines [["胜后加一" (points (range (inc t)) f)] ["交换方向" (points (range (inc t)) #(ruin % t q))] ["当前" [[a (f a)]]]]
             :axes ["A 的资金" "最终获胜概率"]})))
   "3.6"
   (lab "指示量的和与积" "两份试验相互独立. 比较成功次数的期望与至少成功一次的概率."
        [["试验 A 成功率" 0 100 5 50 "%"] ["试验 B 成功率" 0 100 5 50 "%"]]
        (fn [[x y]]
          (let [p (/ x 100.0) q (/ y 100.0) r (* p q) u (- (+ p q) r)]
            {:metrics [["次数期望" (+ p q)] ["至少一次" u] ["两次" r]]
             :steps [["逐项期望" (str "E[X+Y] = " (fmt (+ p q)) ", 此式无需独立.")]
                     ["扣除重合" (str "独立使 E[XY] = pq = " (fmt r) ", 故 E[X+Y−XY] = " (fmt u) ".")]]
             :bars [["零次" (- 1 u)] ["一次" (- u r)] ["两次" r]]})))
   "3.6-1"
   (lab "一双完整袜子出现在哪里" "每个无序对只计一次. 试着恰好留下 1 只, 再把所有袜子抽完."
        [["总对数 n" 2 10 1 3] ["要求抽出 k" 1 20 1 4]]
        (fn [[n k]]
          (let [m (* 2 n) r (min m k) f #(/ (choose % 2) (dec m))]
            {:metrics [["实际抽出" r] ["候选对" (choose r 2)] ["完整对期望" (f r)]]
             :steps [["无序配对" (str "最多抽出 " m " 只. 当前 C(" r ",2) = " (fmt (choose r 2)) ".")]
                     ["逐对相加" (str "每对匹配概率 1/" (dec m) ", 平均完整对数 " (fmt (f r)) ".")]]
             :lines [["期望对数" (points (range (inc m)) f)] ["当前" [[r (f r)]]]] :axes ["抽出只数" "期望对数"]})))
   "3.6-2"
   (lab "没有一封信装对" "把命中位置的指示量展开, 交替加减得到错排概率. 图上同时画出至少命中一次的概率."
        [["信件数 n" 1 15 1 5]]
        (fn [[n]]
          (let [n (long n) v (matching n)]
            {:metrics [["全部错位" v] ["至少一封命中" (- 1 v)] ["偏离 1/e" (abs (- v (exp -1)))]]
             :steps [["指定 k 封" "选位置有 C(n,k) 种, 指定它们全命中的概率为 (n−k)!/n!, 乘积是 1/k!."]
                     ["逐项相消" (str "前一步的 " (fmt (matching (dec n))) (if (odd? n) " − " " + ") "1/" n "! = " (fmt v) ".")]]
             :lines [["全部错位" (points (range 1 16) matching)] ["至少一封" (points (range 1 16) #(- 1 (matching %)))] ["所选" [[n v]]]]
             :axes ["信件数" "概率"]})))
   "3.6-3"
   (lab "有放回抽样会漏掉多少" "样本量等于总体大小时, 仍有约 1/e 的对象没见过. 改变抽取轮数, 每轮共抽 N 次."
        [["对象数 N" 2 50 1 10] ["轮数" 1 4 1 1]]
        (fn [[n r]]
          (let [q (- 1 (/ 1.0 n)) f #(* n (pow q %)) k (* n r)]
            {:metrics [["抽取次数" k] ["漏掉期望" (f k)] ["已见期望" (- n (f k))]]
             :steps [["单一对象" (str "一次错过的概率是 " (fmt q) ", 连续错过的概率是 " (fmt (pow q k)) ".")]
                     ["逐个相加" (str "漏掉数的期望 = N(1−1/N)ᵏ = " (fmt (f k)) ".")]]
             :lines [["有放回" (points (range (inc k)) f)] ["首轮不放回" [[0 n] [n 0]]]] :axes ["抽取次数" "未见对象"]})))
   "3.7"
   (lab "Galileo 的马值多少钱" "两种估价固定为 10 和 1000. 改变真值, 看绝对差和对数距离各自在哪里分出高下."
        [["真实价值" 10 1000 5 100]]
        (fn [[t]]
          (let [f #(abs (ln (/ (double %) t)))]
            {:metrics [["低估绝对差" (- t 10)] ["高估绝对差" (- 1000 t)] ["低估对数距离" (f 10)] ["高估对数距离" (f 1000)]]
             :steps [["加法尺度" "算术中点 (10+1000)/2 = 505, 两侧绝对差在那里相等."]
                     ["乘法尺度" (str "真值/10 = " (fmt (/ t 10.0)) ", 1000/真值 = " (fmt (/ 1000.0 t)) ", 二者在真值 100 处相等.")]]
             :bars [["估价 10" (f 10)] ["估价 1000" (f 1000)]] :axes ["估价" "对数距离"]})))
   "3.8"
   (lab "对数曲线和两点间的弦" "对称地改变两种终值, 观察期望的对数与对数的期望相差多大. 这里初值归一化为 1."
        [["相对振幅" 5 90 5 50 "%"]]
        (fn [[x]]
          (let [a (/ x 100.0) b (- 1 a) c (+ 1 a) m (* 0.5 (+ (ln b) (ln c)))]
            {:metrics [["平均终值" 1] ["平均对数" m] ["弦与曲线之差" (- m)]]
             :steps [["两点平均" (str "两种终值 " (fmt b) " 和 " (fmt c) " 的等权平均为 1, ln 1=0.")]
                     ["曲率" (str "ln 的二阶导数是 −1/x², 它是凹函数. 弦中点的纵坐标仅为 " (fmt m) ".")]]
             :lines [["ln x" (points (linspace b c 60) ln)] ["弦" [[b (ln b)] [c (ln c)]]] ["弦中点" [[1 m]]]] :axes ["相对终值" "对数"]})))
   "3.8-side"
   (lab "相减后只剩奇次幂" "分别截断 ln(1+x) 与 ln(1−x) 的展开. 观察相减后的部分和为何每隔一项才变化."
        [["x" 0.05 0.95 0.05 0.5] ["保留次数" 1 20 1 5]]
        (fn [[x n]]
          (let [s (fn [k] (sum (for [i (range 1 (inc (long k)) 2)] (/ (* 2 (pow x i)) i))))
                v (ln (/ (inc x) (- 1 x)))]
            {:metrics [["部分和" (s n)] ["真值" v] ["截断误差" (- v (s n))]]
             :steps [["积分" (str "几何级数逐项积分, 第 k 项的大小为 xᵏ/k. 此处一次项为 " (fmt x) ".")]
                     ["作差" (str "偶次抵消, 奇次加倍. 前 " n " 次幂共保留 " (quot (inc (long n)) 2) " 个非零项.")]]
             :lines [["截断值" (points (range 1 21) s)] ["精确值" [[1 v] [20 v]]] ["当前" [[n (s n)]]]] :axes ["最高次数" "对数比"]})))
   "3.8-1"
   (lab "一单位变化的二阶近似" "把 N 调小到接近 1, 再增大 N, 比较精确损失和首项近似. 纵轴显示损失的正值."
        [["初始数量 N" 2 50 1 5]]
        (fn [[n]]
          (let [f #(* 0.5 (ln (- 1 (/ 1.0 (sq %))))) g #(/ -0.5 (sq %))]
            {:metrics [["对数变化" (f n)] ["近似" (g n)] ["误差" (- (g n) (f n))]]
             :steps [["相乘" (str "(1+1/N)(1−1/N) = " (fmt (- 1 (/ 1.0 (sq n)))) ".")]
                     ["截断" (str "取其自然对数的一半. 若仅留 −1/(2N²), 得 " (fmt (g n)) ".")]]
             :bars [["精确损失" (- (f n))] ["首项" (- (g n))]]})))
   "3.8-2"
   (lab "三枚公平币的对称支付" "调节每个单位 A 占初始数量 N 的比重. 观察各类结果对平均对数变化的加权贡献."
        [["A / N" 1 33 1 10 "%"]]
        (fn [[x]]
          (let [r (/ x 100.0) a (/ (ln (- 1 (sq (* 3 r)))) 8) b (* 0.375 (ln (- 1 (sq r))))]
            {:metrics [["平均净支付" 0] ["±3A 合计" a] ["±A 合计" b] ["平均对数变化" (+ a b)]]
             :steps [["按正面数合并" "四种净支付由小到大, 权重依次为 1/8, 3/8, 3/8, 1/8."]
                     ["两两配对" (str "最外一对给出 " (fmt a) ", 中间一对给出 " (fmt b) ", 对数结果不抵消.")]]
             :bars (mapv (fn [k] [(str k "A") (* (binom 3 0.5 (/ (+ k 3) 2)) (ln (+ 1 (* k r))))]) [-3 -1 1 3])})))
   "3.8-3"
   (lab "不对称支付的零均值条件" "固定赢 A, 输 B, 令 pA=qB. 当 N 变大时, 观察曲线从下方接近零."
        [["A" 1 10 1 6] ["B" 1 10 1 4] ["初始数量 N" 11 100 1 20]]
        (fn [[a b n]]
          (let [p (/ (double b) (+ a b)) q (- 1 p) f #(+ (* p (ln (+ 1 (/ a (double %))))) (* q (ln (- 1 (/ b (double %))))))
                slope (/ (* p a (+ a b)) (* n (- n b) (+ n a)))]
            {:metrics [["p" p] ["对数变化" (f n)] ["导数" slope]]
             :steps [["平衡条件" (str "p=B/(A+B), 两边均为 " (fmt (* p a)) ".")]
                     ["求导核对" (str "负支付项求导的分子为 B/N². 合并为 C(A+B)/[N(N−B)(N+A)] = " (fmt slope) ".")]]
             :lines [["对数变化" (points (range 11 101) f)] ["零线" [[11 0] [100 0]]] ["当前" [[n (f n)]]]] :axes ["初始数量" "G(N)"]})))
   "3.8-4"
   (lab "理想化的风险合并" "假定全额补偿且无额外成本. 增加损失占比, 对比固定成本与不确定损失的平均对数."
        [["损失概率" 1 99 1 10 "%"] ["损失占比" 1 95 1 50 "%"]]
        (fn [[x r]]
          (let [p (/ x 100.0) a (/ r 100.0) f #(ln (- 1 (* p %))) g #(* p (ln (- 1 %))) xs (linspace 0 0.95 60)]
            {:metrics [["固定成本占比" (pct (* p a))] ["对数差" (- (f a) (g a))]]
             :steps [["等成本" (str "确定付出 pA/N=" (pct (* p a)) ", 与随机损失期望一致.")]
                     ["变换后比较" (str "ln(1−pA/N) = " (fmt (f a)) ", p ln(1−A/N) = " (fmt (g a)) ".")]]
             :lines [["固定成本" (points xs f)] ["随机损失" (points xs g)] ["当前差距" [[a (f a)] [a (g a)]]]] :axes ["损失占比" "对数变化"]})))
   "3.9"
   (lab "扰动为何在一阶相消" "让三类结果的概率分别增加 ε, 减少 ε, 保持不变. 对照单个事件和两次同类的概率."
        [["扰动 ε" -0.3 0.3 0.01 0.05]]
        (fn [[e]]
          (let [u (/ 1.0 3) f #(+ u (* 2 (sq %))) xs (linspace -0.3 0.3 60)]
            {:metrics [["第一类概率" (+ u e)] ["两次同类" (f e)] ["增加量" (* 2 (sq e))]]
             :steps [["保持归一" "三个扰动之和为零, 三项概率之和仍为 1."]
                     ["平方求和" (str "(1/3+ε)²+(1/3−ε)²+(1/3)² = 1/3 + " (fmt (* 2 (sq e))) ".")]]
             :lines [["第一类" (points xs #(+ u %))] ["同类" (points xs f)] ["当前同类" [[e (f e)]]]] :axes ["ε" "概率"]})))
   "3.9-1"
   (lab "非均匀生日的精确检验" "365 天按正弦规律改变生日概率. 逐日递推不重合的概率, 比较精确值和含排列重数的二阶近似."
        [["人数 m" 2 60 1 23] ["相对振幅" 0 90 1 10 "%"]]
        (fn [[m x]]
          (let [n 365 a (/ x 36500.0) d (distinct-probs n a) u (distinct-probs n 0.0)
                approx (fn [j] (* (u j) (- 1 (* (choose j 2) (/ (* n n (sq a)) (* 2.0 (dec n)))))))
                m (long m) js (range 2 61)]
            {:metrics [["均匀无重合" (u m)] ["扰动无重合" (d m)] ["二阶近似" (approx m)]]
             :steps [["累积" "加入概率为 p 的新日期时, 从大到小更新 Dⱼ ← Dⱼ + j p Dⱼ₋₁. 系数 j 计入新日期的所有位置."]
                     ["首项" (str "∑εᵢ=0, ∑εᵢ²=nA²/2=" (fmt (* 0.5 n (sq a))) ".")]
                     ["二阶项" (str "计入 C(m,2) 种位置选择后, 相对修正为 −C(m,2)n∑εᵢ²/(n−1), 当前绝对误差 " (fmt (abs (- (d m) (approx m)))) ".")]]
             :lines [["均匀" (points js u)] ["扰动" (points js d)] ["二阶" (points js approx)] ["当前" [[m (d m)]]]]
             :axes ["人数" "无重合概率"]})))
   "3.9-2"
   (lab "电梯偏好与鞍点" "正方向让每人偏爱不同的楼层, 负方向让三人都偏爱第一层. 绝对值为 1 时偏好完全确定."
        [["有向扰动" -1 1 0.05 0]]
        (fn [[x]]
          (let [f (fn [v] (let [t (abs v) p (fn [i j] (+ (/ (- 1.0 t) 3) (if (= j (if (neg? v) 0 i)) t 0)))]
                            (sum (for [a (range 3) b (range 3) :when (not= a b)]
                                   (* (p 0 a) (p 1 b) (p 2 (- 3 a b)))))))]
            {:metrics [["均匀基线" (f 0)] ["各下一人" (f x)] ["偏离量" (- (f x) (f 0))]]
             :steps [["概率矩阵" (str "每人给各层保留 " (fmt (/ (- 1 (abs x)) 3)) ", 另把 " (fmt (abs x)) " 加到偏爱层.")]
                     ["六种排列" (str "各取三行不同列的元素相乘再求和, 得 " (fmt (f x)) ".")]
                     ["局部方向" "均匀点附近, 共同偏好降低成功率, 分散偏好提升成功率."]]
             :lines [["成功率" (points (linspace -1 1 80) f)] ["均匀基线" [[-1 (f 0)] [1 (f 0)]]] ["当前" [[x (f x)]]]]
             :axes ["有向扰动" "概率"]})))
   "3.9-3"
   (lab "第一次重复的中位数与期望" "N 包含首次重复的那个人. 将日概率振幅调到 0.002, 对照书中计算与模拟. 这里用逐日递推重新核算."
        [["日概率振幅 A" 0 0.0027 0.0001 0]]
        (fn [[a]]
          (let [d (distinct-probs 365 a) [mu med sd] (waiting-stats d)]
            {:metrics [["中位数" med] ["平均人数" mu] ["标准差" sd]]
             :steps [["尾分布" (str "P(N>j) 等于前 j 人生日互异的概率. 首次降到 1/2 或更小是在 j=" med ".")]
                     ["尾和" (str "从 j=0 开始累加 P(N>j), E[N] = " (fmt mu) ".")]
                     ["二阶矩" (str "按 2j+1 加权得到 E[N²] = " (fmt (+ (sq sd) (sq mu))) ". 若 A=0.002, 精确递推约为 22 人, 与书中 24.6 有差异.")]]
             :lines [["仍无重复" (points (range 71) d)] ["中位线" [[0 0.5] [70 0.5]]] ["首次过线" [[med (d med)]]]]
             :axes ["人数" "尾概率"]})))
   "3.9-4"
   (lab "重复生日的十二组模拟" "每组独立重复, 记录直到生日重复为止的人数均值. 采样按例 3.9-3 的周期模型进行, 包括首次重复者."
        [["每组次数" 10 500 10 100] ["振幅 A" 0 0.0027 0.0001 0.002] ["种子" 1 100 1 31]]
        (fn [[k a seed]]
          (let [rand-u (rng seed) d (distinct-probs 365 a) mu (expected-time d)
                sample (fn [] (let [u (rand-u)] (inc (count (take-while #(> % u) (rest d))))))
                av (mapv (fn [_] (/ (sum (repeatedly (long k) sample)) k)) (range 12))
                book [20.97 21.14 23.16 22.48 22.20 23.59 20.07 21.79 23.21 20.63 22.32 22.33]
                avg (/ (sum av) 12)]
            {:metrics [["组均值的平均" avg] ["精确期望" mu] ["模拟差" (- avg mu)] ["原表平均" (/ (sum book) 12)]]
             :steps [["反演" "用独立的均匀数 U, 寻找第一个满足 P(N>j)≤U 的 j. 此法直接抽取首次重复人数."]
                     ["分组" (str "每组取 " k " 个样本, 第一组平均为 " (fmt (first av)) ".")]
                     ["全部合并" (str "12 组共 " (* k 12) " 次, 平均 " (fmt avg) ".")]]
             :bars (mapv (fn [j v ref] [(str j) v mu ref]) (range 1 13) av book) :legend ["组平均" "精确期望" "原表 A=0.002"]})))
   "3.10"
   (lab "容斥的符号为何交替" "考虑一个同时落在 k 个集合里的点. 每一阶柱子表示该点被加上或减去的次数."
        [["命中集合数 k" 1 10 1 3]]
        (fn [[k]]
          (let [terms (mapv #(long (Math/round (double (* (if (odd? %) 1 -1) (choose k %))))) (range 1 (inc (long k))))]
            {:metrics [["单次计数" k] ["容斥合计" (sum terms)]]
             :steps [["第 j 阶" (str "选择 j 个命中的集合共有 C(" k ",j) 种, 奇数阶加, 偶数阶减.")]
                     ["二项展开" (str "各项相加等于 1−(1−1)^" k "=1, 每个并集中的点只计一次.")]]
             :bars (mapv (fn [j v] [(str j) v]) (range 1 (inc k)) terms) :axes ["交集阶数" "带符号次数"]})))
   "3.10-1"
   (lab "两份校对清单还漏掉多少" "假定各错误被发现的机会相同, 两位校对者独立. 令共同错误数降到零, 看估计为何失效."
        [["第一份" 10 60 1 24] ["第二份" 10 60 1 18] ["共同发现" 0 10 1 6]]
        (fn [[a b c]]
          (let [u (- (+ a b) c) n (when (pos? c) (capture a b c))]
            {:metrics [["已知不同错误" u] ["估计总数" (or n "不可辨识")] ["估计遗漏" (if n (- n u) "未知")]]
             :steps [["容斥" (str a " + " b " − " c " = " u " 个已知错误.")]
                     ["独立假设" (if n (str "共同率 c/N≈(a/N)(b/N), 故 N≈ab/c = " (fmt n) ".") "没有共同发现项, 分母为零, 不能据此断言总数无穷.")]]
             :bars (cond-> [["仅甲" (- a c)] ["仅乙" (- b c)] ["共同" c]] n (conj ["估计漏掉" (- n u)]))})))
   "3.10-2"
   (lab "标记重捕的比例估计" "先标记并放回, 再抽一个样本. 观察重捕数只减少一只时, 总体估计如何改变."
        [["已标记" 20 120 5 50] ["重抽样本" 20 100 5 40] ["重捕标记" 1 20 1 10]]
        (fn [[a b c]]
          (let [f #(capture a b %)]
            {:metrics [["样本标记占比" (pct (/ (double c) b))] ["估计总体" (f c)] ["少一只的估计" (if (> c 1) (f (dec c)) "无分母")]]
             :steps [["等比例假设" (str "总体中 " a "/N 应近似于样本中的 " c "/" b ".")]
                     ["交叉相乘" (str "若标记不改变捕获机会, N≈" (fmt (f c)) ". 标记对象更易重捕时会低估总体.")]]
             :lines [["估计总体" (points (range 1 21) f)] ["当前" [[c (f c)]]]] :axes ["重捕标记数" "估计数量"]})))
   "3.10-3"
   (lab "把误差逐项传入估计" "初值为 50, 40 和 10. 横轴等比例放大或缩小三项误差, 检查一阶式在哪些范围内可靠."
        [["第一项误差" -5 5 1 1] ["第二项误差" -5 5 1 1] ["重合误差" -4 4 1 1]]
        (fn [[a b c]]
          (let [f #(capture (+ 50 (* a %)) (+ 40 (* b %)) (+ 10 (* c %)))
                g #(+ 200 (* % (+ (* 4 a) (* 5 b) (* -20 c)))) xs (linspace 0 2 60)]
            {:metrics [["实际变化" (- (f 1) 200)] ["一阶变化" (- (g 1) 200)] ["余项" (- (f 1) (g 1))]]
             :steps [["初值" "N=50×40/10=200. 三个方向的偏导分别为 4, 5, −20."]
                     ["合成" (str "4ε₁+5ε₂−20ε₃ = " (fmt (- (g 1) 200)) ". 分母误差权重最大.")]]
             :lines [["直接计算" (points xs f)] ["一阶近似" (points xs g)] ["当前" [[1 (f 1)]]]] :axes ["误差倍数" "估计总体"]})))
   "3.10-4"
   (lab "一个周期里的倍数筛" "按行读数, 绿色为没有因子 2, 3, 5 的整数. 图中仅列首尾周期各 30 个数, 统计量覆盖全部周期."
        [["起始周期 M" 0 10 1 0] ["完整周期数 N−M" 1 12 1 1]]
        (fn [[m k]]
          (let [period (fn [j] (range (inc (* 30 j)) (+ 31 (* 30 j))))
                xs (mapcat period (distinct [(long m) (long (dec (+ m k)))]))
                pack #(mapv vec (partition 10 %))]
            {:metrics [["总计" (* 30 k)] ["至少一因子" (* 22 k)] ["全部排除后" (* 8 k)] ["保留概率" (/ 4.0 15)]]
             :steps [["单项" (str "每 30 个数共有 15+10+6 次命中. " k " 组共 " (* 31 k) " 次.")]
                     ["扣重" (str "减去 6,10,15 的倍数 " (* k 10) " 项, 再加回 30 的倍数 " k " 项.")]]
             :grid (pack (map (fn [i] (if (some #(zero? (mod i %)) [2 3 5]) 0 1)) xs))
             :cells (pack (map str xs)) :legend ["含因子" "保留"]})))
   "3.11"
   (lab "方法复核与模型误差" "用独立同分布的两枚偏币比较两件事的敏感性. 一件只看首枚, 另一件看两枚是否同面."
        [["正面率偏差" -40 40 1 5 "百分点"]]
        (fn [[x]]
          (let [e (/ x 100.0) p (+ 0.5 e) gap (* 2 (sq e))]
            {:metrics [["首枚正面" p] ["两枚一致" (+ 0.5 gap)] ["一致率改变量" gap]]
             :steps [["枚举" (str "同面概率 p²+(1−p)² = " (fmt (+ (sq p) (sq (- 1 p)))) ".")]
                     ["代换检验" (str "令 p=1/2+ε, 同面率只受二次项 2ε² = " (fmt gap) " 影响.")]]
             :bars [["首枚正面" 0.5 p] ["两枚同面" 0.5 (+ 0.5 gap)]] :legend ["公平" "扰动后"]})))})
