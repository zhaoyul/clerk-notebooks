(ns hamming.learn.l06
  (:require [hamming.prob.math :refer :all]
            [hamming.learn.core :refer :all]))

(def sections [[1 "模仿人的求解过程"] [4 "专家能说出自己知道的一切吗"]
               [10 "把判断放到离问题近的地方"] [14 "定义与可检验的行为"]
               [18 "类比, 证据与意识"] [24 "为什么用棋局检验程序"]
               [27 "立方棋盘上的 76 条直线"] [30 "必胜, 阻挡与双重威胁"]
               [35 "让两个版本自己比赛"]])

(defn- crossing [n cap]
  (let [safe (fn [x y] (or (zero? x) (>= x y)))
        neighbors (fn [[a b z]]
                    (for [u (range (inc cap)) v (range (inc cap))
                          :let [x (- a (* z u)) y (- b (* z v))]
                          :when (and (<= 1 (+ u v) cap) (<= 0 x n) (<= 0 y n)
                                     (safe x y) (safe (- n x) (- n y)))]
                      [x y (- z)]))]
    (loop [q (conj clojure.lang.PersistentQueue/EMPTY [[n n 1]]) seen #{[n n 1]}]
      (when-let [p (peek q)]
        (let [s (peek p) nxt (remove seen (neighbors s))]
          (if (= [0 0 -1] s) p
              (recur (into (pop q) (map #(conj p %) nxt)) (into seen nxt))))))))

(defn- cube-lines [n]
  (let [axis (range n) high (dec n)
        seqs (concat (map #(repeat n %) axis) [axis (reverse axis)])]
    (for [u seqs v seqs w seqs
          :let [p (mapv vector u v w)]
          :when (neg? (compare (first p) (last p)))] p)))

(def models
  [(lab 2 "渡河解法和人的解题记录" "左右两岸各自满足 A 缺席或 A 不少于 B. 起点两组都在左岸, 不允许空船. 比较最短路径和你自己的尝试." [["每组人数" 1 6 1 3] ["船容量" 2 4 1 2]]
     (fn [[n c]]
       (let [p (crossing n c)]
         (if p
           {:metrics [["最少航次" (dec (count p))] ["途中状态" (count p)]]
            :steps [["生成合法后继" (str "船载 1 到 " c " 人, 每次只保留两岸都满足约束的状态.")]
                    ["按航次展开" (str "首次到达全员渡河需要 " (dec (count p)) " 步. 广度优先能找到短解, 不保证推理过程像人.")]]
            :lines [["左岸 A" (mapv vector (range) (map first p))] ["左岸 B" (mapv vector (range) (map second p))]] :axes ["航次" "人数"]}
           {:metrics [["路径" "无解"] ["总人数" (* 2 n)] ["容量" c]]
            :steps [["穷尽状态" (str "最多检查 2 × " (inc n) "² 个含船位的状态.")]
                    ["检验可达性" "未发现合法路径. 试着增加一座或减少两组人数."]]
            :bars [["总人数" (* 2 n)] ["容量" c]]}))))

   (lab 3 "从 5 条通用规则到 5 万条" "逐次查看原文列出的规则数. 以所有无序规则对作为冲突检查工作量的示意上限." [["扩展轮数" 0 4 1 2]]
     (fn [[k]]
       (let [n #(* 5 (pow 10 %)) pairs #(choose (n %) 2)]
         {:metrics [["规则数" (n k)] ["规则对" (pairs k)]]
          :steps [["十倍增加" (str "5 × 10^" k " = " (fmt (n k)) ".")]
                  ["配对" (str "n(n−1)/2 = " (fmt (pairs k)) ". 实际可跳过不会同时适用的规则对.")]]
          :bars (mapv (fn [j] [(str j) (Math/log10 (n j)) (Math/log10 (pairs j))]) (range (inc k))) :legend ["规则数" "规则对"] :axes ["轮数" "log₁₀ 数量"]})))

   (scenario 6 "把熟练判断写成规则" "请一位老师傅说明如何从异常声音判断机械故障. 这是迁移练习." "提取方式"
     [["只记录口述" "把对方说出的条件逐一编码." "能复现说得出的步骤, 却可能漏掉他最初筛选线索的过程." "用未见过的录音测试规则和本人是否给出相同判断."]
      ["先记录分歧" "让多人独立判别同一批录音, 在结论不同时回放." "有机会找到遗漏线索或专家之间的差别." "一致也不保证正确, 还应核实实际故障."]])

   (lab 12 "火星车等得及地球回复吗" "把原书的 20 分钟往返延迟换算成移动距离. 仅演示信息延迟, 不作为实际控制方案." [["往返延迟" 1 40 1 20 "分"] ["速度" 1 20 1 5 "cm/s"] ["可用距离" 1 100 1 4 "m"]]
     (fn [[t v d]]
       (let [s (* 0.6 v t) deadline (/ (* 100 d) v)]
         {:metrics [["等待时移动" s "m"] ["可等待时间" deadline "秒"] ["是否来得及" (if (< s d) "时间尚有余量" "已无余量")]]
          :steps [["统一单位" (str t " 分钟内移动 " t "×60×" v "/100 = " (fmt s) " m.")]
                  ["分配决策" (str "最迟 " (fmt deadline) " 秒就会到达边界. 局部异常需要就地处理, 远端可给出整体目标.")]]
          :lines [["持续前进" [[0 0] [t s]]] ["边界" [[0 d] [t d]]]] :axes ["分钟" "米"]})))

   (scenario 15 "用反例测试定义" "挑选一个判据, 看它能不能处理原文的边界案例." "判据"
     [["不能有有机材料" "按材料区分机器和其他物体." "只要换上木制零件, 原有装置就被排除了." "材料与所做工作并不一一对应."]
      ["人能做但机器做不到" "把尚未自动化的活动归入思考." "每次机器取得进展, 定义会自动缩小适用范围." "这种定义不允许机器通过测试, 无法用结果反驳."]
      ["达到牛顿的水平" "只承认少数罕见的理论创见." "大多数人自己的日常判断也会被排除." "定义先要通过正例和反例检查."]])

   (lab 17 "隔着电传机猜对多少次" "每轮要在一个人和一个程序之间二选一. 假定独立盲猜, 计算答对率达到设定值的概率." [["轮数" 10 100 10 20] ["正确率门槛" 50 100 5 70 "%"]]
     (fn [[n p]]
       (let [k (long (Math/ceil (double (/ (* n p) 100)))) mass #(binom n 0.5 %)]
         {:metrics [["至少答对" k] ["盲猜达到门槛" (pct (sum (map mass (range k (inc n)))))]]
          :steps [["随机基准" (str "若不能区分, X 服从 Bin(" n ", 1/2).")]
                  ["求尾和" (str "加总 X≥" k " 的概率. 结果只针对这组问答中的辨别能力, 不能据此证明主观体验.")]]
          :lines [["盲猜概率" (points (range (inc n)) mass)] ["门槛" [[k 0] [k (mass (quot n 2))]]]] :axes ["答对次数" "概率"]})))

   (scenario 22 "用一个反例能推到哪一步" "把化学史中的例子和机器意识的争论放在两个不同判断层次." "命题"
     [["某类产物只能由生命形成" "找到一种符合定义且能人工合成的产物." "一个可靠反例就足以否定这个全称命题." "不能因此宣称所有合成都已解决."]
      ["相同行为必然有相同体验" "比较两方对同一问题的回答." "能检验回答的一致性, 却没有独立的体验标签." "行为判据和关于内部体验的判断需分别说明."]])

   (lab 26 "从 8×8 缩到 6×6" "用候选着法均匀分支的教学树说明为何研究者尝试缩小棋盘. 分支数是示例, 不按格数直接推断合法着法." [["较大分支数" 10 40 1 30] ["较小分支数" 2 10 1 8] ["深度" 1 8 1 4]]
     (fn [[b c d]]
       {:metrics [["大树叶数" (pow b d)] ["小树叶数" (pow c d)] ["比值" (pow (/ b c) d)]]
        :steps [["逐层展开" (str "每层 b 个选择, 深 " d " 层得到 b^" d " 个末端.")]
                ["比较" (str "两树相差 " (fmt (pow (/ b c) d)) " 倍. 实际还受局面重复和剪枝影响.")]]
        :lines [["大树" (points (range (inc d)) #(* % (Math/log10 b)))] ["小树" (points (range (inc d)) #(* % (Math/log10 c)))]] :axes ["深度" "log₁₀ 叶数"]}))

   (lab 28 "数清立方体中的获胜直线" "横向四格, 纵向四格, 再逐层查看. 每格数字是穿过它的获胜直线条数, 层号从 0 起算." [["所在层" 0 3 1 0] ["只看哪类 (0 全部, 1 轴, 2 面, 3 体)" 0 3 1 0]]
     (fn [[z kind]]
       (let [ls (filter (fn [line] (or (zero? kind) (= kind (count (filter true? (map not= (first line) (last line))))))) (cube-lines 4))
             freqs (frequencies (mapcat identity ls))
             rows (mapv (fn [y] (mapv #(get freqs [% y z] 0) (range 4))) (range 4))
             hi (apply max (vals freqs))]
         {:metrics [["所选直线" (count ls)] ["全体格点" 64] ["单格最多" hi] ["达到最多的格数" (count (filter #{hi} (vals freqs)))]]
          :steps [["固定坐标" "轴线 3×4²=48. 面对角线 3×4×2=24. 体对角线 4 条."]
                  ["合并" "48+24+4=76. 全部直线下, 8 个角和 8 个内角均穿过 7 条线."]
                  ["核对" (str "当前所有层的穿越次数为 " (sum (vals freqs)) ", 等于直线数乘 4.")]]
          :grid (mapv (fn [r] (mapv #(cond (= hi %) 2 (pos? %) 1 :else 0) r)) rows) :cells rows :legend ["未穿过" "穿过" "全局最高"]})))

   (lab 32 "图 6.1 的一步双威胁" "复原图上的平面. 从左到右编号 1 至 4, 从上到下编号 1 至 4. 试着在左下角落子." [["列" 1 4 1 1] ["行" 1 4 1 4]]
     (fn [[x y]]
       (let [used #{[4 1] [2 3] [3 4] [4 4]} p [x y] board (conj used p) legal (not (used p))
             lines (concat (for [i (range 1 5)] (mapv #(vector i %) (range 1 5)))
                           (for [i (range 1 5)] (mapv #(vector % i) (range 1 5)))
                           [(mapv #(vector % %) (range 1 5)) (mapv #(vector % (- 5 %)) (range 1 5))])
             wins (set (keep #(let [empty (remove board %)] (when (= 1 (count empty)) (first empty))) lines))]
         {:metrics [["落子" (cond (not legal) "已有棋子" (> (count wins) 1) "双威胁" :else "未形成双威胁")] ["下一步获胜点" (count wins)]]
          :steps [["先验合法性" (str "选择 (" x "," y "), " (if legal "空格可以落子." "已被占用, 盘面保持原样."))]
                  ["检查三连" (str "空位为 " (if (seq wins) (pr-str (sort wins)) "无") ". 两个不同胜点使对方一手无法同时防守, 前提是对方没有立即获胜的着法.")]]
          :grid (mapv (fn [j] (mapv (fn [i] (let [q [i j]] (cond (used q) 1 (= p q) 2 (wins q) 3 :else 0))) (range 1 5))) (range 1 5))
          :legend ["空位" "原有" "新落子" "下一手胜点"]})))

   (scenario 34 "哪条规则先执行" "分别检验直接获胜, 防守和启发式进攻的优先级." "当前局面"
     [["双方都差一步" "先检查自己的合法必胜点." "自己立即连四便可结束, 无须先挡对方." "必须是真正能当场获胜的空格."]
      ["自己能造叉, 对方下一步可赢" "先挡对方的直接胜点." "单纯造叉没有时间兑现." "若对手已有两处独立胜点, 只挡一处也无济于事."]
      ["双方都没有立即胜点" "考察迫使对手应答的走法, 再演算应答后的盘面." "一次被迫防守也可能给对手造出三连." "占据热门格只能作为启发, 不能保证取胜."]])

   (lab 35 "自我对弈十局后选哪个版本" "比较 Samuel 的参数试探. 假定每局独立且无平局, 仅在新版赢得过半时采用." [["新版真实胜率" 20 80 1 55 "%"] ["对局数" 2 100 2 10]]
     (fn [[p n]]
       (let [q (/ p 100) k (quot n 2) mass #(binom n q %) win (sum (map mass (range (inc k) (inc n)))) tie (mass k)]
         {:metrics [["新版获选" (pct win)] ["打平" (pct tie)] ["旧版胜出" (pct (max 0 (- 1 win tie)))]]
          :steps [["选择阈值" (str "新版至少要赢 " (inc k) " 局.")]
                  ["求和" (str "对胜局数大于 " k " 的二项概率求和, 得 " (pct win) ". 短赛胜出仍可能是偶然.")]
                  ["继续试探" "同一参数方向不再提高表现时再改另一参数, 可能停在局部最优."]]
          :bars [["新胜" win] ["平" tie] ["旧胜" (max 0 (- 1 win tie))]] :axes ["系列赛" "概率"]})))])
