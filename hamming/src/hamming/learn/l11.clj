(ns hamming.learn.l11
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all]
            [clojure.string :as str]))
(def sections [[1 "交换论证与最短码长"] [14 "五符号的两种 Huffman 树"] [22 "八个频数和编码代价"]
               [30 "从均匀分布到逗号码"] [34 "奇偶校验的能力与盲点"] [41 "继电器与恒重码"]
               [43 "加权校验与人工录入"] [50 "ISBN 与人机界面"]])
(defn- huff [ws high?]
  (let [rank #(sort-by (juxt :w (if high? :t (comp - :t))) %)]
    (loop [q (rank (map-indexed (fn [i w] {:w w :t 0 :codes {i ""}}) ws)) hist []]
      (if (= 1 (count q))
        (let [cs (mapv (:codes (first q)) (range (count ws))) p (mapv #(/ % (sum ws)) ws)
              m (sum (map * p (map count cs)))]
          {:codes cs :hist hist :mean m :var (sum (map * p (map #(sq (- (count %) m)) cs)))})
        (let [[a b & tail] q w (+ (:w a) (:w b)) grow (fn [x bit] (update-vals (:codes x) #(str bit %)))]
          (recur (rank (conj tail {:w w :t (inc (count hist)) :codes (merge (grow a 0) (grow b 1))}))
                 (conj hist [(:w a) (:w b) w (mapv :w tail)])))))))
(defn- tree [ws high?]
  (let [{:keys [codes mean var]} (huff ws high?) l (apply max (map count codes)) row (fn [f] (mapv (fn [s] (mapv #(f (get s %)) (range l))) codes))]
    {:grid (row #(case % \0 1 \1 2 0)) :cells (row #(if % (str %) ""))
     :legend ["叶后空位" "0" "1"] :metrics [["平均位数" mean] ["码长方差" var] ["最长" l]]
     :steps [["从小到大合并" (str "各行对应原顺序的符号, 权重 " (str/join ", " ws) ".")]
             ["回溯标号" (str "左右位可以整体互换. 本次叶深 " (str/join ", " (map count codes)) ".")]
             ["按频率加权" (str "Σpᵢlᵢ=" (fmt mean) ", Σpᵢ(lᵢ−L)²=" (fmt var) ".")]]}))
(defn- bits [w n] (mapv #(if (bit-test (long n) %) 1 0) (reverse (range w))))
(defn- weighted [xs] (reduce + (map * xs (iterate dec (count xs)))))
(def models
 [(lab 12 "把长码让给较少出现的符号" "只比较两个叶子, 其余项保持不变. 交换叶子不会破坏前缀树."
       [["高频概率" 25 75 1 40 "%"] ["低频概率" 1 25 1 10 "%"] ["长码位数" 2 7 1 4]]
       (fn [[p q l]]
         (let [a (* 0.01 (+ (* p l) q)) b (* 0.01 (+ p (* q l)))]
           {:metrics [["交换前" a] ["交换后" b] ["每符号节省" (- a b)]]
            :bars [["交换前" a] ["交换后" b]] :legend ["两叶对均值的贡献"]
            :steps [["抵消其余各项" (str "长码 " l " 位, 短码 1 位. 交换前后贡献分别为 " (fmt a) " 与 " (fmt b) ".")]
                    ["提取公因式" (str "(p高−p低)(l长−1)=" (fmt (- a b)) ". 频率相等时没有差别.")]]})))
  (lab 15 "五个叶子的合并队列" "沿图 11.1 逐轮选取最小两项. 权重乘 10 后使用整数."
       [["合并轮次" 1 4 1 1]]
       (fn [[j]]
         (let [hist (:hist (huff [4 2 2 1 1] false)) [a b z restw] (hist (dec j))]
           {:metrics [["取出" (str a " + " b)] ["放回概率" (/ z 10.0)] ["剩余项数" (inc (count restw))]]
            :bars (into [["新结点" z]] (map-indexed (fn [i w] [(str "保留 " (inc i)) w]) restw)) :legend ["整数权重"]
            :steps [["压缩" (str "合并 " a " 与 " b " 得 " z ", 总和仍为 10.")]
                    ["累计代价" (str "每次合并使该组各叶深度加一. 至此贡献 " (fmt (/ (sum (map #(nth % 2) (take j hist))) 10)) " 位.")]]})))
  (lab 21 "相同均值, 两种树形" "0 表示合并结点排在同权叶子的下方, 1 表示上方. 每行一个码字, 比较图 11.2 与图 11.4 的叶深."
       [["并列时新结点靠上" 0 1 1 0]] (fn [[x]] (tree [4 2 2 1 1] (= x 1))))
  (lab 25 "原式的 155 位能用前缀码实现吗" "按原式第三行的八项反推码长, 让最后两个权重为 2 的叶子各下移一层, 观察 Kraft 和. 原式保留, 这里单独校核."
       [["末两叶长度" 4 5 1 4]]
       (fn [[k]]
         (let [ls [2 2 3 3 3 4 k k] ws [20 12 10 6 5 3 2 2]
               v (mapv #(pow 2 (- %)) ls) slots (sum v) cost (reduce + (map * ls ws))]
           {:metrics [["总位数" cost] ["平均位数" (/ cost 60.0)] ["Kraft 和" slots] ["可行性" (if (> slots 1) "不可行" "可行")]]
            :bars (mapv (fn [i w] [(str "s" (inc i)) (* 32 w)]) (range 8) v)
            :legend ["折算为深度 5 的槽位数, 共 32 槽"]
            :steps [["还原长度" (str "按频数与码长相乘相加, 两个末项各贡献 " (* 2 k) " 位, 共 " cost " 位.")]
                    ["检验可行性" (str "相当于占用 " (fmt (* 32 slots)) " 个最深层槽位. " (if (> slots 1) "原式多占两个槽, 违反 Kraft 不等式." "槽位恰好填满, 可用不同的末位区分两个叶子."))]
                    ["复核图 11.5" "末两项应该是两个不同的五位码字. 由合并权重求和得 159/60=2.65 位, 原式写成 155/60≈2.58 位."]]})))
  (lab 27 "重新合并八个符号的频数" "原表的分母是 60. 固定其他七项, 改动第一项的相对频数, 观察树的重排."
       [["首项次数" 1 40 1 20]]
       (fn [[n]]
         (let [ws [n 12 10 6 5 3 2 2] {:keys [codes hist mean]} (huff ws true) total (sum (map #(nth % 2) hist))]
           {:metrics [["总位数" total] ["平均码长" mean] ["比三位码节省" (- (* 3 (sum ws)) total)]]
            :bars (mapv (fn [i] [(str "s" (inc i)) (* (count (codes i)) (ws i)) (* 3 (ws i))]) (range 8))
            :legend ["Huffman 位数" "三位定长"]
            :steps [["从叶子算" (str "码长为 " (str/join ", " (map count codes)) ". 分别乘原频数再相加.")]
                    ["从合并结点复核" (str (str/join "+" (map #(nth % 2) hist)) "=" (fmt total) ".")]
                    ["归一化" (str (fmt total) "/" (fmt (sum ws)) "=" (fmt mean) " 位.")]]})))
  (lab 28 "备份文件多大才值得压缩" "假设每组 60 个符号的频数都与图 11.5 一致. 定长码预先约定, 压缩文件另需一次性传树. 试两种结束方式."
       [["组数" 1 20 1 4] ["码树等额外开销" 0 200 5 60 "位"] ["结束方式 (0 已知长度, 1 结束符)" 0 1 1 1]]
       (fn [[n h eof]]
         (let [payload (+ 159 (* 2 eof)) fixed (+ h (* 6 eof)) raw #(* 180 %) coded #(+ fixed (* payload %))
               first-win (inc (quot fixed (- 180 payload))) xs (range 1 21)]
           {:metrics [["定长文件" (raw n) "位"] ["含开销的压缩文件" (coded n) "位"] ["净节省" (- (raw n) (coded n)) "位"] ["首次节省" first-win "组"]]
            :lines [["定长" (points xs raw)] ["Huffman" (points xs coded)] ["所选文件" [[n (coded n)]]]] :axes ["组数" "文件位数"]
            :steps [["核对数据" "每组定长 60×3=180 位. 按修正后的 Huffman 树, 每组原需 159 位."]
                    ["约定结尾" (if (zero? eof) "双方已知符号总数, 无需结束符." "把一个长 5 位的叶子拆成两个 6 位码字. 原符号每组出现 2 次, 多用 2 位. 新的结束符全文件只写一次.")]
                    ["计入开销" (str "共 " payload "×" n "+" fixed "=" (coded n) " 位. 只有组数大于 " fixed "/" (- 180 payload) " 时才开始净节省.")]]})))

  (lab 32 "等概率码和逗号码的分界" "令相邻权重成等比. 比值为 1 时八项等可能, 比值为 2 时逐层分出一个叶子."
       [["相邻权重比" 1 2.5 0.05 1]]
       (fn [[r]] (tree (mapv #(double (Math/round (* 100 (pow r %)))) (reverse (range 8))) true)))
  (lab 33 "同样多的符号, 多长的报文" "假定符号独立, 使用原五项概率. 对比两种并列规则产生的总长度标准差."
       [["符号数" 1 200 1 50]]
       (fn [[n]]
         (let [d (fn [hi] (sqrt (* n (:var (huff [4 2 2 1 1] hi)))))]
           {:metrics [["平均长度" (* n 2.2)] ["长树标准差" (d false)] ["宽树标准差" (d true)]]
            :bars [["长树" (d false)] ["宽树" (d true)]] :legend ["标准差 (位)"]
            :steps [["期望相加" (str "每符号 2.2 位, 共 " (fmt (* 2.2 n)) " 位.")]
                    ["独立时方差相加" (str "标准差乘 √" n ", 两者差 " (fmt (- (d false) (d true))) " 位.")]]})))
  (lab 36 "四个数据位加一位偶校验" "最后一格是校验位. 改变数据, 再翻转一个位置. 0 表示不翻转."
       [["数据值" 0 15 1 9] ["错误位置" 0 5 1 3]]
       (fn [[n j]]
         (let [x (bits 4 n) tx (conj x (mod (reduce + x) 2)) rx (if (zero? j) tx (update tx (dec j) #(- 1 %)))]
           {:metrics [["校验位" (last tx)] ["收到 1 的个数" (reduce + rx)] ["检查" (if (odd? (reduce + rx)) "报警" "通过")]]
            :grid [(vec (concat [1 1 1 1] [3])) (mapv #(if (= % j) 2 1) (range 1 6))] :cells [tx rx] :legend ["空" "发送 / 接收" "翻转" "校验位"]
            :steps [["配偶" (str "前四位有 " (reduce + x) " 个 1, 补 " (last tx) ".")]
                    ["复核" (str "接收行总数模 2 等于 " (mod (reduce + rx) 2) ". 奇偶性只说明是否出现奇数次翻转.")]]})))
  (lab 39 "二项噪声下的漏检" "保持每位错误独立, 调高 np, 看恰好两位出错与所有非零偶数错误."
       [["块长 n" 4 120 1 16] ["每位错误" 0.1 10 0.1 1 "%"]]
       (fn [[n x]]
         (let [p (* x 0.01) b #(binom n p %) miss (sum (map b (range 2 (inc n) 2)))]
           {:metrics [["np" (* n p)] ["恰好一错" (b 1)] ["漏检" miss]]
            :bars (mapv #(vector (str % " 错") (b %)) (range 4)) :legend ["各项概率, 仅列 0 至 3"]
            :steps [["按错误数分组" (str "P(K=2)=C(n,2)p²(1−p)^(n−2)=" (fmt (b 2)) ".")]
                    ["累加" (str "2,4,… 位出错仍通过偶校验, 合计 " (pct miss) ".")]]})))
  (scenario 40 "重发能否消除故障" "接收端报奇偶错误, 原始数据还完好吗?" "错误发生在哪里"
            [["瞬时信道" "重新发送完好的原始块." "新噪声与前次独立时有机会正确接收." "若干扰持续, 不能沿用独立性假设."]
             ["存储单元" "从同一个坏单元反复读出." "每次可能都发送同一个错误块, 新错误甚至可能抵消奇偶报警." "需要检查发送端的已存数据并寻找可信副本."]])
  (lab 42 "五取二与七取三继电器" "枚举固定重量的合法行. 每行恰有 k 个继电器闭合, 单次状态改变会离开该集合."
       [["模式 1 为五取二, 2 为七取三" 1 2 1 1]]
       (fn [[m]]
         (let [[n k] (if (= 1 m) [5 2] [7 3]) rows (vec (filter #(= k (reduce + %)) (map #(bits n %) (range (bit-shift-left 1 n)))))]
           {:grid rows :cells rows :legend ["断开" "闭合"] :metrics [["可用模式" (count rows)] ["全部模式" (pow 2 n)]]
            :steps [["选触点" (str "C(" n "," k ")=" (count rows) ".")]
                    ["检测" (str "一个触点改变后重量为 " (dec k) " 或 " (inc k) ". 定重检查还能发现一部分偶数错.")]]})))
  (lab 45 "库存编号中的 67 与 76" "把 0–9, A–Z 和空格编码成 0 至 36. 前置模 37 校验符号, 然后交换两个输入字符."
       [["第一字符" 0 36 1 6] ["第二字符" 0 36 1 7]]
       (fn [[x y]]
         (let [c (mod (- (+ (* 2 x) (* 3 y))) 37) w (+ c (* 2 y) (* 3 x))]
           {:metrics [["校验值" c] ["交换后余数" (mod w 37)]]
            :bars [["位置 1" c c] ["位置 2" (* 2 x) (* 2 y)] ["位置 3" (* 3 y) (* 3 x)]] :legend ["原加权项" "交换后"]
            :steps [["补校验符" (str "−(2×" x "+3×" y ") mod 37=" c ".")]
                    ["交换" (str "加权和改变量等于 " (- x y) ". " (if (= x y) "相同字符互换不改变消息." "本次余数非零, 检出错序."))]]})))
  (lab 47 "只用加法得到加权和" "对应表中的 w,x,y,z. 每个字符先进入累计和, 再把累计和加进第二个寄存器."
       [["w" 0 36 1 5] ["x" 0 36 1 5] ["y" 0 36 1 6] ["z" 0 36 1 2]]
       (fn [xs]
         (let [one (vec (reductions + xs)) two (vec (reductions + one))]
           {:metrics [["累计和" (last one)] ["二次和" (last two)] ["余数" (mod (last two) 37)]]
            :bars (mapv (fn [i] [(str (nth "wxyz" i)) (one i) (two i)]) (range 4)) :legend ["和" "和的和"]
            :steps [["次数" "第一个数进入四次, 最后一个只进入一次."]
                    ["直接核对" (str "4w+3x+2y+z=" (weighted xs) ". 这里权重倒序, 右端留校验位.")]]})))
  (lab 50 "ISBN-10 的末位为何可以是 X" "用 0-306-40615-2 的前九位做演示, 改动其中一位后重算末位."
       [["第九位" 0 9 1 5] ["第八位" 0 9 1 1]]
       (fn [[a b]]
         (let [xs [0 3 0 6 4 0 6 b a] w (weighted (conj xs 0)) c (mod (- w) 11)]
           {:metrics [["加权和" w] ["校验符" (if (= 10 c) "X" (str c))] ["校验余数" (mod (+ w c) 11)]]
            :bars (mapv (fn [i v] [(inc i) (* v (- 10 i))]) (range 10) (conj xs c)) :legend ["各位贡献"]
            :steps [["从 10 到 2" (str "前九位 " (apply str xs) " 的加权和为 " w ".")]
                    ["补到 11 的倍数" (str "还差 " c ". 数值 10 写作 X. 本例只适用于 ISBN-10.")]]})))
  (lab 52 "将菜单使用次数换成叶子权重" "二选一菜单的教学模型. 调节第一项频数, 对比固定三键和按频率设计的路径. 不计重新学习成本."
       [["首项使用数" 1 90 1 40]]
       (fn [[n]] (tree [n 20 20 10 10] true)))])
