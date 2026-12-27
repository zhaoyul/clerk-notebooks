(ns hamming.prob.m02
  "计数, 分布与极限. 给图和展开式传递同一组数据."
  (:require [hamming.prob.math :refer :all]))

(defn- lab [title hint params run]
  {:title title :hint hint :params params :run #(run (mapv long %))})

(defn- c [n k] (Math/round (double (choose n k))))
(defn- ints-to [n] (range 1 (inc n)))
(defn- zero-to [n] (range (inc n)))
(defn- books [k0]
  (lab (if (= 3 k0) "书架上的前三个位置" "从三本扩展到六本")
       "每个位置少一种选择. 沿横轴读出各因子, 试试只留一个空位."
       [["不同书 n" 8 16 1 10] ["取出 k" 1 8 1 k0]]
       (fn [[n k]]
         (let [factors (mapv #(- n %) (range k)) ordered (reduce * factors)]
           {:metrics [["排列数" ordered] ["末位可选" (peek factors)] ["忽略次序" (c n k)]]
            :steps [["乘法原理" (str (apply str (interpose " × " factors)) " = " ordered)]
                    ["阶乘" (str n "! / " (- n k) "! = " ordered)]
                    ["顺序" (str "每组选出的书有 " k "! = " (fmt (fac k)) " 种排法.")]]
            :axes ["书架位置" "本次可选的书"] :bars (mapv vector (ints-to k) factors)}))))

(defn- boxes [nonempty?]
  (lab (if nonempty? "先给每个箱子一件" "允许空箱的分隔法")
       (if nonempty? "把箱数增到物品数以上, 看哪一步无法继续." "固定第一箱的件数. 各柱相加就是全部分配数.")
       [["相同物品 r" 1 20 1 8] ["不同箱子 n" 2 10 1 4]]
       (fn [[r n]]
         (let [reserved (if nonempty? n 0) left (- r reserved)
               total (c (+ left n -1) (dec n))]
           {:metrics [["分法" total] ["隔板" (dec n)] ["预留" reserved]]
            :steps [["预分配" (str r " − " reserved " = " left (when (neg? left) ", 物品不足."))]
                    ["插隔板" (if (neg? left) "没有符合要求的分法."
                               (str "从 " (+ left n -1) " 个位置选 " (dec n) " 个放隔板, 得 " total " 种."))]
                    ["按首箱分类" (str "每根柱子计算剩余 " (dec n) " 个箱子的分法.")]]
            :axes ["第一箱件数" "分法"]
            :bars (mapv (fn [k] [k (if (and nonempty? (zero? k)) 0
                                    (c (+ (- left k) (if nonempty? 1 0) n -2) (- n 2)))])
                        (zero-to r))}))))

(defn- dice [sides n]
  ;; 多项式系数按次数排列. 每多掷一次就以单骰系数卷积一次.
  (nth (iterate (fn [a]
                  (mapv (fn [k] (reduce + (map #(get a (- k %) 0) (ints-to sides))))
                        (range (+ (count a) sides))))
                [1]) n))

(defn- pgf-coefficients [n p]
  (nth (iterate (fn [a]
                  (mapv (fn [k] (+ (* (- 1 p) (get a k 0.0)) (* p (get a (dec k) 0.0))))
                        (zero-to (count a))))
                [1.0]) n))

(defn- syndrome [word]
  (reduce bit-xor 0 (for [i (ints-to 7) :when (= 1 (word (dec i)))] i)))

(defn- flip [word pos]
  (if (zero? pos) word (update word (dec pos) #(- 1 %))))

(defn- bits [v width]
  (mapv #(if (bit-test v %) 1 0) (reverse (range width))))

(def models
  {"2.1"
   (lab "月份和日期怎样抽样" "比较先均匀抽一天和先均匀抽一个月. 月份长度会改变哪一个概率?"
        [["指定月份" 1 12 1 4] ["全年天数" 365 366 1 365]]
        (fn [[month n]]
          (let [m (cond (= month 2) (- n 337) (#{4 6 9 11} month) 30 :else 31)
                p (/ (double m) n)]
            {:metrics [["当月天数" m] ["按天" (str (/ m n))] ["按月" "1/12"] ["概率差" (- p (/ 1.0 12))]]
             :steps [["日期等可能" (str m " × (1/" n ") = " (pct p))]
                     ["月份等可能" (str "该月内每一天的概率为 1/(12 × " m ") = " (pct (/ 1.0 12 m)) ".")]]
             :bars [["均匀抽日" p] ["均匀抽月" (/ 1.0 12)]]})))

   "2.2"
   (lab "截断阶乘得到排列数" "k 从零开始. 最后只余一件时, 多摆一个位置会增加多少排列?"
        [["可选物品 n" 7 14 1 10] ["位置数 k" 0 7 1 4]]
        (fn [[n k]]
          (let [p #(/ (fac n) (fac (- n %)))]
            {:metrics [["P(n,k)" (p k)] ["未使用" (- n k)] ["再取一件" (if (= n k) "已取完" (p (inc k)))]]
             :steps [["起点" (str "空排列有 1 种, P(" n ",0) = 1.")]
                     ["消去尾项" (str n "! / (" n " − " k ")! = " (fmt (p k)))]]
             :axes ["已取件数" "排列数"] :bars (points (zero-to k) p)})))

   "2.2-1" (books 3)
   "2.2-2" (books 6)

   "2.2-3"
   (lab "所有书都上架" "用相对误差检查 Stirling 公式. 每根柱子表示少估了多少百分比."
        [["书的数量 n" 1 24 1 10]]
        (fn [[n]]
          (let [est #(* (sqrt (* 2 Math/PI %)) (pow (/ % Math/E) %))
                err #(- 1 (/ (est %) (fac %)))]
            {:metrics [["n!" (fac n)] ["近似值" (est n)] ["近似/精确" (- 1 (err n))]]
             :steps [["精确排列" (str "P(" n "," n ") = " n "! = " (fmt (fac n)))]
                     ["近似" (str "√(2πn) · (n/e)ⁿ = " (fmt (est n)) ", 少估 " (pct (err n)) ".")]]
             :axes ["书的数量" "相对误差 (%)"] :bars (points (ints-to n) #(* 100 (err %)))})))

   "2.2-4"
   (lab "只有一个 b 可以辨认" "逐行移动 b. 交换任意两个 a 不会产生新的一行."
        [["a 的数量" 1 9 1 2]]
        (fn [[a]]
          (let [n (inc a) grid (mapv (fn [i] (mapv #(if (= i %) 2 1) (range n))) (range n))]
            {:metrics [["先编号排列" (fac n)] ["每行重复" (fac a)] ["不重复排列" n]]
             :steps [["给 a 编号" (str "暂时把 " a " 个 a 当作不同物品, 有 " n "! 种排列.")]
                     ["消去编号" (str n "! / " a "! = " n ", 与 b 的位置数相同.")]]
             :grid grid :cells (mapv (fn [row] (mapv {1 "a" 2 "b"} row)) grid)
             :legend ["空位" "相同的 a" "唯一的 b"]})))

   "2.2-5"
   (lab "aaabbcd 怎样消去重复" "先放 a, 再放 b, 把 c 与 d 填进最后两个位置. 柱高给出各步选择数."
        [["a 的数量" 1 7 1 3] ["b 的数量" 1 7 1 2]]
        (fn [[a b]]
          (let [n (+ a b 2) x (c n a) y (c (- n a) b)]
            {:metrics [["排列数" (* x y 2)] ["编号排列" (fac n)] ["每种重复" (* (fac a) (fac b))]]
             :steps [["去重" (str n "! / (" a "! × " b "!) = " (* x y 2))]
                     ["独立验算" (str "C(" n "," a ") × C(" (- n a) "," b ") × 2! = " x " × " y " × 2")]]
             :bars [["放 a" x] ["放 b" y] ["放 c,d" 2]]})))

   "2.3"
   (lab "展开式里找组合数" "每个因子 1+x 中选出 1 或 x. 点亮的柱子计数恰好选出 k 次 x 的项."
        [["因子数 n" 6 20 1 8] ["目标次数 k" 0 6 1 3]]
        (fn [[n k]]
          (let [v (c n k)]
            {:metrics [["xᵏ 的系数" v] ["对称项次数" (- n k)] ["有序选择" (* v (fac k))]]
             :steps [["消去顺序" (str "P(" n "," k ") / " k "! = " v)]
                     ["看补集" (str "选 " (- n k) " 个 1 的次数相同, C(" n "," (- n k) ") = " v ".")]]
             :axes ["次数" "系数"] :legend ["其余项" "目标项"]
             :bars (mapv #(if (= k %) [% 0 v] [% (c n %) 0]) (zero-to n))})))

   "2.3-1"
   (lab "把 1 和 −1 代入二项式" "奇次项变号后抵消偶次项. 比较原式, 交错式和求导式."
        [["幂次 n" 1 16 1 6]]
        (fn [[n]]
          (let [ks (zero-to n) a #(c n %) b #(* (if (odd? %) -1 1) (a %)) d #(* % (a %))]
            {:metrics [["总和" (sum (map a ks))] ["交错和" (sum (map b ks))] ["加权和" (sum (map d ks))]]
             :steps [["x=1" (str "(1+1)^" n " = " (fmt (pow 2 n)))]
                     ["x=−1" (str "偶次与奇次系数各为 " (fmt (pow 2 (dec n))) ".")]
                     ["导数取 1" (str n " × 2^" (dec n) " = " (fmt (* n (pow 2 (dec n)))))]]
             :bars (mapv #(vector % (a %) (b %) (d %)) ks) :legend ["C(n,k)" "交错项" "乘 k"]})))

   "2.3-2"
   (lab "发桥牌时给座位编号" "每手牌内部不计顺序. 四个持牌人互换手牌, 计数是否应该改变?"
        [["每手张数 k" 1 13 1 13] ["座位数 s" 2 5 1 4]]
        (fn [[k s]]
          (let [n (* k s) hands (mapv #(choose (- n (* k %)) k) (range s))
                total (reduce * hands)]
            {:metrics [["区分座位" total] ["忽略座位" (/ total (fac s))] ["相差倍数" (fac s)]]
             :steps [["逐手选" (str "先取 C(" n "," k "), 再取 C(" (- n k) "," k "), 最后一手只有一种.")]
                     ["连乘" (str n "! / (" k "!)^" s " = " (fmt total) ", 这里座位有编号.")]
                     ["取消座位编号" (str "若只关心怎样分堆, 再除以 " s "! = " (fmt (fac s)) ".")]]
             :axes ["发到第几手" "选择数的 log₁₀"] :bars (mapv vector (ints-to s) (map #(Math/log10 %) hands))})))

   "2.3-3"
   (lab "正好抽中指定的书" "逐次抽取且不放回. 柱高是前面全中条件下这次再抽中的概率."
        [["共有 n 本" 5 18 1 7] ["指定 k 本" 1 5 1 3]]
        (fn [[n k]]
          (let [ps (mapv #(/ (double (- k %)) (- n %)) (range k))]
            {:metrics [["可能书组" (c n k)] ["目标概率" (str "1/" (c n k))] ["条件概率积" (reduce * ps)]]
             :steps [["逐次更新" (apply str (interpose " × " (map #(str (- k %) "/" (- n %)) (range k))))]
                     ["组合验算" (str "只一组符合, 1/C(" n "," k ") = " (pct (/ 1.0 (c n k))) ".")]]
             :axes ["第几次" "条件概率"] :bars (mapv vector (ints-to k) ps)})))

   "2.3-4"
   (lab "正反面恰好各一半" "改变抛掷次数. 取 n=5 直接计算 252/1024, 核对原文中对调的精确值和近似值."
        [["半数 n" 1 100 1 5]]
        (fn [[n]]
          (let [exact #(/ (choose (* 2 %) %) (pow 4 %)) approx #(/ 1.0 (sqrt (* Math/PI %)))
                xs (ints-to (max 12 n))]
            {:metrics [["精确概率" (exact n)] ["Stirling 近似" (approx n)] ["绝对误差" (abs (- (approx n) (exact n)))]]
             :steps [["等可能序列" (str "C(" (* 2 n) "," n ") / 4^" n " = " (fmt (exact n)))]
                     ["约去阶乘主项" (str "1/√(π × " n ") = " (fmt (approx n)))]]
             :axes ["n" "概率"] :lines [["组合计数" (points xs exact)] ["近似" (points xs approx)] ["当前" [[n (exact n)]]]]})))

   "2.3-5"
   (lab "缺门的牌会被数几次" "按原文先把四种缺门概率相加. 减小手牌数, 看同一手缺多门导致的重复计数."
        [["手牌张数 k" 1 26 1 13]]
        (fn [[k]]
          (let [term (fn [j] (/ (* (choose 4 j) (choose (- 52 (* 13 j)) k)) (choose 52 k)))
                a (term 1) b (term 2) d (term 3) p (+ (- a b) d)]
            {:metrics [["原式首项" a] ["至少缺一门" p] ["重复部分" (- b d)]]
             :steps [["逐门计数" (str "4 C(39," k ") / C(52," k ") = " (fmt a))]
                     ["减去交集" (str "同时缺两种指定花色, 共减去 6 C(26," k ") / C(52," k ") = " (fmt b) ".")]
                     ["加回三重交集" (str "加回 " (fmt d) ", 得 " (pct p) ".")]]
             :bars [["逐门相加" a] ["减两重后" (- a b)] ["容斥结果" p]]})))

   "2.3-6" (boxes false)
   "2.3-7" (boxes true)

   "2.4"
   (lab "二项分布的峰在哪里" "调到 (n+1)p 为整数, 检查两根相邻柱子是否同高."
        [["试验次数 n" 2 32 1 9] ["成功率 p" 5 95 5 50 "%"]]
        (fn [[n a]]
          (let [p (/ a 100.0) m (* (inc n) a) k (quot m 100) pmf #(binom n p %)]
            {:metrics [["众数" (if (zero? (mod m 100)) (str (dec k) ", " k) k)]
                       ["峰高" (pmf k)] ["均值" (* n p)]]
             :steps [["相邻概率比" (str "b(j)/b(j−1) = (" (inc n) "−j) × " a "/(j × " (- 100 a) ").")]
                     ["由增转减" (str "比值 ≥ 1 等价于 j ≤ (n+1)p = " (fmt (/ m 100.0)) ".")]
                     ["核对" (str "各项相加为 " (fmt (sum (map pmf (zero-to n)))) ".")]]
             :axes ["成功次数" "概率"] :bars (points (zero-to n) pmf)})))

   "2.4-1"
   (lab "平均一件次品, 恰好一件的概率" "每批 n 件, 单件缺陷率为 1/n. 比较没有次品与恰有一件次品的概率, 看它们如何从两侧趋近 1/e."
        [["批量 n" 2 2000 1 1000]]
        (fn [[n]]
          (let [q #(- 1 (/ 1.0 %)) p0 #(pow (q %) %) p1 #(pow (q %) (dec %))
                xs (sort (distinct [2 3 4 5 10 20 50 100 200 500 n 1000 2000]))
                logpoints (fn [f] (mapv #(vector (Math/log10 %) (f %)) xs))]
            {:metrics [["恰一件" (p1 n)] ["无次品" (p0 n)] ["共同极限" (exp -1)]]
             :steps [["数位置" (str "C(" n ",1) × (1/" n ") = 1, 其余 " (dec n) " 件必须合格.")]
                     ["核对表格" (str "表中 qⁿ = " (fmt (p0 n)) ". 除以 q 才得到 qⁿ⁻¹ = " (fmt (p1 n)) ".")]]
             :axes ["log₁₀ n" "概率"] :lines [["恰一件" (logpoints p1)] ["无次品" (logpoints p0)]
                                              ["1/e" (logpoints (constantly (exp -1)))] ["当前" [[(Math/log10 n) (p1 n)]]]]})))

   "2.4-2"
   (lab "至少一件次品的两次近似" "把 np 调到接近 1, 观察截断指数级数所引入的误差."
        [["批量 n" 10 1000 10 500] ["每万件缺陷数" 1 10 1 5]]
        (fn [[n rate]]
          (let [p (/ rate 10000.0) z (* n p) exact #(- 1 (pow (- 1 p) %))
                approx #(- 1 (exp (- (* % p)))) taylor #(- (* % p) (* 0.5 (sq (* % p)))) xs (linspace 0 n 40)]
            {:metrics [["np" z] ["精确值" (exact n)] ["指数近似" (approx n)] ["二次近似" (taylor n)]]
             :steps [["取补" (str "1 − (1−" (fmt p) ")^" n " = " (fmt (exact n)))]
                     ["指数" (str "1 − exp(−" (fmt z) ") = " (fmt (approx n)))]
                     ["二阶" (str (fmt z) " − " (fmt (/ (sq z) 2)) " = " (fmt (taylor n)))]]
             :axes ["批量" "至少一件缺陷的概率"]
             :lines [["精确" (points xs exact)] ["指数" (points xs approx)] ["二次" (points xs taylor)]]})))

   "2.4-3"
   (lab "一包软盘要补几张" "目标是交付 10 张好盘. 逐项相加, 检查只算首个失败项的误差."
        [["额外张数" 0 4 1 1] ["新缺陷率" 1 5 1 1 "%"]]
        (fn [[j rate]]
          (let [p (/ rate 100.0) n (+ 10 j) old (- 1 (pow 0.9999 10))
                loss (fn [i] (sum (map #(binom (+ 10 i) p %) (range (inc i) (+ 11 i)))))
                first-term (binom n p (inc j))]
            {:metrics [["旧生产线失败率" old] ["当前失败率" (loss j)] ["相对倍数" (/ (loss j) old)]]
             :steps [["失败条件" (str "装入 " n " 张. 出现 " (inc j) " 张或更多坏盘时, 好盘不足 10 张.")]
                     ["首项" (str "b(" (inc j) "," n "," (fmt p) ") = " (fmt first-term))]
                     ["完整尾和" (str "再加 " (fmt (- (loss j) first-term)) ", 得 " (pct (loss j)) ".")]]
             :axes ["额外张数" "每百万包失败数"] :legend ["新生产线" "旧线不补"]
             :bars (mapv #(vector % (* 1e6 (loss %)) (* 1e6 old)) (zero-to 4))})))

   "2.4-4"
   (lab "伽利略的三骰问题" "把 9 和 10 的无序分拆与有序结果对照. 每个分拆能排成 1, 3 或 6 种次序."
        [["较小的和 s" 3 17 1 9] ["每骰面数" 6 9 1 6]]
        (fn [[s m]]
          (let [groups (group-by first (for [a (ints-to m) b (range a (inc m)) d (range b (inc m))]
                                         [(+ a b d) (cond (= a d) 1 (or (= a b) (= b d)) 3 :else 6)]))
                count-ways #(reduce + (map second (groups %))) pp #(/ (count-ways %) (pow m 3))
                unpack #(str % " 有 " (count (groups %)) " 种分拆, "
                             (apply str (interpose "+" (map second (groups %)))) " = " (count-ways %) " 种次序.")]
            {:metrics [[(str "和为 " s) (pp s)] [(str "和为 " (inc s)) (pp (inc s))] ["总样本" (pow m 3)]]
             :steps [["排序后再展开" (unpack s)] ["相邻的和" (unpack (inc s))]
                     ["归一化" (str "每个有序三元组的概率都是 1/" (fmt (pow m 3)) ".")]]
             :axes ["点数和" "有序结果数"] :legend ["其余" "s" "s+1"]
             :bars (mapv (fn [k] (assoc [k 0 0 0] (cond (= k s) 2 (= k (inc s)) 3 :else 1) (count-ways k)))
                         (range 3 (inc (* 3 m))))})))

   "2.4-5"
   (lab "Bose–Einstein 的占据数" "若每个占据向量等可能, 第一格含几个球? 对照给球编号后独立投放的模型."
        [["不可区分的球 n" 1 16 1 3] ["格子数 k" 2 10 1 6]]
        (fn [[n k]]
          (let [total (c (+ n k -1) n) fav #(c (+ (- n %) k -2) (- n %)) p #(/ (double (fav %)) total)]
            {:metrics [["配置数" total] ["单个配置" (/ 1.0 total)] ["首格空" (p 0)]]
             :steps [["隔板" (str "把 " (dec k) " 块隔板插入球列, C(" (+ n k -1) "," n ") = " total ".")]
                     ["固定首格" (str "若首格空, 剩下 " (dec k) " 格有 " (fav 0) " 种配置.")]
                     ["区别模型" (str "若给球编号, " k "^" n " 种投放等可能, 多项式系数才是配置的重数.")]]
             :axes ["第一格球数" "概率"] :legend ["占据向量均匀" "编号独立投放"]
             :bars (mapv #(vector % (p %) (binom n (/ 1.0 k) %)) (zero-to n))})))

   "2.4-6"
   (lab "Fermi–Dirac 的占位限制" "每格最多一球. 再按第一格是空还是满拆成两类."
        [["格子数 n" 5 18 1 6] ["球数 k" 1 5 1 3]]
        (fn [[n k]]
          (let [a (c (dec n) k) b (c (dec n) (dec k)) total (+ a b)]
            {:metrics [["配置数" total] ["单个配置" (/ 1.0 total)] ["首格占用率" (/ (double b) total)]]
             :steps [["选位置" (str "C(" n "," k ") = " total)]
                     ["分类" (str "首格空有 " a " 种, 满有 " b " 种. 占用率 " b "/" total " = " (str (/ k n)) ".")]]
             :bars [["首格空" a] ["首格满" b]]})))

   "2.5"
   (lab "从概率分布到加权均值" "让一次试验的取值是 −1, 0, b. 固定负值的概率为 1/4, 观察每项对期望的贡献."
        [["正值 b" 1 10 1 3] ["正值概率" 0 75 5 25 "%"]]
        (fn [[b a]]
          (let [p (/ a 100.0) u (- (* p b) 0.25)]
            {:metrics [["期望" u] ["零值概率" (- 0.75 p)] ["正项贡献" (* p b)]]
             :steps [["归一" (str "P(X=0) = 1 − 0.25 − " (fmt p) " = " (fmt (- 0.75 p)))]
                     ["加权求和" (str "−0.25 + 0 + " b " × " (fmt p) " = " (fmt u))]]
             :legend ["p(x)" "x·p(x)"] :bars [["−1" 0.25 -0.25] ["0" (- 0.75 p) 0] [(str b) p (* p b)]]})))

   "2.5-1"
   (lab "骰子能掷出期望值吗" "切换奇数和偶数面. 观察成对点数离均值的距离."
        [["等可能面数 m" 2 20 1 6]]
        (fn [[m]]
          (let [u (/ (inc m) 2.0)]
            {:metrics [["均值" u] ["一次命中均值" (if (odd? m) (/ 1.0 m) 0)]]
             :steps [["各面求和" (str "1+…+" m " = " (quot (* m (inc m)) 2))]
                     ["各占 1/m" (str "(" m "+1)/2 = " (fmt u) (if (even? m) ", 落在两个面值之间." ", 恰是中间面值."))]]
             :axes ["点数 i" "i−μ"] :bars (points (ints-to m) #(- % u))})))

   "2.5-2"
   (lab "同一枚硬币的两种赋值" "用 1,0 记次数, 用 1,−1 记净收益. 调整正面概率看均值怎样换算."
        [["正面概率 p" 0 100 1 50 "%"]]
        (fn [[a]]
          (let [p (/ a 100.0) q (- 1 p)]
            {:metrics [["平均次数" p] ["平均净收益" (- p q)]]
             :steps [["计数 X" (str "E[X] = 1 × " (fmt p) " + 0 × " (fmt q) " = " (fmt p))]
                     ["收益 Y=2X−1" (str "E[Y] = 2 × " (fmt p) " − 1 = " (fmt (- p q)))]]
             :legend ["计数贡献" "收益贡献"] :bars [["正面" p p] ["反面" 0 (- q)] ["合计" p (- p q)]]})))

   "2.5-3"
   (lab "两骰之和有两种求均值法" "按点数和汇总概率, 再分别计算每枚骰子的均值. 核对两种算法."
        [["每骰面数 m" 2 12 1 6]]
        (fn [[m]]
          (let [counts (dice m 2) ks (range 2 (count counts)) p #(/ (counts %) (sq m))
                u (sum (map #(* % (p %)) ks))]
            {:metrics [["有序对" (sq m)] ["逐项加权" u] ["两均值相加" (inc m)]]
             :steps [["合并同和" (str "和为 " (inc m) " 的有 " (counts (inc m)) " 对, 概率 " (fmt (p (inc m))) ".")]
                     ["求和" (str "Σ s P(S=s) = " (fmt u))]
                     ["线性性" (str "E[X]+E[Y] = 2 × " (fmt (/ (inc m) 2.0)) " = " (inc m))]]
             :axes ["点数和 s" "P(S=s)"] :bars (points ks p)})))

   "2.5-4"
   (lab "押上一面还是押优势面" "试验相互独立. 固定每次输赢为 ±1, 看知道偏置方向能带来多少变化."
        [["正面概率 p" 50 100 1 70 "%"]]
        (fn [[a]]
          (let [p (/ a 100.0) q (- 1 p) edge #(- (* 2 %) 1) gain #(sq (edge %)) xs (linspace 0.5 1 50)]
            {:metrics [["跟随上次" (gain p)] ["始终押正面" (edge p)] ["差额" (- (edge p) (gain p))]]
             :steps [["连续相同" (str "赢率 p²+q² = " (fmt (+ (sq p) (sq q))) ", 输率 2pq = " (fmt (* 2 p q)) ".")]
                     ["期望差" (str "净收益 (p−q)² = " (fmt (gain p)) ", 知道方向时为 p−q = " (fmt (edge p)) ".")]]
             :axes ["p" "平均净收益"]
             :lines [["跟随" (points xs gain)] ["已知方向" (points xs edge)] ["当前差额" [[p (gain p)] [p (edge p)]]]]})))

   "2.5-side"
   (lab "整数幂和的归纳步" "选一次, 二次或三次幂. 对照直接累加和闭式在第 n 步的增量."
        [["末项 n" 1 20 1 6] ["幂次 r" 1 3 1 3]]
        (fn [[n r]]
          (let [tri #(/ (* % (inc %)) 2.0)
                f (case r 1 tri 2 #(/ (* (tri %) (inc (* 2 %))) 3) 3 #(sq (tri %)))
                formula (case r 1 "n(n+1)/2" 2 "n(n+1)(2n+1)/6" 3 "[n(n+1)/2]²")]
            {:metrics [["逐项和" (sum (map #(pow % r) (ints-to n)))] ["闭式" (f n)] ["本步增量" (pow n r)]]
             :steps [["初值" (str "S(n) = " formula ", S(1) = 1.")]
                     ["从 n−1 到 n" (str "S(" (dec n) ") + " n "^" r " = " (fmt (f (dec n))) " + " (fmt (pow n r)) " = " (fmt (f n)))]]
             :axes ["k" "数值"] :legend ["k 的幂" "前 k 项和"]
             :bars (mapv #(vector % (pow % r) (f %)) (ints-to n))})))

   "2.6"
   (lab "九个 1 和一个离群值" "把全组数据变换为 Y=cX+b. 单独平移或缩放, 对比标准差, 绝对偏差和方差."
        [["第十个值 x" 1 31 1 6] ["缩放 c" -3 3 1 1] ["平移 b" -8 8 1 0]]
        (fn [[x scale shift]]
          (let [a (+ scale shift) b (+ (* x scale) shift) u (/ (+ (* 9 a) b) 10.0)
                d (abs (- a u)) e (abs (- b u)) v (/ (+ (* 9 (sq d)) (sq e)) 10.0) mad (/ (+ (* 9 d) e) 10.0)]
            {:metrics [["均值" u] ["方差" v] ["标准差" (sqrt v)] ["平均绝对偏差" mad]]
             :steps [["变换" (str "九个 " a " 和一个 " b ", 均值为 " (fmt u) ".")]
                     ["偏差平方" (str "(9 × " (fmt d) "² + " (fmt e) "²)/10 = " (fmt v) ", 是原方差的 " (fmt (sq scale)) " 倍.")]
                     ["绝对偏差" (str "相对均值的平均偏差为 " (fmt mad) ", 相对中位数为 " (fmt (/ (abs (- b a)) 10.0)) ".")]]
             :legend ["对方差的贡献" "对绝对偏差的贡献"]
             :bars [["九个常规值" (* 0.9 (sq d)) (* 0.9 d)] ["一个特殊值" (* 0.1 (sq e)) (* 0.1 e)]]})))

   "2.6-1"
   (lab "一枚骰子的两种方差算法" "选中一个面, 看它对方差的贡献. 再核对平方均值与均值平方的差."
        [["观察面 i" 1 6 1 1]]
        (fn [[i]]
          (let [d #(- % 3.5) term #(/ (sq (d %)) 6) xs (ints-to 6)
                v (sum (map term xs)) e2 (/ (sum (map sq xs)) 6)]
            {:metrics [["偏差" (d i)] ["该面贡献" (term i)] ["方差" v] ["贡献占比" (pct (/ (term i) v))]]
             :steps [["逐面求和" (str i " 点贡献 (" (fmt (d i)) ")²/6 = " (fmt (term i)) ", 六项共 70/24 = 35/12.")]
                     ["换一种算法" (str "E[X²] − E[X]² = " (fmt e2) " − 3.5² = " (fmt (- e2 (sq 3.5))))]]
             :legend ["其他面" "观察面"] :axes ["点数" "方差贡献"]
             :bars (mapv #(if (= i %) [% 0 (term %)] [% (term %) 0]) xs)})))

   "2.6-2"
   (lab "从 1 到 M 的均匀分布" "扩大取值范围, 用平方和公式检查方差的增长率."
        [["等可能结果 M" 1 60 1 6]]
        (fn [[m]]
          (let [u #(/ (inc %) 2.0) e2 #(/ (* (inc %) (inc (* 2 %))) 6.0)
                v #(/ (dec (sq %)) 12) xs (ints-to (max 10 m))]
            {:metrics [["均值" (u m)] ["二阶矩" (e2 m)] ["方差" (v m)]]
             :steps [["求和" (str "Σ i/M = " (fmt (u m)) ", Σ i²/M = " (fmt (e2 m)) ".")]
                     ["相减" (str "E[X²] − E[X]² = (" m "² − 1)/12 = " (fmt (v m)))]]
             :axes ["M" "数值"] :lines [["二阶矩" (points xs e2)] ["均值平方" (points xs #(sq (u %)))]
                                       ["方差" (points xs v)] ["当前" [[m (v m)]]]]})))

   "2.6-3"
   (lab "独立骰子的方差相加" "把同一批点数相加或取平均. 标准差随 n 的变化方向相反."
        [["独立骰子 n" 1 10 1 3]]
        (fn [[n]]
          (let [counts (dice 6 n) ks (range n (count counts)) pmf #(/ (counts %) (pow 6 n))
                u (* n 3.5) variance (sum (for [k ks] (* (sq (- k u)) (pmf k))))]
            {:metrics [["和的均值" u] ["和的方差" variance] ["和的标准差" (sqrt variance)] ["平均数的标准差" (/ (sqrt variance) n)]]
             :steps [["独立相加" (str "交叉项为零, V(S) = " n " × 35/12 = " (fmt (* n (/ 35.0 12))))]
                     ["按图验算" (str "Σ (s − " (fmt u) ")² P(S=s) = " (fmt variance))]
                     ["平均数" (str "V(S/n) = V(S)/" n "² = " (fmt (/ variance (sq n))))]]
             :axes ["点数和" "概率"] :bars (points ks pmf)})))

   "2.7"
   (lab "一枚骰子的生成函数" "改变 t 来给不同次幂加权. t=1 时, 几何级数的分式应改用极限."
        [["面数 m" 2 12 1 6] ["t × 100" 0 125 1 100]]
        (fn [[m a]]
          (let [t (/ a 100.0) term #(/ (pow t %) m) g (sum (map term (ints-to m)))
                dg (sum (map #(/ (* % (pow t (dec %))) m) (ints-to m)))]
            {:metrics [["t" t] ["G(t)" g] ["G′(t)" dg] ["G′(1)" (/ (inc m) 2.0)]]
             :steps [["逐项相加" (str "Σ tⁱ/" m " = " (fmt g))]
                     ["求和公式" (if (= 100 a) (str "t=1 时直接相加, " m " 项各为 1/" m ", 得 1.")
                                  (str "t(1−t^" m ")/[" m "(1−t)] = " (fmt (/ (* t (- 1 (pow t m))) m (- 1 t)))))]
                     ["求导" (str "Σ i tⁱ⁻¹/" m " = " (fmt dg) ". t=1 时即为均值.")]]
             :axes ["次数 i" "tⁱ/M"] :bars (points (ints-to m) term)})))

   "2.7-1"
   (lab "由二项生成函数的导数读出矩" "G″(1) 计算的是 k(k−1) 的期望. 把一次导数加回来才得到二阶矩."
        [["试验次数 n" 1 18 1 8] ["成功率 p" 5 95 5 50 "%"]]
        (fn [[n a]]
          (let [p (/ a 100.0) u (* n p) d (* n (dec n) (sq p)) e2 (+ d u) v (* u (- 1 p))]
            {:metrics [["G′(1)" u] ["G″(1)" d] ["E[X²]" e2] ["方差" v]]
             :steps [["一次导数" (str "np = " n " × " (fmt p) " = " (fmt u))]
                     ["二次导数" (str "n(n−1)p² = " (fmt d))]
                     ["消去均值平方" (str "G″(1) + G′(1) − G′(1)² = " (fmt (- e2 (sq u))) " = npq")]]
             :legend ["k·P(k)" "k(k−1)·P(k)"] :axes ["成功次数 k" "对导数的贡献"]
             :bars (mapv (fn [k] (let [m (* k (binom n p k))] [k m (* (dec k) m)])) (zero-to n))})))

   "2.7-2"
   (lab "逐次卷积得到二项分布" "橙色是最后一次成功的贡献, 绿色是最后一次失败的贡献. 同一 k 的两项相加得到新分布."
        [["试验次数 n" 1 18 1 6] ["成功率 p" 5 95 5 50 "%"]]
        (fn [[n a]]
          (let [p (/ a 100.0) q (- 1 p) prev (pgf-coefficients (dec n) p) ks (zero-to n)
                fail #(* q (get prev % 0)) win #(* p (get prev (dec %) 0)) pmf #(+ (fail %) (win %))]
            {:metrics [["均值" (* n p)] ["方差" (* n p q)] ["系数之和" (sum (map pmf ks))]]
             :steps [["单次" (str "G(t) = " (fmt q) " + " (fmt p) "t, G″(1) = 0.")]
                     ["再乘一次" (str "新的一次项系数为 q·a₁ + p·a₀ = " (fmt (fail 1)) " + " (fmt (win 1)) " = " (fmt (pmf 1)) ".")]
                     ["独立相加" (str "单次方差 p−p² = " (fmt (* p q)) ", " n " 次为 " (fmt (* n p q)) ".")]]
             :legend ["末次失败" "末次成功" "相加"] :bars (mapv #(vector % (fail %) (win %) (pmf %)) ks)})))

   "2.7-3"
   (lab "反转一条系数带, 对齐目标和" "选定三骰总和 s, 让最后一枚骰子依次为 1 到 6. 每根柱子的高度是前两骰凑出 s−i 的方式数."
        [["目标和 s" 3 18 1 10]]
        (fn [[s]]
          (let [two (dice 6 2) parts (mapv #(get two (- s %) 0) (ints-to 6)) total (reduce + parts)]
            {:metrics [["三骰计数" total] ["总样本" 216] ["目标概率" (/ total 216.0)]]
             :steps [["先卷积一次" (str "最后一枚取 1 时, 先找两骰和 " (dec s) ", 有 " (first parts) " 种.")]
                     ["再卷积" (str (apply str (interpose " + " parts)) " = " total)]
                     ["恢复分母" (str "G(t)³ 中 t^" s " 的系数为 " total "/216 = " (pct (/ total 216.0)) ".")]]
             :axes ["最后一枚的点数 i" "两骰和为 s−i 的计数"] :bars (mapv vector (ints-to 6) parts)})))

   "2.8"
   (lab "弱大数定律控制的是尾部" "把允许误差 ε 改小, 观察橙色区域和 Chebyshev 上界. 恰落在边界也算越界."
        [["试验次数 n" 5 120 1 40] ["成功率 p" 10 90 5 50 "%"] ["误差 ε" 5 40 5 20 "%"]]
        (fn [[n a b]]
          (let [p (/ a 100.0) eps (/ b 100.0) ks (zero-to n) pmf #(binom n p %)
                outside #(>= (abs (- (* 100 %) (* n a))) (* b n))
                tail (sum (map pmf (filter outside ks))) v (/ (* p (- 1 p)) n) bound (/ v (sq eps))]
            {:metrics [["频率方差" v] ["精确尾部" tail] ["有效上界" (min 1 bound)]]
             :steps [["独立平均" (str "V(S/n) = p(1−p)/" n " = " (fmt v))]
                     ["放大尾部" (str "P(|S/n−p| ≥ " (fmt eps) ") ≤ " (fmt bound) (when (> bound 1) ", 此时用 1 更紧."))]
                     ["逐点核对" (str "满足不等式的 " (count (filter outside ks)) " 个取值概率之和为 " (pct tail) ".")]]
             :legend ["误差内" "越界"] :axes ["成功次数" "概率"]
             :bars (mapv #(if (outside %) [% 0 (pmf %)] [% (pmf %) 0]) ks)})))

   "2.9"
   (lab "用图钉试验反推概率" "假设尖端朝上的概率固定, 每次独立投掷. 换一批模拟数据, 看频率与设定值相差多少."
        [["投掷次数 n" 50 3000 50 500] ["设定概率" 10 90 5 35 "%"] ["随机种子" 1 100 1 12]]
        (fn [[n a seed]]
          (let [p (/ a 100.0) r (rng seed) counts (vec (reductions + 0 (repeatedly n #(if (< (r) p) 1 0))))
                freq #(/ (double (counts %)) %) xs (range 10 (inc n) 10)]
            {:metrics [["朝上次数" (counts n)] ["频率" (freq n)] ["误差" (- (freq n) p)] ["理论标准差" (sqrt (/ (* p (- 1 p)) n))]]
             :steps [["从样本反推" (str "记录 " (counts n) " 次朝上, 估计 p≈" (pct (freq n)) ".")]
                     ["用模型核对" (str "模拟器采用 p=" (fmt p) ", 这批样本的绝对误差为 " (fmt (abs (- (freq n) p))) ".")]]
             :axes ["投掷次数" "频率"] :lines [["观察频率" (points xs freq)] ["设定概率" [[10 p] [n p]]]]})))

   "2.9-1"
   (lab "把第三次模拟叠在表 2.9-1 上" "书中两列是累计正面数. 变换种子重新做第三次, 对比偏离 n/2 的幅度."
        [["投掷次数 n" 200 2000 200 2000] ["随机种子" 1 100 1 17]]
        (fn [[n seed]]
          (let [r (rng seed) xs (range 0 (inc n) 200) k (quot n 200)
                a [0 108 213 327 434 530 619 709 799 897 1008] b [0 101 219 323 419 513 614 715 814 909 1011]
                sim (vec (take-nth 200 (reductions + 0 (repeatedly n #(if (> (r) 0.5) 1 0)))))
                delta (fn [runs] (mapv (fn [x h] [x (- h (quot x 2))]) xs runs))]
            {:metrics [["原表 1" (a k)] ["原表 2" (b k)] ["新模拟" (sim k)] ["次数的标准差" (sqrt (/ n 4.0))]]
             :steps [["记录" (str "随机数大于 0.5 时记 H. 此轮 " (sim k) "/" n " = " (pct (/ (double (sim k)) n)) ".")]
                     ["偏差" (str "H − n/2 = " (- (sim k) (quot n 2)))]
                     ["方差核对" (str "两种结果各乘 1/2, 单次方差为 1/4, 累计为 n/4 = " (quot n 4) ".")]]
             :axes ["试验次数" "正面数减去 n/2"]
             :lines [["原表 1" (delta a)] ["原表 2" (delta b)] ["新模拟" (delta sim)]]})))

   "2.9-2"
   (lab "德梅雷能看出这点差别吗" "每种试验各做 n 组. 对比概率差和两组样本频率的标准差之和, 这只是粗略的分辨尺度."
        [["每种试验组数 n" 100 4000 100 1500]]
        (fn [[n]]
          (let [p (- 1 (pow (/ 5.0 6) 4)) q (- 1 (pow (/ 35.0 36) 24)) gap (- p q)
                width #(+ (sqrt (/ (* p (- 1 p)) %)) (sqrt (/ (* q (- 1 q)) %))) xs (range 100 4001 50)]
            {:metrics [["单骰四掷" p] ["双骰 24 掷" q] ["标准差之和" (width n)] ["单骰总投掷" (* 52 n)]]
             :steps [["取补" (str "[1−(5/6)⁴] − [1−(35/36)²⁴] = " (fmt gap))]
                     ["估算" (str "每边容许一半差值, 取 p(1−p)≈1/4, 得 n≈1/差² = " (fmt (/ 1.0 (sq gap))) ".")]
                     ["代价" (str "(4 + 2 × 24) × " n " = " (* 52 n) " 次单骰投掷.")]]
             :axes ["每种试验的组数" "概率尺度"]
             :lines [["标准差之和" (points xs width)] ["概率差" [[100 gap] [4000 gap]]] ["当前" [[n (width n)]]]]})))

   "2.10"
   (lab "三次奇偶校验定位一个传输错误" "三行依次是发出, 收到, 修正. 把错误位置调到 0 表示没有错误. 本例只模拟单比特传输噪声."
        [["四位消息的十进制值" 0 15 1 11] ["翻转位置" 0 7 1 6]]
        (fn [[value pos]]
          (let [msg (bits value 4) [a b c d] msg raw [0 0 a 0 b c d]
                encoded (reduce (fn [w i] (if (zero? (bit-and (syndrome raw) i)) w (flip w i))) raw [1 2 4])
                received (flip encoded pos) check (syndrome received) fixed (flip received check)
                color (fn [i] (if (#{1 2 4} i) 3 1)) row (mapv color (ints-to 7))]
            {:metrics [["消息" (apply str msg)] ["校验结果" (apply str (bits check 3))] ["出错位置" (if (zero? check) "无" check)]
                       ["恢复消息" (apply str (map fixed [2 4 5 6]))]]
             :steps [["补校验位" (str "把消息放在 3,5,6,7, 选 1,2,4 使各组 1 的个数均为偶数, 得 " (apply str encoded) ".")]
                     ["复查" (str "按第 3,2,1 组读出 " (apply str (bits check 3)) ", 对应十进制 " check ".")]
                     ["修正" (if (zero? check) "三组均为偶数, 保持原样." (str "把位置 " check " 翻回, 得 " (apply str fixed) "."))]]
             :grid [row (if (zero? pos) row (assoc row (dec pos) 2)) row]
             :cells (mapv #(mapv str %) [encoded received fixed])
             :legend ["空" "消息" "出错位" "校验位"]})))

   "2.11"
   (lab "同一枚硬币, 两条求解路径" "逐次卷积计算正面数分布, 再用等长的独立模拟对照. 增大模拟批数, 留意尾部."
        [["每批次数 n" 2 16 1 10] ["正面概率" 10 90 5 50 "%"] ["模拟批数" 100 5000 100 1000]]
        (fn [[n a trials]]
          (let [p (/ a 100.0) r (rng 137) theory (pgf-coefficients n p)
                hist (frequencies (repeatedly trials #(count (filter (fn [u] (< u p)) (repeatedly n r)))))
                freq #(/ (double (get hist % 0)) trials) xs (zero-to n)
                avg (sum (map #(* % (freq %)) xs)) err (apply max (map #(abs (- (freq %) (theory %))) xs))]
            {:metrics [["理论均值" (* n p)] ["模拟均值" avg] ["最大频率误差" err]]
             :steps [["理论路径" (str "将 " n " 个 (q+pt) 相乘, 系数给出分布, 在 t=1 的一阶导数为 " (fmt (* n p)) ".")]
                     ["试验路径" (str "共模拟 " (* n trials) " 次投掷. 总正面频率为 " (pct (/ avg n)) ".")]]
             :axes ["每批正面数" "比例"] :legend ["卷积" "模拟"]
             :bars (mapv #(vector % (theory %) (freq %)) xs)})))

   "2.A"
   (lab "把无限方差的尾部单独截出" "取对称的重尾分布, P(|X|>t)=t⁻ᵅ, t≥1. 正负各半且相互独立抽样. 固定 ε=1, 看两项怎样随 n 缩小."
        [["样本量 10 的幂" 2 9 1 5] ["α × 10" 11 19 1 15] ["截断比例 k" 5 100 5 25 "%"]]
        (fn [[j a b]]
          (let [alpha (/ a 10.0) k (/ b 100.0) n (pow 10 j)
                v #(* (/ alpha (- 2 alpha)) (dec (pow (* k %) (- 2 alpha))))
                small #(/ (* 4 (v %)) %) tail #(* % (pow (* k %) (- alpha)))
                bound #(min 1.0 (+ (small %) (tail %))) xs (linspace 2 9 70)
                series (fn [f] (points xs #(f (pow 10 %))))]
            {:metrics [["α" alpha] ["E|X|" (/ alpha (dec alpha))] ["截断点 kn" (* k n)] ["总概率上界" (bound n)]]
             :steps [["截断" (str "α∈(1,2), 均值为 0 而方差发散. 截到 T=kn 后 E[U²] = α(T^(2−α)−1)/(2−α) = " (fmt (v n)) ".")]
                     ["小值部分" (str "截断后仍对称, P(|ΣU|>n/2) ≤ 4 E[U²]/n = " (fmt (small n)) ".")]
                     ["大值部分" (str "至少一项未截入的概率 ≤ n T^(−α) = " (fmt (tail n)) ".")]
                     ["合并" (str "两界分别与 n^" (fmt (- 1 alpha)) " 同阶. 和超过 1 时可用 1 代替.")]]
             :axes ["log₁₀ n" "上界"] :lines [["小值部分" (series #(min 1 (small %)))] ["大值部分" (series #(min 1 (tail %)))]
                                           ["合并" (series bound)] ["当前" [[j (bound n)]]]]})))

   "2.B"
   (lab "把二项式乘法拆成各次幂配对" "让 m=n=k, 看平方和怎样得到中心项. 改变 m 或 n, 观察各配对的贡献."
        [["左边幂次 m" 4 14 1 6] ["右边幂次 n" 4 14 1 6] ["取系数 k" 1 8 1 6]]
        (fn [[m n k]]
          (let [pair #(* (c m %) (c n (- k %))) xs (zero-to k) total (reduce + (map pair xs))]
            {:metrics [["配对求和" total] ["C(m+n,k)" (c (+ m n) k)] ["C(−n,k)" (* (if (odd? k) -1 1) (c (+ n k -1) k))]]
             :steps [["递推核对" (str "C(n,k) = " (inc (- n k)) "/" k " × " (c n (dec k)) " = " (c n k))]
                     ["负阶" (str "C(−n,k) = (−1)^" k " C(" (+ n k -1) "," k "), 其中正阶系数为 " (c (+ n k -1) k) ".")]
                     ["卷积" (str "把 C(m,i)C(n,k−i) 对 i 求和, 得 " total " = C(" (+ m n) "," k ").")]
                     ["中心项" (str "若三参数均为 " n ", 就得到 Σ C(" n ",i)² = " (c (* 2 n) n) ".")]]
             :axes ["左因子次数 i" "配对方式数"] :bars (points xs pair)})))})

