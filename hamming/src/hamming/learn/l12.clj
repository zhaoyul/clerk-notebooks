(ns hamming.learn.l12
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all] [clojure.string :as str]))
(def sections [[1 "周末停机与多数表决"] [6 "矩形、三角形和立方体"] [13 "把错误位置写成二进制"]
               [20 "四个消息位和三个校验位"] [31 "再加一位检出双错"] [34 "把码字看作立方体顶点"]
               [41 "球体积和可装入的码字数"] [46 "从维护现场看发现过程"]])
(defn- bits [n v] (mapv #(if (bit-test (long v) %) 1 0) (reverse (range n))))
(defn- flip [s i] (if (zero? i) s (update s (dec i) #(- 1 %))))
(defn- syn [s] (reduce bit-xor 0 (keep-indexed #(when (= 1 %2) (inc %1)) s)))
(defn- encode [v]
  (let [[a b c d] (bits 4 v) s [0 0 a 0 b c d] z (syn s)]
    (reduce (fn [row j] (if (pos? (bit-and z j)) (flip row j) row)) s [1 2 4])))
(defn- as-str [xs] (apply str xs))
(defn- HD [x y] (count (filter false? (map = x y))))
(defn- colors-for [rows]
  (mapv (fn [s] (mapv #(if (#{1 2 4} %1) 3 (if (= %2 1) 1 0)) (range 1 8) s)) rows))
(def models
 [(lab 4 "三台机器多数表决" "假定独立的二元判断和可靠的表决器. 同时比较三台机器和单机的错误率."
       [["单机出错率" 0 100 1 10 "%"]]
       (fn [[x]]
         (let [p (* 0.01 x) f #(+ (binom 3 % 2) (pow % 3))]
           {:metrics [["至少两机错" (pct (f p))] ["失误率变化" (pct (- (f p) p))]]
            :lines [["表决" (points (linspace 0 1 60) f)] ["单机" [[0 0] [1 1]]] ["当前" [[p (f p)]]]]
            :axes ["单机错误率" "输出错误率"]
            :steps [["列举" (str "恰两机错 3p²(1−p)=" (fmt (binom 3 p 2)) ", 三机全错 p³=" (fmt (pow p 3)) ".")]
                    ["假设" "若三台机器受同一个故障影响, 不能把各机概率直接相乘."]]})))
  (lab 7 "用交叉校验定位故障" "6 行 5 列, 最后一行和最后一列是校验位. 选择任意位置注入单错, 包括右下角."
       [["错误行" 1 6 1 3] ["错误列" 1 5 1 2]]
       (fn [[r c]]
         {:metrics [["失败行" r] ["失败列" c] ["交点序号" (+ c (* 5 (dec r)))]]
          :grid (mapv (fn [i] (mapv (fn [j] (cond (and (= i r) (= j c)) 2 (or (= i r) (= j c)) 1 (or (= i 6) (= j 5)) 3 :else 0)) (range 1 6))) (range 1 7))
          :legend ["数据" "报警行列" "错误" "校验"]
          :steps [["逐行异或" (str "只改变第 " r " 行的奇偶性.")]
                  ["逐列异或" (str "只改变第 " c " 列. 唯一交点为 (" r "," c ").")]]}))
  (lab 8 "固定 36 个数据位怎样排" "把可分解的矩形按行数排开, 额外一行一列的代价在正方形处最低."
       [["因数对序号" 1 9 1 5]]
       (fn [[i]]
         (let [xs [1 2 3 4 6 9 12 18 36] r (xs (dec i)) c (quot 36 r) a #(* (inc %) (inc (quot 36 %)))]
           {:metrics [["数据区" (str r " × " c)] ["增加位" (- (a r) 36)] ["冗余比" (/ (a r) 36.0)]]
            :bars (mapv #(vector (str %) (if (= % r) 0 (a %)) (if (= % r) (a %) 0)) xs) :legend ["总位数" "当前布局"]
            :steps [["加边" (str "(" r "+1)×(" c "+1)=" (a r) ".")]
                    ["化简" (str "R=1+1/" r "+1/" c "+1/36. 固定乘积, 当两边相等时和最小.")]]})))
  (lab 9 "两个出错格子为什么会混淆" "让第二个错位靠近固定的 (1,1). 绿色表示失败校验, 橙色表示错误点."
       [["第二个错误的行优先序号" 2 16 1 11]]
       (fn [[k]]
         (let [r (inc (quot (dec k) 4)) c (inc (mod (dec k) 4)) nr (if (= r 1) 0 2) nc (if (= c 1) 0 2)]
           {:metrics [["失败行数" nr] ["失败列数" nc]]
            :grid (mapv (fn [i] (mapv (fn [j] (cond (or (= [i j] [1 1]) (= [i j] [r c])) 2
                                                  (or (and (pos? nr) (or (= i 1) (= i r))) (and (pos? nc) (or (= j 1) (= j c)))) 1 :else 0)) (range 1 5))) (range 1 5))
            :legend ["未报警" "失败行列" "实际错误"]
            :steps [["奇偶性抵消" (str "第二错位是 (" r "," c ").")]
                    ["定位歧义" (cond (= r 1) "同一行有两错, 无法由行校验找到这一行." (= c 1) "同一列有两错, 列号消失." :else "另一个对角线上的两个点, 会触发完全相同的两行两列.")]]})))
  (lab 12 "三角形和高维阵列的开销" "边上有 n 个位置, 三角形取对角线为校验. 另两组取方阵及 n³ 立方体, 注意净载荷也在变."
       [["边长 n" 3 15 1 6]]
       (fn [[n]]
         (let [r (fn [z c] (/ (double z) (- z c))) t (r (/ (* n (inc n)) 2) n) s (r (sq n) (dec (* 2 n))) c (r (pow n 3) (- (* 3 n) 2))]
           {:metrics [["三角形 R" t] ["方阵 R" s] ["立方体 R" c]]
            :bars [["三角形" t] ["方阵" s] ["立方体" c]] :legend ["总位数 / 数据位数"]
            :steps [["三角形" (str "总位置 n(n+1)/2, 扣除 " n " 个对角位, 剩 " (quot (* n (dec n)) 2) " 位.")]
                    ["立方体" (str "三轴共享原点, 校验数 3n−2=" (- (* 3 n) 2) ". 这还没有证明最优.")]]})))
  (lab 14 "把没有出错也算一种情况" "n 维二元立方体有 2ⁿ 个位置. 去掉一个位置后, 所需的校验位数发生什么变化?"
       [["维数" 2 12 1 3] ["去掉一个位置" 0 1 1 0]]
       (fn [[n sub]]
         (let [l (- (bit-shift-left 1 n) sub) r (if (zero? sub) (inc n) n)]
           {:metrics [["位置数" l] ["校验位" r] ["未用模式" (- (pow 2 r) (inc l))]]
            :bars [["所需" (inc l)] ["n 位" (pow 2 n)] ["n+1 位" (pow 2 (inc n))]] :legend ["状态数"]
            :steps [["计数" (str "单错位置与无错状态合计 " (inc l) " 种.")]
                    ["下界" (str "最小 r 使 2ʳ≥" (inc l) ", 得 r=" r ".")]]})))
  (lab 19 "位置编号就是校验列" "前十五个位置按二进制展开. 从上到下依次代表权重 1, 2, 4, 8."
       [["错误位置, 0 表示无错" 0 15 1 6]]
       (fn [[k]]
         (let [rows (mapv (fn [j] (mapv #(if (bit-test % j) 1 0) (range 1 16))) (range 4))]
           {:grid (mapv (fn [row] (mapv #(if (= %1 k) (if (= %2 1) 2 3) %2) (range 1 16) row)) rows) :cells rows
            :legend ["不参与" "参与" "失败" "选中列未失败"]
            :metrics [["综合值" (as-str (bits 4 k))] ["错误位置" k]]
            :steps [["读列" (str "失败位对应的二进权重是 " (vec (filter #(pos? (bit-and % k)) [1 2 4 8])) ".")]
                    ["求和" (str "恢复位置 " k ". 全零综合值保留给无错状态, 这里假定至多一错.")]]})))
  (lab 28 "复现 1001 的编码与第六位纠错" "各行依次为编码、接收和纠正. 校验放在 1, 2, 4 位. 任意选择四位数据与一处翻转."
       [["原数据 (十进制)" 0 15 1 9] ["错误位置" 0 7 1 6]]
       (fn [[n k]]
         (let [tx (encode n) rx (flip tx k) z (syn rx) fix (flip rx z) rows [tx rx fix]]
           {:metrics [["已编码" (as-str tx)] ["综合值" (as-str (bits 3 z))] ["还原数据" (as-str (map fix [2 4 5 6]))]]
            :grid (if (zero? k) (colors-for rows) (assoc-in (colors-for rows) [1 (dec k)] 2))
            :cells rows :legend ["0" "1" "翻转" "校验位"]
            :steps [["放数据" (str (as-str (bits 4 n)) " 放进 3,5,6,7, 补齐各组偶校验后得到 " (as-str tx) ".")]
                    ["计算综合值" (str "按 1,2,4 顺序三项结果是 " (str/join ", " (reverse (bits 3 z))) ".")]
                    ["还原" (if (zero? z) "无需翻转, 直接去除校验位." (str "翻回第 " z " 位后, 去掉 1,2,4 位."))]]})))
  (lab 30 "把校验位移到末尾" "对两条不同消息应用同一个列重排和同一个按位取反掩码. 观察距离是否改变."
       [["另一条消息" 0 15 1 2] ["共同翻转位置" 0 7 1 4]]
       (fn [[n k]]
         (let [a (encode 9) b (encode n) f #(mapv (flip % k) [2 4 5 6 0 1 3]) rows [a b (f a) (f b)]]
           {:metrics [["原距离" (HD a b)] ["重排后" (HD (f a) (f b))]]
            :grid rows :cells rows :legend ["0" "1"]
            :steps [["对照前两行" (str "原有 " (HD a b) " 列不同.")]
                    ["对照后两行" "先共同取反指定位置, 再按 3,5,6,7,1,2,4 重排, 不同的列数不变."]]})))
  (lab 32 "附加总校验位后识别双错" "使用 1001 的扩展码. 两次可分别选 0 表示不出错, 同位翻转两次会抵消."
       [["第一错" 0 8 1 6] ["第二错" 0 8 1 3]]
       (fn [[i j]]
         (let [v (encode 9) tx (conj v (mod (reduce + v) 2)) rx (flip (flip tx i) j) z (syn (pop rx)) q (mod (reduce + rx) 2)]
           {:metrics [["旧综合值" (as-str (bits 3 z))] ["总校验" q] ["判断" (cond (zero? q) (if (zero? z) "无错" "双错") (zero? z) "总校验位错" :else (str "第 " z " 位错"))]]
            :cells [tx rx] :grid [tx (mapv #(if (= %1 %2) %1 2) tx rx)] :legend ["0" "1" "改变"]
            :steps [["分开检查" (str "前七位异或位置得 " z ", 八位一起计数得奇偶值 " q ".")]
                    ["限定范围" "至多两位错时, 总校验为偶而综合值非零表示双错. 这时只报告, 不盲目翻转."]]})))
  (lab 33 "长块节省冗余也增加多错风险" "只比较单错纠正码. 独立位错误概率由滑块给出, 观察一个块出现至少两错的概率."
       [["校验位数 r" 3 10 1 5] ["每千位预计错误" 0.1 10 0.1 1]]
       (fn [[r x]]
         (let [p (/ x 1000.0) size #(dec (pow 2 %)) share #(/ % (size %)) risk #(- 1 (binom (size %) p 0) (binom (size %) p 1)) xs (range 3 (inc r))]
           {:metrics [["块长" (size r)] ["校验占比" (pct (share r))] ["至少两错" (pct (risk r))]]
            :lines [["冗余占比" (points xs share)] ["多错概率" (points xs risk)]] :axes ["校验位数" "比例"]
            :steps [["填满综合值" (str "n=2ʳ−1, 其中数据占 " (fmt (- (size r) r)) " 位.")]
                    ["取补集" (str "1−P(0)−P(1)=" (fmt (risk r)) ". 不包括额外的总校验位.")]]})))
  (lab 38 "按三位立方体顶点分层" "每行显示一个顶点, 图中颜色按到指定中心的汉明距离分层."
       [["中心顶点" 0 7 1 0]]
       (fn [[n]]
         (let [x (bits 3 n) rows (mapv #(bits 3 %) (range 8))]
           {:grid (mapv #(vec (repeat 3 (HD x %))) rows) :cells rows :legend ["中心" "距离 1" "距离 2" "距离 3"]
            :metrics [["中心" (as-str x)] ["距 1 的点" (count (filter #(= 1 (HD % x)) rows))]]
            :steps [["逐位异或" (str "与 000 的距离是 " (HD x [0 0 0]) ".")]
                    ["选位置" "翻转 k 位有 C(3,k) 种方式, 各层数量为 1,3,3,1."]]})))
  (lab 41 "少纠一位能多检出几层错误" "假设两个最近码字 A 和 B 相距 d. 发送 A, 沿最短路径每次向 B 改一位. 上排为距 A 的位数, 下排为距 B 的位数. 两排颜色都表示半径 t 的译码结果."
       [["最小距离 d" 4 12 1 7] ["要求纠错 t" 0 4 1 2]]
       (fn [[d t]]
         (let [xs (vec (range (inc d))) s (- d 1 (* 2 t)) ok (>= s 0)
               row (mapv #(cond (and (<= % t) (<= (- d %) t)) 3 (<= % t) 1 (<= (- d %) t) 2 :else 0) xs)]
           {:metrics [["能否保证纠错" (if ok "能" "不能")] ["额外检错层数" (if ok s "无保证")] ["两球重叠的路径点" (count (filter #{3} row))]]
            :grid [row row] :cells [xs (vec (reverse xs))] :legend ["仅检出" "译为 A" "译为 B" "两球重叠"]
            :steps [["先留出两端" (str "要纠正至多 " t " 位错误, 两边都要保留半径 " t ". 最小距离至少为 " (inc (* 2 t)) ".")]
                    ["数中间的空位" (if ok (str "离 A 至多 " t " 位可纠正. 再增加 s 层只检出, 要有 2t+s < d, 所以 s 最多是 " s ".") (str "路径上距 A 为 " (- d t) " 的点也在 B 的球内. 仅凭接收串无法唯一纠正."))]
                    ["交换能力" (if ok (if (pos? t) (str "把 t 降为 " (dec t) ", 两端各让出 1 层, 额外检错层数变为 " (+ 2 s) ".") (str "不纠错时可检出 1 至 " (dec d) " 位错误.")) (str "将 t 降到 " (quot (dec d) 2) " 或以下, 才能避免重叠."))]]})))

  (lab 45 "离散球为什么不能重叠" "球内包含距离至多 k 的所有点. 复核七位单错码恰好放下 16 个球."
       [["块长 n" 7 32 1 7] ["纠错半径 k" 0 3 1 1]]
       (fn [[n k]]
         (let [v (sum (map #(choose n %) (range (inc k)))) m (Math/floor (/ (pow 2 n) v))]
           {:metrics [["最小距离要求" (inc (* 2 k))] ["单球点数" v] ["码字数上界" m]]
            :bars (mapv #(vector (str "距 " %) (choose n %)) (range (inc k))) :legend ["每层点数"]
            :steps [["球内计数" (str "V=Σ C(n,j)=" (fmt v) ", j 从 0 到 " k ".")]
                    ["装球" (str "向下取整 2ⁿ/V 得 " (fmt m) ". 这是上界, 未必总能达到.")]
                    ["增加总校验" (str "奇数最短距离增加到 " (+ 2 (* 2 k)) ", 可额外检出一层错误.")]]})))
  (scenario 48 "Morris 交换局的维护记录" "一个部件偶发错误却被纠正, 怎样保留诊断价值?" "现场记录方式"
            [["只留成功结果" "对外继续返回纠正后的结果." "服务正常, 但同一个位置的反复异常没有留下线索." "正确输出不等于设备从未失效."]
             ["保留位置与次数" "同时记录纠错时刻和综合值, 比较多次记录." "持续集中在同一位置的错误可引导维护人员检查相应部件." "记录能缩小排查范围, 仍要用独立手段验证故障."]])
  (scenario 52 "从受挫到计数证明" "重看这次发明的顺序. 如果停在第一个有用构造, 会漏掉什么?" "接下来做什么"
            [["只优化矩形" "固定消息量, 在行数与列数之间求折中." "得到该类构造的较小冗余, 三角形和高维思路仍在搜索范围之外." "局部最优不能代表所有编码的最优."]
             ["先数必要状态" "列出无错和每一种单错, 让校验结果命名这些状态." "计数下界直接引出按位编号的结构." "回忆中的准备和机缘能启发提问, 并非人人都能照表复制的发现法."]])])
