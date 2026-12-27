(ns hamming.learn.l10
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all] [clojure.string :as str]))
(def sections [[1 "信源、信道与噪声"] [13 "唯一解码与前缀树"] [32 "码字反转后的等待"]
               [35 "两棵树的平均码长"] [55 "Kraft 不等式与 McMillan 证明"] [69 "可行码长、逗号码与构造"]
               [84 "听到的消息与说出的消息"]])
(defn- comma [k] (mapv (fn [i] (str (apply str (repeat i "1")) (when (< i (dec k)) "0"))) (range k)))
(defn- decode [dict msg]
  (if (empty? msg) [[]]
      (for [s dict :when (str/starts-with? msg s) tail (decode dict (subs msg (count s)))] (into [s] tail))))
(defn- cost [p code] (sum (map * p (map count code))))
(defn- kraft [lengths] (sum (map #(pow 2 (- %)) lengths)))
(defn- digits [n w] (let [s (Long/toBinaryString n)] (str (apply str (repeat (- w (count s)) "0")) s)))
(defn- codewords [lengths]
  (loop [used 0 [l & more] lengths acc []]
    (if l (let [m (* used (pow 2 l))]
            (recur (+ used (pow 2 (- l))) more (conj acc (digits (long m) l)))) acc)))
(defn- tree [code chosen]
  (let [word (code (dec chosen)) depth (apply max (map count code))]
    {:grid (mapv (fn [s] (mapv #(if (< % (count s)) (if (= s word) 2 1) 0) (range depth))) code)
     :cells (mapv (fn [s] (mapv #(if (< % (count s)) (str (nth s %)) "") (range depth))) code)
     :legend ["已到叶子" "其他码字" "选中路径"]}))
(def models
 [(lab 10 "传输和存储共用一个信道模型" "演示每一位独立翻转的模型. 将经过的线路段改读成保存周期, 公式不变."
       [["线路段或周期数" 1 25 1 5] ["单段翻转率" 0 10 0.1 1 "%"] ["消息长度" 1 200 1 8 "位"]]
       (fn [[n p m]]
         (let [q #(* 0.5 (- 1 (pow (- 1 (* 0.02 p)) %))) ok #(pow (- 1 (q %)) m) xs (range 0 (inc n))]
           {:metrics [["每位最终翻转率" (pct (q n))] ["全报文无误" (pct (ok n))]]
            :lines [["一个比特正确" (points xs #(- 1 (q %)))] ["整条消息正确" (points xs ok)]]
            :steps [["允许偶数次翻转相消" (str "q'=q(1−p)+(1−q)p. 从 0 迭代 " n " 次得 " (fmt (q n)) ".")]
                    ["独立各位" (str "最终全部正确概率为 (1−q)^" m " = " (fmt (ok n)))]]})))
  (lab 20 "0011 究竟包含几个符号" "码本为 0, 00, 01, 11. 改变开头的 0 的个数, 枚举所有合法切割."
       [["前导零数" 1 6 1 2]]
       (fn [[n]]
         (let [msg (str (apply str (repeat n "0")) "11") paths (vec (decode ["0" "00" "01" "11"] msg))]
           {:metrics [["收到" msg] ["切分数" (count paths)]]
            :grid (mapv #(vec (mapcat (fn [i s] (repeat (count s) (inc (mod i 2)))) (range) %)) paths)
            :cells (vec (repeat (count paths) (mapv str msg))) :legend ["空位" "奇数段" "偶数段"]
            :steps [["枚举可行首词" (str "每行一种切分. 一条路径为 " (str/join " | " (first paths)) ".")]
                    ["检查歧义" (if (> (count paths) 1) (str "另一条为 " (str/join " | " (last paths)) ". 发现一个反例即可.") "这一条无歧义, 仍需检查别的报文.")]]})))
  (lab 30 "沿图 10.2 逐位解码" "移动已经读取的位数. 0, 10, 110, 111 分别表示 s1 至 s4, 遇到叶子立刻回根."
       [["已读位" 1 26 1 26]]
       (fn [[n]]
         (let [s "11010010011011100010100110" dict (comma 4)
               [out tail marks] (reduce (fn [[out q marks] b]
                                          (let [x (str q b) i (.indexOf dict x)]
                                            (if (neg? i) [out x (conj marks 1)] [(conj out (inc i)) "" (conj marks 2)])))
                                        [[] "" []] (take n s))]
           {:metrics [["完整符号" (count out)] ["尚未成词" (if (empty? tail) "无" tail)]]
            :grid (mapv vec (partition 13 (concat marks (repeat (- 26 n) 0)))) :cells (mapv vec (partition 13 (map str s)))
            :legend ["未读" "分支" "叶子"]
            :steps [["按位分支" (str "本次读入 " (subs s 0 n) ". 每个橙格结束一个符号.")]
                    ["输出序号" (if (empty? out) "尚未到达第一个叶子." (str/join " · " out))]]})))
  (lab 34 "唯一解码也可能要等到结尾" "把码字反转为 0, 01, 011, 111. 看 0 之后增加一个 1 如何改变第一个符号."
       [["连续 1 的个数" 1 20 1 11]]
       (fn [[k]]
         (let [r (mod k 3) a (str "0" (apply str (repeat r "1")))]
           {:metrics [["首词" a] ["完整 111 的组数" (quot k 3)] ["等待位数" k]]
            :grid [(vec (concat (repeat (inc r) 1) (mapcat #(repeat 3 (+ 2 (mod % 2))) (range (quot k 3)))))]
            :cells [(into ["0"] (repeat k "1"))] :legend ["空" "首词" "尾组" "相邻尾组"]
            :steps [["从右侧分组" (str k "=3×" (quot k 3) "+" r ".")]
                    ["回到开头" (str "余下 " r " 个 1 与 0 拼成 " a ". 结束信号到来前, 余数仍可能改变.")]]})))
  (lab 42 "两棵五符号树的路径" "逐行对照图 10.3 和 10.4. 在两棵树间切换, 观察同一叶子所在深度."
       [["树编号" 1 2 1 1] ["符号序号" 1 5 1 1]]
       (fn [[k i]]
         (let [c (if (= k 1) (comma 5) ["00" "01" "10" "110" "111"]) w (c (dec i))]
           (assoc (tree c i)
                  :metrics [["路径" w] ["深度" (count w)] ["总码长" (reduce + (map count c))]]
                  :steps [["读路径" (str "从根到 s" i " 依次读取 " w ".")]
                          ["核算" (str "叶子深度依次为 " (str/join ", " (map count c)) ".")]]))))
  (lab 48 "频率不均时的编码成本" "默认概率为 1/2, 1/4, 1/8, 1/16, 1/16. 向等概率连续移动, 比较两棵树的成本."
       [["等概率混合比例" 0 100 1 0 "%"]]
       (fn [[x]]
         (let [p (mapv #(+ (* % (- 100 x) 0.01) (* 0.002 x)) [0.5 0.25 0.125 0.0625 0.0625])
               a (comma 5) b ["00" "01" "10" "110" "111"]]
           {:metrics [["第一棵树" (cost p a) "位"] ["第二棵树" (cost p b) "位"]]
            :bars (mapv (fn [i] [(str "s" (inc i)) (* (p i) (count (a i))) (* (p i) (count (b i)))]) (range 5))
            :legend ["树 1 的 pᵢlᵢ" "树 2 的 pᵢlᵢ"]
            :steps [["按概率加权" (str "s1 的频率为 " (fmt (first p)) ", 在第一棵树少走一层.")]
                    ["求和" (str "第一棵树减去第二棵树为 " (fmt (- (cost p a) (cost p b))) " 位/符号.")]]})))
  (lab 54 "等概率的五符号报文" "每个符号各发送相同次数, 对照定长三位、第一棵树与第二棵树."
       [["每个符号次数" 1 100 1 1]]
       (fn [[n]] {:metrics [["总符号数" (* 5 n)] ["省下位数 (树 2 比树 1)" (* 2 n)]]
                  :bars [["定长" (* 15 n)] ["树 1" (* 14 n)] ["树 2" (* 12 n)]] :legend ["总位数"]
                  :steps [["相加" (str "两树每轮的长度和为 14 和 12, 共 " n " 轮.")]
                          ["除以符号数" "平均码长分别是 14/5 和 12/5. 报文变长不会改变这个均值."]]}))
  (lab 60 "Kraft 不等式的归纳步" "将深度三的叶子分成左右两个深度二的子树, 分别填充."
       [["左子树叶数" 0 4 1 3] ["右子树叶数" 0 4 1 4]]
       (fn [[a b]]
         {:metrics [["左 K′" (/ a 4.0)] ["右 K″" (/ b 4.0)] ["根 K" (/ (+ a b) 8.0)]]
          :grid [(mapv #(if (< % a) 1 0) (range 4)) (mapv #(if (< % b) 2 0) (range 4))]
          :cells [(mapv #(digits % 3) (range 4)) (mapv #(digits % 3) (range 4 8))] :legend ["空位" "左支" "右支"]
          :steps [["归纳假设" "任一深度二的完整子树最多有 4 个叶子, 局部 Kraft 和至多 1."]
                  ["回到根" (str "多读一位使两边的权重各减半. K=(K′+K″)/2=" (fmt (/ (+ a b) 8.0)) ".")]]}))
  (lab 67 "McMillan 的反证" "取最短码长 1、最长码长 3. 若 K>1, 比较 Kⁿ 和长度类别数 2n+1."
       [["假设的 K × 8" 7 12 1 9] ["扩展阶数 n" 2 80 1 40]]
       (fn [[z n]]
         (let [k (/ z 8.0) bound #(inc (* 2 %)) fail (first (filter #(> (pow k %) (bound %)) (range 1 81))) xs (range 1 (inc n))]
           {:metrics [["Kⁿ" (pow k n)] ["上界" (bound n)] ["首次超界" (or fail "未超界")]]
            :lines [["n log₂ K" (points xs #(* % (log2 k)))] ["log₂(2n+1)" (points xs #(log2 (bound %)))]]
            :steps [["展开" (str "n 次乘积按总长度分组. 从 " n " 到 " (* 3 n) " 共 " (bound n) " 种长度.")]
                    ["唯一性" "长度 j 最多有 2ʲ 个不同串, 每组对 Kⁿ 的贡献至多为 1."]
                    ["增长率" (if fail (str "第 " fail " 阶已经矛盾, 这种码长不可能唯一解码.") "未否定长度可行性. 实际选的码字还要验证.")]]})))
  (lab 73 "四个码长能否放下" "中间两项从 3 缩为 2, 就从 7/8 变成 9/8. 观察深度三的八个位置."
       [["第二项长度" 2 3 1 3] ["第三项长度" 2 3 1 3]]
       (fn [[a b]]
         (let [ls (sort [1 a b 3]) k (kraft ls) slots (mapcat #(repeat (long (pow 2 (- 3 %2))) %1) (range 1 5) ls)]
           {:metrics [["K" k] ["需占位置" (count slots)] ["可构造" (if (> k 1) "否" "是")]]
            :grid [(vec (concat slots (repeat (max 0 (- 8 (count slots))) 0)))]
            :cells [(mapv #(if (< % 8) (digits % 3) "超出") (range (max 8 (count slots))))]
            :legend ["空" "第 1 词" "第 2 词" "第 3 词" "第 4 词"]
            :steps [["统一到三层" (str "长度为 l 的叶子占去 2^(3−l) 个槽. 合计 " (count slots) " 个.")]
                    ["尝试构造" (if (> k 1) "超过 8 个槽, 违反必要条件." (str/join ", " (codewords ls)))]]})))
  (lab 78 "逗号码如何用完最后一条分支" "每层用 0 结束一个词, 全 1 的串留给末项. 改变符号数."
       [["符号数 q" 2 12 1 5]]
       (fn [[n]]
         (let [c (comma n) tail (pow 2 (- 1 n))]
           (assoc (tree c n)
                  :metrics [["最后码字" (last c)] ["末项权重" tail] ["K" (kraft (map count c))]]
                  :steps [["几何级数" (str "前 q−1 项之和为 1−2^(1−q)=" (fmt (- 1 tail)) ".")]
                          ["补尾" (str "全 1 码字再贡献 " (fmt tail) ", 恰好为 1.")]]))))
  (lab 83 "按二进小数构造八个叶子" "两项长 2, 两项长 3, 四项长 4. 选中第 i 个码字查看它的半开区间."
       [["序号 i" 1 8 1 5]]
       (fn [[i]]
         (let [ls [2 2 3 3 4 4 4 4] c (codewords ls) x (kraft (take (dec i) ls)) z (pow 2 (- (ls (dec i))))]
           (assoc (tree c i)
                  :metrics [["码字" (c (dec i))] ["左端" x] ["右端" (+ x z)]]
                  :steps [["先排短词" (str "前 " (dec i) " 个词占去 " (fmt x) ".")]
                          ["二进制" (str "以左端点写成 " (ls (dec i)) " 位二进小数, 得 0." (c (dec i)) ". 区间宽 " (fmt z) ".")]]))))
  (scenario 85 "把接收者的先验也画进系统" "一名主管在会上提出试探性建议, 下属会如何复述?" "发言方式"
            [["只说想法" "直接讲一个备选方向." "下属可能把猜想复述成定案, 即使逐字传输没有出错." "形式模型只保证符号还原, 无法消除职位带来的预期."]
             ["说明决定状态" "先说仍在征集反例, 再让接收者复述下一步." "可及时发现对方把讨论当成批准." "复述检查的是行动含义, 仍需容许不同意见."]])])
