(ns learner.optimizers
  "Section experiments for sampling, gradient descent, smoothing and feed-forward networks."
  (:require [learner.lab :refer [lab fmt linspace points sq sum avg pct]]
            [learner.optengine :as t]
            [learner.neurons :as nn]
            [clojure.string :as str]))

(defn- vecstr [v] (str "[" (str/join " " (map fmt v)) "]"))
(defn- rows [metrics steps header rs]
  {:metrics metrics :steps steps :table (into [header] rs)})
(defn- bars [metrics steps axes legend data]
  {:metrics metrics :steps steps :axes axes :legend legend :bars (vec data)})
(defn- plot [metrics steps axes & lines]
  {:metrics metrics :steps steps :axes axes :lines (vec lines)})
(defn- series [xs] (mapv vector (range (count xs)) xs))
(defn- zip-bars [a b] (mapv #(vector (str %1) %2 %3) (range) a b))
(def ^:private seed ["随机种子" 0 99 1 42])
(def ^:private rate ["学习率 α" 0.001 0.015 0.001 0.01])
(def ^:private mu ["保留比例 μ" 0.0 0.95 0.05 0.90])
(def ^:private beta ["平方衰减率 β" 0.0 0.99 0.01 0.90])
(def ^:private alphas {:naked 0.001 :lonely 0.001 :momentum 0.001 :rms 0.01 :adam 0.001})
(def ^:private batch ["批大小" 1 6 1 4])
(def ^:private reps ["修正次数" 0 15000 250 15000])
(defn- plane-loss [p] (t/l2 t/plane t/plane-xs t/plane-ys p))
(defn- fit
  "Run the real optimizer, keeping evenly spaced diagnostics instead of every intermediate."
  [kind revs size rng opts]
  (let [states (t/trajectory kind opts [[0.0 0.0] 0.0]
                             (t/sampling-obj t/plane-gradient t/plane-xs t/plane-ys size rng))
        step (max 1 (quot revs 75))]
    (vec (filter (fn [[i _]] (or (= i revs) (zero? (mod i step)))) (take (inc revs) states)))))
(defn- fit-view [kind n size rng opts method note]
  (let [trace (fit kind n size rng opts)
        [[u v] b :as theta] (second (peek trace))
        mask (fn [f] (mapv (fn [[i p]] [i (f p)]) trace))]
    (plot [["权重 u" u] ["权重 v" v] ["截距 b" b] ["全量平方和" (plane-loss theta)]]
          [[method (str "从 [[0 0] 0] 出发, 以种子 " rng " 有放回抽取每批 " size " 对, 共访问 " (* n size) " 个样本.")]
           ["用全部 6 点检查" (str "ŷ = " (fmt u) " x₁ + " (fmt v) " x₂ + " (fmt b) ". " note)]]
          ["修正次数" "参数值"] ["u" (mask ffirst)] ["v" (mask (comp second first))] ["b" (mask second)])))
(def ^:private apple-matrix
  [[5.0 1.0 2.1] [2.8 3.3 7.4] [4.2 6.7 8.2] [2.3 3.4 5.1]
   [7.4 8.0 9.1] [1.7 3.0 2.7] [8.1 9.3 5.4]])
(def ^:private samples
  {:sections [[1 "重复遍历的代价"] [7 "苹果摊上的抽样"] [13 "成对抽取输入和标签"] [19 "生成随机下标"]
              [25 "允许重复的 trefs"] [31 "把批次放进目标函数"] [37 "随机拟合直线与平面"]]
   :models
   [(lab 4 "全量读取要做多少次" "用 10 的指数指定数据规模. 计数只包含参与损失的样本."
      [["数据量指数" 1 9 1 6] ["修正次数" 100 10000 100 1000]]
      (fn [[e n]] (let [size (Math/pow 10 e)]
        (plot [["数据量" size] ["累计访问" (* n size)]]
              [["每次遍历" "平方损失需要让每个输入对应一个预测值."] ["重复" (str "n × revs = " (fmt (* size n)) ". 梯度计算还有额外开销.")]]
              ["修正次数" "累计访问"] ["全部" [[0 0] [n (* n size)]]]))))
    (lab 10 "咬过的苹果不能卖了" "假设 1000 只苹果里有一部分不合格, 从中不放回抽查. 数量为演示设定."
      [["不合格只数" 0 100 1 20] ["抽查只数" 1 150 1 20]]
      (fn [[bad k]] (let [p #(reduce * 1.0 (for [i (range %)] (- 1.0 (/ bad (- 1000.0 i)))))]
        (plot [["可售剩余数量上限" (- 1000 k)] ["未发现坏果" (pct (p k))] ["发现至少一只" (pct (- 1 (p k)))]]
              [["每次只从剩余苹果选" (str "第一次没选到坏果的概率是 " (pct (p 1)) ".")]
               ["连乘" "若此前未抽到坏果, 分母每次减 1. 实际训练抽下标时则允许重复."]]
              ["抽查只数" "漏检概率"] ["曲线" (points (range 1 151) p)] ["当前" [[k (p k)]]]))))
    (lab 12 "批大小与估计波动" "假设坏果率 20%, 每次独立有放回抽查. 比较 32 批估计."
      [["每批只数" 2 100 2 10] seed]
      (fn [[n s]] (let [r (java.util.Random. s)
                         rates (mapv (fn [_] (/ (count (filter #(< % 200) (t/samples 1000 n r))) (double n))) (range 32))]
        (plot [["样本均值" (pct (avg rates))] ["理论标准差" (pct (Math/sqrt (/ 0.16 n)))]]
              [["用下标定义坏果" "把 0 到 199 视为坏果, 分批计算比例."] ["增加批大小" "独立抽样的比例标准差为 √(p(1−p)/n), 批大小翻四倍才减半."]]
              ["批次" "坏果比例"] ["各批" (series rates)] ["实际比例" [[0 0.2] [31 0.2]]]))))
    (lab 14 "从 expectant 到目标函数" "固定前面四个点, 只让斜率和截距进入目标函数."
      [["斜率" -1.0 2.0 0.05 0.0] ["截距" -2.0 2.0 0.1 0.0]]
      (fn [[w b]] (let [yp (mapv #(t/line % [w b]) t/line-xs)]
        (bars [["平方和" (t/l2 t/line t/line-xs t/line-ys [w b])] ["样本数" 4]]
              [["先绑定数据" "xs 和 ys 固定, 剩下的自变量是 [w b]."] ["再代入" (str "得到预测值 " (vecstr yp) ", 对各点残差平方求和.")]]
              ["下标" "纵坐标"] ["数据" "预测"] (zip-bars t/line-ys yp)))))
    (lab 18 "让 x 和 y 使用同一张索引表" "故意令标签下标循环偏移, 观察在固定直线 y=x 上的失配."
      [["标签错位" 0 3 1 0] seed]
      (fn [[off s]] (let [ids (t/samples 4 4 s) xs (t/trefs t/line-xs ids)
                          j (mapv #(mod (+ % off) 4) ids) ys (t/trefs t/line-ys j)]
        (rows [["当前平方和" (t/l2 t/line xs ys [1 0])]
               ["正确配对" (t/l2 t/line xs (t/trefs t/line-ys ids) [1 0])]]
              [["按输入取下标" (vecstr ids)] ["成对取样" (str "标签用了 " (vecstr j) ". 偏移会改变学习目标.")]]
              ["i" "xᵢ" "j" "yⱼ"] (mapv vector ids xs j ys)))))
    (lab 21 "运行 samples 20 3" "同一随机种子重现同一次调用. 调整种子可以看到其他合法样本."
      [["数据长度 n" 12 45 1 20] ["数量 s" 2 12 1 3] seed]
      (fn [[n size s]] (let [ids (t/samples n size s)]
        (bars [["上界" (dec n)] ["不同下标" (count (distinct ids))] ["抽取数" size]]
              [["随机整数" (str "每次在 [0," n ") 上均匀取一个整数.")] ["输出" (vecstr ids)]]
              ["返回位置" "下标"] ["样本"] (map-indexed #(vector (str %1) %2) ids)))))
    (lab 24 "sampled 的尾递归累加器" "移动执行步数, 比较随机数产生顺序与列表存放顺序."
      [["执行步数" 1 7 1 3] seed]
      (fn [[n s]] (let [ids (reverse (t/samples 20 7 s))
                       hist (reductions conj () (take n ids))]
        (rows [["还要取" (- 7 n)] ["已累积" n]]
              [["不动的参数" "n 固定为 20, 待抽次数从 7 递减至 0."] ["头部插入" "cons 会把最近的数放在最前面, 不改变抽样分布."]]
              ["剩余" "本次抽取" "a"] (mapv vector (range 7 -1 -1) (cons "—" ids) (map vecstr hist))))))
    (lab 26 "一批下标有重复的概率" "用碰撞概率说明批大小等于样本数时仍可能漏掉某些样本."
      [["总数" 10 100 1 20] ["批大小" 1 10 1 3]]
      (fn [[n k]] (let [rep #(- 1.0 (reduce * 1.0 (map (fn [i] (- 1.0 (/ i (double n)))) (range %))))]
        (plot [["批内有重复" (pct (rep k))] ["两批按序全同" (Math/pow (/ 1.0 n) k)]]
              [["批内" "第 i 个已出现过的下标排除后, 下一次不重复的概率为 (n−i)/n. 连乘后取补集."]
               ["批间" "要按顺序复现指定的 k 个下标, 概率是 n⁻ᵏ."]]
              ["批大小" "重复概率"] ["至少一次碰撞" (points (range 1 (inc n)) rep)] ["当前" [[k (rep k)]]]))))
    (lab 29 "取出第 6, 0, 3, 1 个元素" "下标从 0 开始. 两个滑块可以指向同一个元素."
      [["下标一" 0 6 1 6] ["下标二" 0 6 1 0] ["下标三" 0 6 1 3] ["下标四" 0 6 1 1]]
      (fn [ids] (let [v (mapv first apple-matrix) result (t/trefs v ids)]
        (bars [["输入长度" 7] ["输出长度" 4] ["不同位置" (count (set ids))]]
              [["输入" (vecstr v)] ["trefs" (str (vecstr ids) " → " (vecstr result))]]
              ["原下标" "值"] ["抽出"] (mapv #(vector (str %1) %2) ids result)))))
    (lab 30 "取出整行, 保持内层形状" "沿第一轴切片, 每次带走整行的三个数."
      [["第一个下标" 0 6 1 6] ["最后一个下标" 0 6 1 1]]
      (fn [[i j]] (let [ids [i 0 3 j] result (t/trefs apple-matrix ids)]
        (rows [["输入形状" "[7 3]"] ["输出形状" "[4 3]"] ["秩" 2]]
              [["查行" (str "输入矩阵的第 " i " 行是 " (vecstr (first result)) ".")]
               ["堆叠" "只改变首轴长度, 内层结构与顺序不变."]]
              ["原下标" "第一列" "第二列" "第三列"] (mapv #(into [%1] %2) ids result)))))
    (lab 36 "同一组参数多次调用 sampling-obj" "固定斜率 1 和截距 0. 每次进入闭包都重新抽一批, 图中用每点平均值方便比较."
      [["批大小" 1 4 1 4] seed]
      (fn [[k s]] (let [obj (t/sampling-obj (fn [x y] #(t/l2 t/line x y %)) t/line-xs t/line-ys k s)
                        ls (vec (repeatedly 32 #(/ (obj [1 0]) k))) full (/ (t/l2 t/line t/line-xs t/line-ys [1 0]) 4)]
        (plot [["批均值的平均" (avg ls)] ["全量均方" full]]
              [["闭包保留数据和随机流" (str "第 0 批原始平方和为 " (fmt (* k (first ls))) ".")]
               ["同值参数, 不同样本" "单批均方是总体均方的无偏估计, 单批平方和的期望则随 k 增长."]]
              ["调用" "均方"] ["批" (series ls)] ["全量" [[0 full] [31 full]]]))))
    (lab 38 "一千次随机梯度修正" "每批独立取点. 参数轨迹使用批内平方和的梯度, 最后用全量检查."
      [["次数" 0 2000 10 1000] rate ["批大小" 1 4 1 4] seed]
      (fn [[n a k s]] (let [h (vec (take (inc n) (t/trajectory :naked {:alpha a} [0.0 0.0] (t/sampling-obj t/line-gradient t/line-xs t/line-ys k s))))
                            [w b :as theta] (second (peek h))
                            snaps (filter #(or (= (first %) n) (zero? (mod (first %) (max 1 (quot n 100))))) h)]
        (plot [["斜率" w] ["截距" b] ["全量平方和" (t/l2 t/line t/line-xs t/line-ys theta)] ["访问次数" (* k n)]]
              [["逐批累加" "令误差 e=wx+b−y. 两个导数为 2Σex 和 2Σe."] ["同时更新" "两者都用同一步的参数计算. 有放回取 4 点不保证恰好遍历 4 点."]]
              ["修正次数" "参数"] ["斜率" (mapv (fn [[i [m _]]] [i m]) snaps)] ["截距" (mapv (fn [[i [_ c]]] [i c]) snaps)]))))
    (lab 42 "从直线换到六点平面" "书中的 15000 次训练, α=0.001. 调整种子看拟合末位波动."
      [reps batch seed]
      (fn [[n k s]] (fit-view :naked n k s {:alpha 0.001} "重抽一批" "两个坐标权重和一个截距一起更新.")))]})

(def ^:private scalar-p ["参数 p" -5.0 5.0 0.1 2.0])
(def ^:private scalar-g ["梯度 g" -6.0 6.0 0.1 3.0])
(def ^:private eta ["学习率 α" 0.01 0.50 0.01 0.1])
(defn- state-size [p] (if (number? p) 1 (sum (map state-size p))))
(defn- quadratic [k p] (* 0.5 k p p))
(defn- gd-trace [kind a m n]
  (t/scalar-trace kind {:alpha a :mu m} 4.0 n #(* 2.0 %)))
(defn- pair-view [state]
  (mapv (fn [i p] [(str "参数 " i) (pr-str p)]) (range) state))
(def ^:private representations
  {:sections [[1 "更新依赖哪些信息"] [7 "从配对更新到包装参数"] [13 "可逆的伴随表示"]
              [19 "用三个函数构造训练器"] [26 "裸参数与伴随参数"] [32 "把 map 提升到公共层"] [39 "比较最终的两种实现"]]
   :models
   [(lab 6 "保存历史需要多少空间" "把权重和偏置看成两组参数. 估算每个标量旁保存独立状态的成本, 不计容器."
      [["权重数量" 10 10000 10 1000] ["偏置数量" 1 100 1 10] ["每项附加状态" 0 2 1 1]]
      (fn [[w b n]] (let [p (+ w b)]
        (bars [["原标量数" p] ["附加标量数" (* p n)] ["合计" (* 8 p (inc n)) "字节"]]
              [["一一对应" "每个参数都有自己的历史, 向量参数的每个分量也各有一份."] ["按双精度计" (str "8 × " p " × " (inc n) " 字节.")]]
              ["参数组" "标量数"] ["参数" "伴随状态"] [["权重" w (* n w)] ["偏置" b (* n b)]]))))
    (lab 8 "让参数和梯度逐对相遇" "取直线例的完整梯度, 检查 map 是按位置配对还是任意组合."
      [["斜率" -1.0 2.0 0.1 0.0] ["截距" -1.0 2.0 0.1 0.0] rate]
      (fn [[w b a]] (let [p [w b] gs ((t/line-gradient t/line-xs t/line-ys) p)
                         p1 (mapv (partial t/naked-u a) p gs)]
        (rows [["旧平方和" (t/l2 t/line t/line-xs t/line-ys p)] ["新平方和" (t/l2 t/line t/line-xs t/line-ys p1)]]
              [["求一次梯度" (vecstr gs)] ["成对迭代" (str "各自应用 p−αg, 得到 " (vecstr p1) ".")]]
              ["坐标" "p" "g" "p′"] (mapv vector ["w" "b"] p gs p1)))))
    (lab 12 "向量参数只包一次" "给平面加一个权重向量和一个偏置, 查看 lonely-i 在哪个层次包裹."
      [["u" -3 7 1 4] ["v" -3 7 1 2] ["b" 0 10 1 6]]
      (fn [[u v b]] (let [theta [[u v] b] state (mapv t/lonely-i theta)]
        (rows [["外层数量" (count state)] ["标量数量" (state-size state)]]
              [["表示" (str (pr-str theta) " → " (pr-str state))] ["数清层次" "u 和 v 组成同一参数, 包裹发生在整个权重向量外面."]]
              ["位置" "伴随参数"] (pair-view state)))))
    (lab 14 "inflate 和 deflate 的往返" "同一个向量在三种表示中占用的空间不同, 解包后的参数应该一致."
      [["向量长度" 1 6 1 3] ["起始值" -5 5 1 1]]
      (fn [[n x]] (let [p (vec (range x (+ x n)))
                       recs (for [kind [:lonely :momentum :adam] :let [[inf d] (t/rules kind {}) state (inf p)]]
                              [(name kind) (state-size state) (vecstr (d state))])]
        (rows [["输入分量" n] ["检验种数" (count recs)] ["一致" (if (every? #(= (vecstr p) (last %)) recs) "是" "否")]]
              [["组装" (str "原参数 " (vecstr p) ", 附加 0 到 2 个等形张量.")] ["拆出" "只取状态中的参数部分. 伴随值不会成为模型输入."]]
              ["表示" "标量总数" "还原参数"] recs))))
    (lab 18 "孤单参数的一次更新" "尝试正负梯度, 看包装结构在新旧状态中如何保持一致."
      [scalar-p scalar-g eta]
      (fn [[p g a]] (let [P (t/lonely-i p) Q (t/lonely-u a P g)]
        (rows [["参数增量" (* (- a) g)] ["还原值" (t/lonely-d Q)]]
              [["解包" (str "从 " (vecstr P) " 中取出 " (fmt p) ".")] ["重包" (str "更新后得到 " (vecstr Q) ", 可继续迭代.")]]
              ["调用" "返回"] [["inflate" (vecstr P)] ["update" (vecstr Q)] ["deflate" (fmt (first Q))]]))))
    (lab 22 "检查中间状态的类型" "用示例目标 p² 检验三个函数组合. 每步的梯度只读取解包值."
      [scalar-p eta ["次数" 1 8 1 4]]
      (fn [[p a n]] (let [trace (vec (take (inc n) (iterate #(t/lonely-u a % (* 2 (first %))) [p])))
                         p1 (first ((t/lonely-gradient-descent a) (fn [[x]] [(* 2 x)]) [p] n))]
        (rows [["最终参数" p1] ["终点损失" (sq p1)] ["逐步复核差" (abs (- p1 (first (peek trace))))]]
              [["I 和 D" "先 inflate, 每次求导前 deflate."] ["U 和 R" "用梯度更新仍保持单元素向量, 整个迭代完毕再拆出标量."]]
              ["步" "状态" "求导所得"] (mapv #(vector %1 (vecstr %2) (* 2 (first %2))) (range) trace)))))
    (lab 25 "把孤单更新器传给 try-plane" "以原书的批大小 4 和 α=0.001 重新训练."
      [reps seed] (fn [[n s]] (fit-view :lonely n 4 s {:alpha 0.001} "只改变内部表示" "包装并未增加可训练的权重.")))
    (lab 29 "误取下标会丢失哪些分量" "在裸向量与单元素包装之间切换, 观察 first 的含义."
      [["向量长度" 2 7 1 3] ["加一层包装" 0 1 1 0]]
      (fn [[n flag]] (let [p (vec (range 1 (inc n))) [inf d] (t/rules (if (zero? flag) :naked :lonely) {}) v (inf p)]
        (rows [["原分量数" n] ["first 保留" (state-size (first v))] ["正确解包保留" (state-size (d v))]]
              [["构造" (pr-str v)] ["判断结构" "裸参数已经是可用值, 再取 first 读到的是第一个坐标."]]
              ["步骤" "表达式的值"] [["状态" (pr-str v)] ["first" (pr-str (first v))] ["deflate" (pr-str (d v))]]))))
    (lab 31 "剥掉包装还能走同一条路吗" "共用一条随机序列. 对比每一步两个训练器得到的参数."
      [["步数" 1 150 1 50] seed]
      (fn [[n s]] (let [run (fn [kind] (mapv second (take (inc n) (t/trajectory kind {:alpha 0.01} [0.0 0.0]
                                    (t/sampling-obj t/line-gradient t/line-xs t/line-ys 4 s)))))
                         a (run :naked) b (run :lonely) errors (mapv #(apply max (map (comp abs -) %1 %2)) a b)]
        (plot [["终点斜率" (first (peek a))] ["最大差" (apply max errors)]]
              [["固定条件" "初始化、批次、步长和次数完全相同."] ["逐步核查" "斜率线重合时再看两参数最大绝对差, 避免只凭终点判断."]]
              ["修正次数" "值"] ["裸斜率" (series (map first a))] ["包装斜率" (series (map first b))] ["参数差" (series errors)]))))
    (lab 38 "挪动 map 的位置" "用不同长度的参数表, 同时执行两种写法."
      [["参数个数" 1 8 1 4] eta]
      (fn [[n a]] (let [p (vec (range 1 (inc n))) g (mapv #(* 2 %) p)
                         whole (fn [ps gs] (mapv (fn [[q] d] [(- q (* a d))]) ps gs))
                         P (mapv t/lonely-i p) one (partial t/lonely-u a)
                         x (whole P g) y (mapv one P g)]
        (rows [["函数应用" n] ["结果相等" (if (= x y) "是" "否")]]
              [["参数表层" "旧的 update 接收整张表, 内部调用 mapv."] ["单个参数层" "新的 update 处理一对状态和梯度, mapv 只在训练器里出现."]]
              ["p" "g" "内部 map" "外部 map"] (mapv vector p g (map first x) (map first y))))))
    (lab 43 "同一个训练器工厂, 两种参数协议" "切换 0 裸参数或 1 孤单包装, 观察拟合结果和每点残差."
      [["表示选择" 0 1 1 0] ["步数" 0 1000 25 250] seed]
      (fn [[kind n s]] (let [trainer (t/optimizer (if (zero? kind) :naked :lonely) {:alpha 0.001})
                             [[u v] b :as p] (t/try-plane trainer n 4 s)
                             yp (mapv #(t/plane % p) t/plane-xs)]
        (bars [["u" u] ["v" v] ["b" b] ["平方和" (plane-loss p)]]
              [["选择协议" (if (zero? kind) "identity 保持原参数." "vector 包装, first 拆出.")]
               ["检查拟合" (str "逐点残差 " (vecstr (map - yp t/plane-ys)) ".")]]
              ["样本" "输出"] ["实际" "模型"] (zip-bars t/plane-ys yp)))))]})

(def ^:private runners [8.0 4.0 2.0 1.0])
(def ^:private relay ["交接比例" 0.0 1.0 0.05 0.5])
(def ^:private momentum
  {:sections [[1 "四棒接力的总耗时"] [7 "上一棒留下多少速度"] [13 "坡度和步长"] [19 "把上次速度加回来"]
              [25 "为参数保留速度"] [30 "动量更新和拟合平面"]]
   :models
   [(lab 6 "谁用掉了最多的时间" "给四人设定一组示意速度, 每人跑 100 米. 改变最后一棒的速度."
      [["末棒速度" 1.0 8.0 0.25 1.0 "m/s"]]
      (fn [[v]] (let [times (mapv #(/ 100.0 %) (assoc runners 3 v))]
        (bars [["全程耗时" (sum times) "秒"] ["末棒占比" (pct (/ (peek times) (sum times)))]]
              [["分别计时" "距离相同, 用时与速度成反比."] ["合并" (str "四段用时为 " (vecstr times) " 秒.")]]
              ["队员" "秒"] ["耗时"] (mapv vector ["Chico" "Harpo" "Gummo" "Zeppo"] times)))))
    (lab 9 "沿接力棒传递" "模拟每个接棒者把前一棒速度的一部分加到自己的速度上."
      [relay]
      (fn [[q]] (let [vs (vec (reductions #(+ %2 (* q %1)) runners))
                      elapsed #(sum (map (fn [x] (/ 100 x)) %))]
        (bars [["新用时" (elapsed vs) "秒"] ["节省" (- (elapsed runners) (elapsed vs)) "秒"]]
              [["第二棒" (str "4 + " (fmt q) " × 8 = " (fmt (vs 1)))]
               ["依次传递" "后面每棒继承的是刚更新的速度. 这是数学类比, 并非真实的速度转移."]]
              ["棒次下标" "速度"] ["自身" "接力后"] (zip-bars runners vs)))))
    (lab 11 "末棒还记得 Chico 吗" "逐项展开 Zeppo 的速度, 看间隔三棒后首发的贡献."
      [relay]
      (fn [[q]] (let [terms (mapv #(* %1 (Math/pow q %2)) runners [3 2 1 0])]
        (bars [["首棒贡献" (first terms)] ["末棒总速" (sum terms)]]
              [["展开" "v₄ = 1 + q × 2 + q² × 4 + q³ × 8."] ["追溯" (str "首棒速度保留 " (pct (Math/pow q 3)) ".")]]
              ["来源" "传到末棒的速度"] ["贡献"] (mapv vector ["Chico" "Harpo" "Gummo" "Zeppo"] terms)))))
    (lab 17 "把切点挪向谷底" "用 L(p)=p² 观察梯度怎样随参数变化."
      [scalar-p eta]
      (fn [[p a]] (let [g (* 2 p) xs (linspace -5 5 81)]
        (plot [["切线斜率" g] ["速度" (* (- a) g)] ["新位置" (t/adjust a p g)]]
              [["求导" "L′(p) = 2p."] ["局部近似" (str "在 p 附近, L(x) ≈ " (fmt (sq p)) " + " (fmt g) " (x−p).")]]
              ["参数" "损失"] ["平方损失" (points xs sq)] ["切线" (points [(- p 1.5) (+ p 1.5)] #(+ (sq p) (* g (- % p))))]
              ["切点" [[p (sq p)]]]))))
    (lab 20 "速度是有符号的位移" "独立给定梯度, 先预测 p 会向哪边移动."
      [scalar-p scalar-g eta]
      (fn [[p g a]] (let [p1 (t/naked-u a p g)]
        (plot [["位移" (- p1 p)] ["更新后" p1]]
              [["梯度方向" (str "将斜率乘以 −α 得 " (fmt (- p1 p)) ".")]
               ["比较" (if (zero? g) "水平, 位置不变." (if (> g 0) "正斜率, 参数减小." "负斜率, 参数增大."))]]
              ["梯度" "位移"] ["−αg" (points [-6 6] #(* (- a) %))] ["此步" [[g (- p1 p)]]]))))
    (lab 23 "惯性和新梯度相抵" "提高 μ, 找到梯度已经变号而参数仍沿旧方向移动的情形."
      [["旧速度" -2.0 2.0 0.1 0.5] scalar-g mu eta]
      (fn [[v g m a]] (let [[p1 dv] (t/velocity-u a m [2 v] g)]
        (bars [["新速度" dv] ["从 2 移到" p1]]
              [["保留" (str "μv = " (fmt (* m v)) ".")] ["叠加" (str "v′ = μv − αg = " (fmt dv) ". p′ = 2 + v′.")]]
              ["来源" "位移"] ["有向贡献"] [["旧速度" (* m v)] ["梯度" (* (- a) g)] ["合计" dv]]))))
    (lab 29 "同形的零速度" "为长度可变的权重向量初始化速度, 再进行一次更新并提取参数."
      [["向量长度" 1 8 1 3] scalar-g eta]
      (fn [[n g a]] (let [p (vec (range 1 (inc n))) old (t/velocity-i p)
                          gs (mapv #(* g %) p) [p1 v1 :as new] (t/velocity-u a 0.9 old gs)]
        (rows [["速度长度" (count v1)] ["取出参数" (vecstr (t/velocity-d new))]]
              [["扩充" (str "初速度 " (vecstr (second old)) ".")] ["更新" "演示用梯度 gᵢ = g × pᵢ. 初速度为零, 第一步与普通更新相同."]]
              ["p" "v" "梯度" "v′" "p′"] (mapv vector p (second old) gs v1 p1)))))
    (lab 31 "越过最低点以后" "同从 2 开始最小化 p². 比较动量与普通更新, 观察过冲是否消退."
      [mu eta ["步数" 2 100 1 30]]
      (fn [[m a n]] (let [traj #(t/scalar-trace % {:alpha a :mu m} 2.0 n (fn [x] (* 2 x)))
                          u (traj :naked) v (traj :momentum)]
        (plot [["普通损失" (sq (peek u))] ["动量损失" (sq (peek v))] ["动量最小位置" (apply min v)]]
              [["递推" "每轮先用当前 p 求 2p, 再用新速度更新 p."] ["对照" "μ 归零时两条曲线重合. μ 偏大时可能左右震荡."]]
              ["步数" "位置"] ["普通" (series u)] ["动量" (series v)]))))
    (lab 32 "动量拟合六点平面" "保持 α=0.001, 每批四个点. 把 μ 降到零查看同样步数的区别."
      [["修正次数" 0 8000 100 5000] mu seed]
      (fn [[n m s]] (fit-view :momentum n 4 s {:alpha 0.001 :mu m} "累积位移" "对两个权重及偏置各自保留速度.")))]})

(def ^:private signal [50.3 22.7 4.3 2.7 1.8 2.2 0.6])
(def ^:private decay ["衰减率 d" 0.0 1.0 0.01 0.9])
(def ^:private signals [[1.0 1.1 3.0] [13.4 18.2 41.4] [1.1 0.3 67.3]])
(def ^:private initial [0.8 3.1 2.2])
(defn- ema [d a xs] (vec (reductions (partial t/smooth d) a xs)))
(def ^:private smoothing
  {:sections [[1 "按比例混合两个数"] [5 "递推与核算"] [10 "展开指数权重"] [14 "向量也能平滑"]]
   :models
   [(lab 3 "旧值和新值各占多少" "从 0 出发, 看第一条观测 50.3 能留下多少."
      [decay ["旧值" 0.0 60.0 0.5 0.0] ["新值" 0.0 60.0 0.1 50.3]]
      (fn [[d a g]] (let [r (t/smooth d a g)]
        (bars [["旧权重" (pct d)] ["新权重" (pct (- 1 d))] ["平滑值" r]]
              [["分配" "两份权重相加为 1."] ["相加" (str (fmt (* d a)) " + " (fmt (* (- 1 d) g)) " = " (fmt r))]]
              ["组成" "数值"] ["值"] [["旧" (* d a)] ["新" (* (- 1 d) g)] ["结果" r]]))))
    (lab 5 "第二步用哪个旧值" "切换步数, 观察递推时传入上一步的输出."
      [["步数" 1 7 1 2] decay]
      (fn [[n d]] (let [xs (take n signal) ys (ema d 0 xs)]
        (rows [["前值" (ys (dec n))] ["本次观测" (last xs)] ["结果" (peek ys)]]
              [["首步" (str "初值 0, 得到 " (fmt (ys 1)) ".")] ["连续平滑" "每行的输出进入下一行的前值栏."]]
              ["次序" "前值" "观测" "平滑"] (mapv vector (range 1 8) ys xs (rest ys))))))
    (lab 7 "复核逐项计算" "对照书中的七个结果. 改变保留位数, 看逐步四舍五入能否解释偏差."
      [["每步小数位" 0 6 1 2]]
      (fn [[e]] (let [k (Math/pow 10 e) ref [5.03 6.8 6.55 6.16 6.07 5.64 5.14]
                      ys (rest (reductions #(/ (Math/round (* k (t/smooth 0.9 %1 %2))) k) 0 signal))
                      zs (rest (ema 0.9 0 signal))]
        (rows [["连续计算末值" (last zs)] ["逐次取整末值" (last ys)]]
              [["固定 d=0.9" "每步都用上一次的结果. 连续计算只在显示时截短."] ["检查第五步" "用书中前值 6.16 代入 0.9 × 6.16 + 0.1 × 1.8 得 5.724, 与列出的 6.07 有差异."]]
              ["观测" "书中" "逐步取整" "连续计算"] (mapv vector signal ref ys zs)))))
    (lab 9 "平滑还是滞后" "将同一组观测分别送入两个不同衰减率的滤波器."
      [decay ["对照 d" 0.0 1.0 0.01 0.5]]
      (fn [[a b]] (let [u (ema a 0 signal) v (ema b 0 signal)]
        (plot [["末值" (peek u)] ["对照末值" (peek v)]]
              [["共同起点" "第 0 步的 0 是初始状态."] ["极端值" "d=1 保留初值, d=0 完全跟随当前观测."]]
              ["观测次序" "数值"] ["输入" (mapv vector (range 1 8) signal)] ["平滑" (series u)] ["对照" (series v)]))))
    (lab 11 "50.3 的记忆曲线" "调整 d, 看第一个样本对后面各步的贡献."
      [decay ["观察时刻" 1 40 1 7]]
      (fn [[d n]] (let [weight #(* (- 1 d) (Math/pow d (dec %))) f #(* 50.3 (weight %))]
        (plot [["保留权重" (pct (weight n))] ["首项贡献" (f n)]]
              [["进入时" "首先乘 1−d."] ["进入后" (str "再经历 " (dec n) " 次乘 d, 贡献为 50.3 (1−d) dⁿ⁻¹.")]]
              ["时刻" "贡献"] ["首项" (points (range 1 41) f)] ["选定" [[n (f n)]]]))))
    (lab 12 "展开所有项" "旧记忆也占一份权重. 改变初值, 看它如何补全总和."
      [decay ["初始值" 0.0 50.0 0.5 0.0] ["观测数" 1 7 1 7]]
      (fn [[d a n]] (let [xs (into [a] (take n signal))
                          weights (into [(Math/pow d n)] (for [i (range 1 (inc n))] (* (- 1 d) (Math/pow d (- n i)))))
                          terms (mapv * weights xs)]
        (rows [["权重和" (sum weights)] ["加权和" (sum terms)] ["递推" (peek (ema d a (rest xs)))]]
              [["初始值" (str "还剩 " (pct (first weights)) ".")] ["逐项相乘" "贡献相加与递推结果相同."]]
              ["时刻" "原值" "权重" "贡献"] (mapv vector (range) xs weights terms)))))
    (lab 15 "三个坐标一起平滑" "用 [0.8 3.1 2.2] 与第一行观测做逐元素运算."
      [decay]
      (fn [[d]] (let [g (first signals) ys (t/smooth d initial g)]
        (bars [["观测" (vecstr g)] ["结果" (vecstr ys)]]
              [["逐元素" "每个坐标用相同的 d."] ["检查第一项" (str "0.8d + 1.0(1−d) = " (fmt (first ys)) ".")]]
              ["下标" "数值"] ["旧" "新" "平滑"] (mapv #(vector (str %1) %2 %3 %4) (range) initial g ys)))))
    (lab 17 "追踪向量的一个分量" "切换坐标, 比较输入的突变和平滑后的变化."
      [["坐标" 0 2 1 2] decay]
      (fn [[i d]] (let [ys (ema d initial signals) at #(nth % i)]
        (plot [["第二步" (vecstr (ys 2))] ["第三步" (vecstr (peek ys))]]
              [["分量独立" "各坐标都有自己的历史值."] ["最后一次更新" (str (fmt (at (ys 2))) " × d + " (fmt (at (peek signals))) " × (1−d).")]]
              ["时刻" "坐标值"] ["输入" (mapv vector [1 2 3] (map at signals))] ["平滑" (series (mapv at ys))]))))]})

(def ^:private adam-mu (assoc mu 4 0.85))
(def ^:private adam-rate (assoc rate 4 0.001))
(def ^:private old-r ["旧平方均值" 0.0 15.0 0.1 2.0])
(def ^:private fluctuations [4.0 3.0 -2.0 -3.0 -1.0 0.1 0.05 -0.05])
(defn adam-max-change
  "Zero states, no bias correction. Cauchy-Schwarz applied to v / sqrt(r) yields
   a geometric series with ratio mu^2 / beta. Its infinite sum bounds every step."
  [a m b]
  (assert (< (sq m) b))
  (/ (* a (- 1.0 m)) (Math/sqrt (* (- 1 b) (- 1 (/ (sq m) b))))))
(def ^:private adam
  {:sections [[1 "梯度变小时放大比例"] [8 "直接除以梯度的问题"] [14 "用平方记录历史"]
              [21 "平方根与分母保护"] [27 "RMSProp 的状态和更新"] [35 "同时积累一阶矩和二阶矩"]
              [42 "检验 Adam 的步数和学习率"]]
   :models
   [(lab 6 "把学习率分成两部分" "令正尺度 G 从 3 逐渐减小, 观察 α 固定时实际使用的系数."
      [eta ["尺度 G" 0.1 3.0 0.1 1.0]]
      (fn [[a g]] (let [f #(/ a %)]
        (plot [["放大系数 D" (/ 1.0 g)] ["有效学习率" (f g)]]
              [["先算 D" "选择 D=1/G 作为候选."] ["再相乘" "α̂ = αD. 这里只讨论正的尺度, 还没有选定如何从梯度构造 G."]]
              ["尺度" "有效学习率"] ["α/G" (points (linspace 0.1 3 71) f)] ["α" [[0.1 a] [3 a]]] ["选择" [[g (f g)]]]))))
    (lab 12 "直接把 G 取成 g" "把梯度从正数拖到负数, 检查位移方向."
      [scalar-g eta]
      (fn [[g a]]
        (rows [["梯度" g] ["普通位移" (* (- a) g)] ["直接相除" (if (zero? g) "未定义" (- a))]]
              [["约分" "g ≠ 0 时, −αg/g = −α."] ["丢失方向" "负梯度需要向右走. 直接约分让所有非零梯度都往左走."]]
              ["g" "普通" "直接相除" "除以绝对值"]
              (for [x [-2.0 0.0 2.0 g]] [x (* (- a) x) (if (zero? x) "未定义" (- a))
                                          (if (zero? x) "未定义" (* (- a) (Math/signum x)))]))))
    (lab 16 "让过去的梯度发言" "对一串正负交替的示意斜率做平滑. 提高 β 会延缓符号改变."
      [beta]
      (fn [[b]] (let [vs (ema b 0 fluctuations)]
        (plot [["最小历史值" (apply min vs)] ["末值" (peek vs)]]
              [["试取 S=g" "从零开始, 历史 r′=βr+(1−β)g."] ["观察过零" "正负梯度会抵消, 历史值可能比实际尺度小很多."]]
              ["步数" "数值"] ["梯度" (mapv vector (range 1 9) fluctuations)] ["有符号历史" (series vs)]))))
    (lab 19 "分母为负时变成上坡" "在 p² 上用带符号的历史值归一化. 跨过零点比较损失."
      [scalar-p ["历史 G" -3.0 3.0 0.1 -1.0] eta]
      (fn [[p g a]] (let [p1 (if (zero? g) p (- p (/ (* a 2 p) g))) r (max 1 (abs p) (abs p1))]
        (plot [["原损失" (sq p)] ["新损失" (if (zero? g) "未定义" (sq p1))]]
              [["代入" "p′ = p − 2αp/G."] ["检查" (cond (zero? g) "G=0 时无法更新, 图中保留原点位."
                                                     (neg? g) "非零 p 会远离 0." :else "方向正确, 但步幅过大仍可能越过谷底.")]]
              ["位置" "损失"] ["抛物线" (points (linspace (- r) r 61) sq)] ["更新" [[p (sq p)] [p1 (sq p1)]]]))))
    (lab 21 "平方后再累积" "比较直接平滑、平滑后平方、平方后平滑."
      [beta ["时刻" 1 8 1 5]]
      (fn [[b n]] (let [v (ema b 0 fluctuations) v2 (mapv sq v) r (ema b 0 (map sq fluctuations))]
        (plot [["均值" (v n)] ["均值的平方" (v2 n)] ["平方的均值" (r n)] ["差" (- (r n) (v2 n))]]
              [["逐项平方" "正负梯度都会给 r 增加非负的贡献."] ["次序" (str "第 " n " 步的新贡献是 " (fmt (* (- 1 b) (sq (fluctuations (dec n))))) ".")]]
              ["时刻" "数值"] ["均值" (series v)] ["均值²" (series v2)] ["平方均值" (series r)]))))
    (lab 23 "分母该取 r 还是 √r" "以连续多步恒定正梯度达到 r≈g² 的极限为例."
      [eta ["梯度大小" 0.05 2.0 0.05 0.2]]
      (fn [[a g]] (let [f #(/ (* a %) (sq %)) h #(/ (* a %) (Math/sqrt (sq %))) xs (linspace 0.05 2 81)]
        (plot [["除以平方" (f g)] ["除以平方根" (h g)]]
              [["取 r" "位移大小约为 α/g, 小梯度反而可能造成很大位移."] ["开方" "√r 恢复梯度的量纲. 这里忽略 ε."]]
              ["梯度大小" "位移大小"] ["除以 r" (points xs f)] ["除以 √r" (points xs h)] ["所选" [[g (f g)]]]))))
    (lab 26 "让分母安全地通过零" "从 0 到 10⁻⁷ 试探微小梯度. 数字用科学计数法显示."
      [["梯度倍数" 0 100 1 0 "×10⁻⁹"] ["ε 指数" -10 -6 1 -8]]
      (fn [[i e]] (let [eps (Math/pow 10 e) ratio #(/ (* % 1e-9) (+ (* % 1e-9) eps))]
        (plot [["g" (format "%.1e" (* i 1e-9))] ["ε" (format "%.1e" eps)] ["归一化结果" (ratio i)]]
              [["设 r=g²" "√r + ε 始终为正."] ["代入" (if (zero? i) "原式 0/0 无定义, 保护后得到 0." "当 g 和 ε 同阶时, 保护项影响明显.")]]
              ["梯度倍数" "g/(√r+ε)"] ["有 ε" (points (range 101) ratio)] ["所选" [[i (ratio i)]]]))))
    (lab 28 "展开一次 rms-u" "给参数 2 附上旧的平方均值, 再把梯度带入更新."
      [scalar-g old-r beta rate]
      (fn [[g r b a]] (let [[p1 r1] (t/rms-u a b [2.0 r] g) denom (+ t/epsilon (Math/sqrt r1))]
        (rows [["新 r" r1] ["有效学习率" (/ a denom)] ["新参数" p1]]
              [["先更新历史" "r′ = βr + (1−β)g²."] ["再更新参数" (str "p′ = 2 − αg/(√r′ + ε), 位移为 " (fmt (- p1 2)) ".")]]
              ["参数" "旧状态" "新状态"] [["p" 2 p1] ["r" r r1]]))))
    (lab 31 "两轴各有一个学习率" "用 L=x²+k y² 示范两个方向梯度相差很大时的首次修正."
      [["曲率倍数 k" 1 100 1 25] beta rate]
      (fn [[k b a]] (let [p [1.0 1.0] g [2.0 (* 2.0 k)] plain (t/naked-u a p g)
                          [rms r] (t/rms-u a b (t/rms-i p) g)]
        (bars [["梯度" (vecstr g)] ["r" (vecstr r)]]
              [["逐坐标" "梯度为 [2, 2k]. 每项有自己的平方均值."] ["首次修正" "两项初值都是 0 的历史, 归一化后的位移近似等大."]]
              ["坐标" "更新后"] ["普通" "RMSProp"] [["x" (first plain) (first rms)] ["y" (peek plain) (peek rms)]]))))
    (lab 33 "RMSProp 试拟合" "以 3000 步为起点, 改学习率和 β, 看全量误差."
      [["修正次数" 0 6000 100 3000] rate beta seed]
      (fn [[n a b s]] (fit-view :rms n 4 s {:alpha a :beta b} "按各自的均方根缩放" "批量为 4. 注意末段抽样造成的震荡.")))
    (lab 36 "Adam 的三元状态" "同一步更新两条历史, 让 v′ 决定方向, r′ 决定缩放."
      [scalar-g ["旧均值" -4.0 4.0 0.1 -0.5] old-r adam-mu beta]
      (fn [[g v r m b]] (let [[p v1 r1] (t/adam-u 0.001 m b [2.0 v r] g)]
        (rows [["一阶矩" v1] ["二阶矩" r1] ["位移" (- p 2)]]
              [["同时平滑" "v′ = μv + (1−μ)g, r′ = βr + (1−β)g²."] ["归一化" "p′ = 2 − 0.001 v′/(√r′ + ε), 按本章省略偏差校正."]]
              ["组成" "旧" "新"] [["参数" 2 p] ["一阶矩" v v1] ["二阶矩" r r1]]))))
    (lab 38 "两种 v 代表不同的量" "在同一串梯度上比较动量速度和 Adam 的一阶矩."
      [adam-mu eta]
      (fn [[m a]] (let [vs (ema m 0 fluctuations)
                        ds (mapv second (reductions (partial t/velocity-u a m) [0.0 0.0] fluctuations))]
        (plot [["最终速度" (peek ds)] ["最终一阶矩" (peek vs)] ["换算倍数" (/ (- a) (- 1 m))]]
              [["动量" "v 中累积 −αg, 单位是位移."] ["Adam" "v 中累积 (1−μ)g, 单位是梯度. 初值均为 0 时两者相差固定倍数."]]
              ["步数" "数值"] ["速度" (series ds)] ["一阶矩" (series vs)]))))
    (lab 40 "扩充与提取向量参数" "从零历史开始, 给向量的正负分量同样大的反向梯度."
      [scalar-g adam-mu beta]
      (fn [[g m b]] (let [p [1.0 -1.0 0.0] gs [g (- g) 0.0]
                          [p1 v r :as state] (t/adam-u 0.001 m b (t/adam-i p) gs)]
        (rows [["取出" (vecstr (t/adam-d state))] ["状态标量" (count (flatten state))]]
              [["扩充" "为三个坐标各加两项零历史."] ["提取" "只向目标函数提供第一项 p′."]]
              ["p" "g" "v′" "r′" "p′"] (mapv vector p gs v r p1)))))
    (lab 44 "复跑书中的 1500 步" "保留本章未做偏差校正的公式. 从图示的 α=0.001 切到 0.01 比较结果."
      [["修正次数" 0 5000 100 1500] adam-rate adam-mu beta seed]
      (fn [[n a m b s]] (fit-view :adam n 4 s {:alpha a :mu m :beta b} "Adam 从零开始" "图示参数和示例结果不能同时复现, 下一实验检查可达范围.")))
    (lab 45 "学习率允许走多远" "固定 μ=0.85, β=0.9. 对比图中给出的约 6.16 截距和从零出发的理论上限."
      [adam-rate ["步数" 0 8000 100 1500]]
      (fn [[a n]] (let [bound (adam-max-change a 0.85 0.9) lim (* n bound)]
        (plot [["单步绝对上限" bound] ["累计绝对上限" lim] ["6.16" (if (< lim 6.16) "不可达" "上界未排除")]]
              [["展开两项历史" "零初值时 v=(1−μ)Σ μʲgⱼ, r=(1−β)Σ βʲgⱼ². j 从当前向过去数."]
               ["柯西不等式" "用 βʲᐟ²gⱼ 与 (μ/√β)ʲ 配对. μ²<β 时, |v|/√r ≤ (1−μ)/√((1−β)(1−μ²/β))."]
               ["累加" "ε 只会缩短位移. 每步绝对值上界乘步数是任一参数的绝对值上界, 与抽样顺序无关."]]
              ["修正次数" "绝对值"] ["上界" [[0 0] [n lim]]] ["图中截距" [[0 6.16] [n 6.16]]]))))]})

(def ^:private cube [[[1.0 0.5] [3.1 2.2] [7.3 2.1]] [[2.9 3.5] [0.7 1.5] [2.5 6.4]]])
(def ^:private matrix-p [[3 4 5] [7 8 9]])
(def ^:private matrix-q [[8 1] [7 3] [5 4]])
(def ^:private matrix-r [[6 2] [4 9] [3 8]])
(def ^:private idx3 ["下标" 0 2 1 1])
(def ^:private q-slider ["q₀₀" 0 12 1 8])
(def ^:private r-slider ["r₁₁" 0 12 1 9])
(defn- yes [v] (if v "是" "否"))
(defn- dim [t] (str (nn/shape t)))
(def ^:private extension
  {:sections [[1 "在一个或两个张量上映射"] [7 "向下寻找标量"] [14 "把函数交给 ext1"]
              [19 "基础秩决定何时停止"] [25 "只展平内层矩阵"] [30 "比较两个秩"]
              [35 "ext2 的下降规则"] [40 "扩展算术与点积"] [45 "同一对输入的两种乘法"]]
   :models
   [(lab 4 "逐项调用 add1" "改变增量, 看传给 tmap 的函数如何作用于原向量."
      [["增量" -4 5 1 1]]
      (fn [[d]] (let [v [3 5 4] y (nn/tmap #(+ % d) v)]
        (bars [["输入" (str v)] ["输出" (str y)]]
              [["逐项" (str "f(x)=x+(" d ").")] ["收集" "把三个标量按原顺序装回向量."]]
              ["下标" "值"] ["输入" "输出"] (zip-bars v y)))))
    (lab 6 "等长向量同步下降" "把右边的向量循环移动, 检查配对次序."
      [["移位" 0 3 1 0]]
      (fn [[k]] (let [t [3 4 6 1] u (vec (take 4 (drop k (cycle [1 3 5 5])))) y (nn/tmap + t u)]
        (rows [["输出" (str y)] ["合计" (sum y)]]
              [["配对" (str "右向量变为 " u ".")] ["求和" "移位会改变每个位置的和, 所有位置的合计保持不变."]]
              ["位置" "左" "右" "相加"] (mapv vector (range) t u y)))))
    (lab 10 "递归开方到叶子" "给同一组平方数添加外层维度, 追踪标量开方的调用次数."
      [["外层数" 0 3 1 1] ["每层副本" 1 3 1 2]]
      (fn [[d n]] (let [x (nth (iterate #(vec (repeat n %)) [1 4 9 16]) d)
                         y (nn/sqrt x)]
        (rows [["形状" (dim y)] ["标量调用数" (count (flatten y))]]
              [["递归" "没有到标量就对每个子张量调用同一个扩展函数."] ["返回" "数值改变, 嵌套结构保留. 表中只列第一条路径."]]
              ["深度" "剩余形状" "类型"]
              (map-indexed #(vector %1 (dim %2) (if (number? %2) "开方" "映射")) (take (+ d 2) (iterate first x)))))))
    (lab 12 "同时递减 n 和张量秩" "用 [[[8] [9]] [[4] [7]]] 验证 of-rank?. 试着在标量之前或之后停止."
      [["目标 n" 0 5 1 3]]
      (fn [[n]] (let [t [[[8] [9]] [[4] [7]]] ts (take (inc (min n 3)) (iterate first t))]
        (rows [["命中" (yes (nn/of-rank? n t))] ["调用数" (count ts)]]
              [["剥去外层" "每次取第 0 个元素, 同时将 n 减 1."] ["停止" "n 恰好在到达标量时为零才成功."]]
              ["n" "当前对象" "标量"] (map-indexed #(vector (- n %1) (str %2) (yes (number? %2))) ts)))))
    (lab 17 "同一个 ext1 换两种函数" "逐行观察开方和清零. 两个函数都以标量为基础."
      [["矩阵编号" 0 1 1 0] ["缩放" 0.5 4.0 0.5 1.0]]
      (fn [[i s]] (let [xs (nn/mul s (cube i)) a (nn/sqrt xs) b (nn/zeroes xs)]
        (rows [["开方形状" (dim a)] ["清零形状" (dim b)]]
              [["基础秩 0" "两次都下降到单个数."] ["函数不同" "sqrt 读取叶子, zeroes 直接返回 0.0."]]
              ["输入行" "开方" "清零"] (mapv vector (map vecstr xs) (map vecstr a) (map vecstr b))))))
    (lab 24 "sum 在向量处停下" "对三维张量重复调用 sum, 看每次消去哪一维."
      [["调用次数" 1 3 1 1]]
      (fn [[n]] (let [ts (vec (take (inc n) (iterate nn/sum cube))) y (peek ts)]
        (rows [["结果形状" (dim y)] ["结果" (if (number? y) y (vecstr (flatten y)))]]
              [["基础秩 1" "每碰到一个向量就合并为标量."] ["读表" "每步的形状都少了末维. 结果按存储顺序列出."]]
              ["调用次数" "形状" "标量数"]
              (map-indexed #(vector %1 (dim %2) (reduce * (nn/shape %2))) ts)))))
    (lab 26 "矩阵按行展平" "在输出向量里选一个位置, 找回原行列."
      [["输出位置" 0 5 1 3]]
      (fn [[k]] (let [x (first cube) y (nn/flatten2 x)]
        (bars [["原行" (quot k 2)] ["原列" (mod k 2)] ["数值" (y k)]]
              [["拼接" (str "各行依次排成 " (vecstr y) ".")] ["反查" "每行宽 2, 位置除以 2 的商是行号, 余数是列号."]]
              ["展平位置" "数值"] ["其余" "选中"] (map-indexed #(if (= %1 k) [(str %1) 0 %2] [(str %1) %2 0]) y)))))
    (lab 28 "三维输入保留批次" "把两个矩阵交给扩展后的 flatten. 增加批次看内层如何合并."
      [["矩阵数" 1 5 1 2]]
      (fn [[n]] (let [x (vec (take n (cycle cube))) y (nn/flatten-inner x)]
        (rows [["输入" (dim x)] ["输出" (dim y)] ["每行长度" (count (first y))]]
              [["基础秩 2" "把每个 3×2 的矩阵单独展平."] ["核对" "最外层的样本数没有变化."]]
              ["矩阵编号" "展平后"] (mapv vector (range) (map vecstr y))))))
    (lab 32 "秩较大的一方" "同时抽取两个张量的第一个元素, 直到某一侧变成标量."
      [["左秩" 0 5 1 3] ["右秩" 0 5 1 2]]
      (fn [[m n]] (let [xs (iterate vector 1) a (nth xs m) b (nth xs n)]
        (rows [["左秩更大" (yes (nn/rank> a b))] ["下降次数" (min m n)]]
              [["同步" "同时下降不会改变两者的秩差."] ["判定" "只有右边先变成标量, 左边仍是向量时才返回真."]]
              ["步" "左" "右"] (for [k (range (inc (min m n)))] [k (str (nth xs (- m k))) (str (nth xs (- n k)))])))))
    (lab 34 "两个基础秩都满足了吗" "复核左边的三维张量和右边的 [5]."
      [["要求左秩" 0 4 1 3] ["要求右秩" 0 4 1 2]]
      (fn [[m n]] (let [a [[[8] [9]] [[2] [1]]] b [5] ok (nn/of-rank? m a)]
        (rows [["同时满足" (yes (nn/of-ranks? m a n b))] ["实际判断次数" (if ok 2 1)]]
              [["先看左边" (str "形状为 " (dim a) ".")] ["短路" "只有左边通过才需要检查右边."]]
              ["侧" "要求" "实际" "判断"] [["左" m (nn/rank a) (yes ok)] ["右" n (nn/rank b) (if ok (yes (= 1 n)) "跳过")]]))))
    (lab 39 "ext2 下一步下降到哪边" "切换输入组合, 检查同长、不同长、某侧先到基础秩等分支."
      [["例号" 0 5 1 3]]
      (fn [[i]] (let [[a b] ([[2 3] [2 [1 3]] [[2 4] 3] [[1 2] [3 4]] [matrix-p [2 4 3]] [[2 4 3] matrix-p]] i)
                      d (nn/descent 0 a 0 b) result (nn/mul a b)]
        (rows [["首次操作" ({:base "直接乘" :left "只降左" :right "只降右" :both "同时下降"} d)]
               ["输出形状" (dim result)]]
              [["先判基础秩" "标量停下, 另一方继续. 两边都是标量时执行乘法."]
               ["再判长度和秩" "外层同长则一起降, 否则降到秩更高的一边, 平秩时降右边."]]
              ["对象" "形状" "值"] [["左" (dim a) (str a)] ["右" (dim b) (str b)] ["积" (dim result) (str result)]]))))
    (lab 42 "从二元乘法得到平方" "让同一个矩阵出现在乘法两侧, 再与平移后的结果比较."
      [["平移" -5 5 1 0]]
      (fn [[d]] (let [x (nn/add matrix-p d) y (nn/sqr x)]
        (rows [["输入形状" (dim x)] ["输出形状" (dim y)]]
              [["加法" "常数保持原位, 递归进入矩阵."] ["逐项相乘" "平方时两个张量每层等长, 沿两边同时下降."]]
              ["原始" "平移" "平方"] (mapv vector (map str matrix-p) (map str x) (map str y))))))
    (lab 43 "向量点积的基础秩" "让矩阵的两行分别与长度 3 的向量求点积."
      [["向量首项" 0 6 1 2]]
      (fn [[a]] (let [x [a 4 3] y ((nn/ext2 nn/dot 1 1) matrix-p x)]
        (rows [["基础秩" "[1 1]"] ["结果" (vecstr y)]]
              [["保持向量" (str "右边 " x " 已达基础秩.")] ["逐行" "每次把一整行与同一个向量送入点积."]]
              ["权重行" "对应乘积" "行和"] (mapv vector (map str matrix-p) (map #(str (nn/mul % x)) matrix-p) y)))))
    (lab 46 "两种乘法恰好相同" "在 [2 3] 矩阵和 [3] 向量上对比普通乘法与 *²˒¹."
      [["中间分量" 0 10 1 4]]
      (fn [[x]] (let [v [2 x 3] a (nn/mul matrix-p v) b (nn/mul21 matrix-p v)]
        (rows [["相等" (yes (= a b))] ["输出" (dim a)]]
              [["普通乘法" "外层长度 2 和 3 不同, 先下降矩阵."] ["再次扩展" "两侧已经是秩 2 和 1, 直接交给普通乘法."]]
              ["原行" "普通乘法" "*²˒¹"] (mapv vector (map str matrix-p) (map str a) (map str b))))))
    (lab 47 "q 和 r 同步逐元素相乘" "修改两处数值, 记录受影响的位置."
      [q-slider r-slider]
      (fn [[x y]] (let [q (assoc-in matrix-q [0 0] x) r (assoc-in matrix-r [1 1] y) z (nn/mul q r)]
        (rows [["输出形状" (dim z)] ["标量乘法" (count (flatten z))]]
              [["外层同长" "三行对三行."] ["内层同长" "每对向量里两项一一配对."]]
              ["q" "r" "积"] (mapv vector (map str q) (map str r) (map str z))))))
    (lab 49 "固定 q, 只下降 r" "在秩 3 的乘积里挑一个切片, 核对每个向量用的是 r 的哪一行."
      [["切片" 0 2 1 0] q-slider r-slider]
      (fn [[i x y]] (let [q (assoc-in matrix-q [0 0] x) r (assoc-in matrix-r [1 1] y) z (nn/mul21 q r)]
        (rows [["普通乘法" (dim (nn/mul q r))] ["*²˒¹" (dim z)] ["乘法数" (count (flatten z))]]
              [["固定" "q 已是秩 2, 不参与外层下降."] ["切片" (str "r 的第 " i " 行 " (r i) " 与 q 的全部三行相乘.")]]
              ["q 的行" "来自 r" "对应乘积"] (mapv vector (map str q) (repeat (str (r i))) (map str (z i)))))))]})

(def ^:private input3 [2.0 1.0 3.0])
(def ^:private weights3 [7.1 4.3 -6.4])
(def ^:private bias ["偏置 b" -3.0 3.0 0.05 0.6])
(def ^:private weight ["斜率 p" -3.0 3.0 0.1 1.0])
(def ^:private offset ["偏置 b" -2.0 2.0 0.1 -1.0])
(def ^:private location ["位置 x" -1.0 5.0 0.05 0.5])
(def ^:private ramp [[1.0] -1.0 -1.5])
(def ^:private trapezoid (into ramp [[1.0] -3.0 -3.5]))
(def ^:private strip-domain (linspace -1 5 121))
(defn- strip-plot [xs metrics steps & fs]
  (apply plot metrics steps ["位置 x" "输出 y"] (map (fn [[s f]] [s (points xs f)]) fs)))
(defn- parabola [x] (* 4.0 x (- 1.0 x)))
(defn- approximation [n]
  (let [parts (mapv (fn [i]
                      (let [a (/ i (* 2.0 n)) b (/ (inc i) (* 2.0 n))
                            w (/ (- (parabola b) (parabola a)) (- b a))]
                        [[w] (* (- w) a) (* (- w) b) [w] (* w (dec b)) (* w (dec a))]))
                    (range n))]
    (fn [x] (sum (map #(nn/full-strip x %) parts)))))
(def ^:private relus
  {:sections [[1 "用简单函数组装复杂目标"] [9 "截断产生非线性"] [14 "点积与加权决策"]
              [21 "权重和偏置怎样改变结果"] [27 "画出一个神经元"] [34 "移动折点"]
              [37 "用两个神经元做半条带"] [41 "全条带的两个边缘"] [46 "把条带加起来"] [50 "逐步逼近曲线"]]
   :models
   [(lab 7 "串联两次直线变换" "尝试用两次带参数的直线变换增加弯曲程度. 先化简, 再用图核对."
      [["第一层斜率" -2.0 2.0 0.1 1.5] ["第一层截距" -2.0 2.0 0.1 1.0]
       ["第二层斜率" -2.0 2.0 0.1 -0.5] ["第二层截距" -2.0 2.0 0.1 1.0]]
      (fn [[a b c d]] (let [f #(t/line % [a b]) g #(t/line (f %) [c d])]
        (strip-plot (linspace -2 2 41) [["合成斜率" (* c a)] ["合成截距" (+ (* c b) d)]]
            [["内层" "f(x)=ax+b."] ["外层" "g(f(x))=c(ax+b)+d=(ca)x+(cb+d). 叠加后仍然没有折点."]]
            ["第一层" f] ["两层" g]))))
    (lab 9 "负数归零" "试探标量穿过零时, rectify⁰ 选择了哪个分支."
      [["输入 s" -3.0 3.0 0.05 -0.5]]
      (fn [[x]]
        (plot [["输入" x] ["输出" (nn/rectify0 x)] ["分支" (if (neg? x) "置零" "原样")]]
              [["比较" "检查 s < 0."] ["保留" "零本身走原样分支."]]
              ["s" "结果"] ["原值" [[-3 -3] [3 3]]] ["截断" [[-3 0] [0 0] [3 3]]] ["选中" [[x (nn/rectify0 x)]]])))
    (lab 10 "检验可加性" "若函数是线性的, R(a+b) 和 R(a)+R(b) 应当处处相同. 试着给出反例."
      [["a" -3.0 3.0 0.1 -1.0] ["b" -3.0 3.0 0.1 2.0]]
      (fn [[a b]] (let [r nn/rectify0 l (r (+ a b)) h (+ (r a) (r b))]
        (bars [["先加" l] ["先截断" h] ["差距" (- h l)]]
              [["先加后截断" (str "R(" (fmt (+ a b)) ") = " (fmt l) ".")]
               ["先截断后加" "异号输入的正负抵消被截断打断. 只需一个反例就可否定线性."]]
              ["运算顺序" "输出"] ["值"] [["先加" l] ["先截断" h]]))))
    (lab 12 "批量决策" "将一组数整体平移, 看还有哪些坐标能通过截断."
      [bias]
      (fn [[b]] (let [v (nn/add [-2 -1 0 1 2] b) r (nn/rectify v)]
        (bars [["正输出" (count (filter pos? r))] ["零输出" (count (filter zero? r))]]
              [["平移" (vecstr v)] ["逐项" (str "每项独立判断, 得 " (vecstr r) ".")]]
              ["坐标" "值"] ["输入" "截断"] (zip-bars v r)))))
    (lab 16 "拆开一个加权和" "在书中三维输入上逐项修改权重, 检查点积和带偏置的输出."
      [idx3 ["所选权重的增量" -5.0 5.0 0.1 0.0] bias]
      (fn [[i d b]] (let [w (update weights3 i + d) terms (nn/mul w input3)]
        (rows [["点积" (sum terms)] ["带偏置" ((nn/linear11 input3) [w b])]]
              [["配对" (str "每对坐标相乘得到 " (vecstr terms) ".")] ["求和后加偏置" "按书中命名为 linear¹˒¹. 偏置非零时严格说是仿射函数."]]
              ["坐标" "输入" "权重" "贡献"] (mapv vector (range) input3 w terms)))))
    (lab 19 "一次组合增加一个折点" "固定前两个输入, 改变最后一个坐标, 比较截断前后."
      [["输入末项" 1.0 5.0 0.05 3.0] bias]
      (fn [[x b]] (let [y (fn [f z] ((f (assoc input3 2 z)) [weights3 b]))
                        a (partial y nn/linear11) r (partial y nn/relu11) xs (linspace 1 5 81)]
        (plot [["线性部分" (a x)] ["决策结果" (r x)]]
              [["前三项" "2×7.1 + 1×4.3 − 6.4x + b."] ["截断" "末项权重为负, 输入增大反而压低输出."]]
              ["末项输入" "结果"] ["截断前" (points xs a)] ["截断后" (points xs r)] ["当前" [[x (r x)]]]))))
    (lab 24 "输入全零时还能激活吗" "先令输入全零, 再逐渐恢复为 [2 1 3]."
      [["输入比例" 0.0 2.0 0.05 0.0] bias]
      (fn [[a b]] (let [x (nn/mul input3 a) d (nn/dot weights3 x) y ((nn/relu11 x) [weights3 b])]
        (bars [["输入" (vecstr x)] ["是否正输出" (yes (pos? y))]]
              [["点积" (str "w·x = " (fmt d) ".")] ["偏置" "输入为零时只剩 max(0,b)."]]
              ["步骤" "数值"] ["值"] [["点积" d] ["偏置" b] ["相加" (+ d b)] ["截断" y]]))))
    (lab 26 "为什么 0.6 还差一点" "复算例题的三次乘法. 观察偏置至少要增加多少才可能出现正输出."
      [bias ["负权重" -8.0 -4.0 0.05 -6.4]]
      (fn [[b w]] (let [weights (assoc weights3 2 w) terms (nn/mul weights input3) partials (vec (reductions + (conj terms b)))]
        (rows [["点积" (partials 2)] ["临界偏置" (- (partials 2))] ["线性部分" (peek partials)] ["结果" ((nn/relu11 input3) [weights b])]]
              [["跟踪" "先把三个乘积相加, 再加入 b."] ["边界" "偏置必须严格超过负点积才能产生正输出. 浮点计算在边界可能残留极小值."]]
              ["来源" "本项" "累计"] (mapv vector ["2 × 7.1" "1 × 4.3" "3 × w" "偏置"] (conj terms b) partials)))))
    (lab 31 "在 x=0.5 读出神经元" "一维输入仍然包在向量里. 沿横轴移动, 看位置何时离开零线."
      [location]
      (fn [[x]] (let [f #((nn/relu11 [%]) [[1.0] -1.0])]
        (plot [["输入" x] ["x−1" (dec x)] ["输出" (f x)]]
              [["先算直线" "参数 [[1] −1] 对 [x] 给出 x−1."] ["取非负" "x≤1 时全部归零."]]
              ["x" "y"] ["直线" [[-1 -2] [5 4]]] ["神经元" (points strip-domain f)] ["当前" [[x (f x)]]]))))
    (lab 34 "求折点 −b/p" "改变斜率符号或设为零, 观察保留的是折点哪一侧."
      [weight offset]
      (fn [[p b]] (let [f #((nn/relu11 [%]) [[p] b]) x (if (zero? p) 0 (/ (- b) p)) r (max 3 (inc (abs x)))]
        (strip-plot (sort (conj (linspace (- r) r 101) x))
          [["折点" (if (zero? p) "无" x)] ["正输出侧" (cond (pos? p) "右侧" (neg? p) "左侧" (pos? b) "全部" :else "无")]]
          [["求根" "让 px+b=0, 只在 p≠0 时才除以 p."] ["选侧" "保留 px+b 的正半平面, p=0 时图为常数."]]
          ["原直线" #(+ (* p %) b)] ["截断" f]))))
    (lab 36 "把偏置从 −1 调到 0.5" "固定单位斜率, 对照移动前后的折点."
      [(assoc offset 4 0.5)]
      (fn [[b]]
        (strip-plot (linspace -3 4 141) [["旧折点" 1] ["新折点" (- b)] ["水平位移" (- -1 b)]]
          [["原式" "R(x−1) 在 1 转折."] ["改变 b" "斜率为 1, 偏置每增加一单位, 折点向左移一单位."]]
          ["原曲线" #(nn/rectify0 (dec %))] ["平移后" #(nn/rectify0 (+ % b))])))
    (lab 38 "为什么两个斜坡之差会变平" "两个 ReLU 共用权重, 分别从两个折点开始爬坡."
      [["第一折点" 0.0 2.0 0.1 1.0] ["间隔" 0.0 2.0 0.1 0.5]]
      (fn [[a d]] (let [b (+ a d) theta [[1.0] (- a) (- b)]]
        (strip-plot strip-domain [["左端" a] ["平台起点" b] ["高度" d]]
          [["第一段" "两个输出都是零."] ["中间段" "只有第一条开始增长."] ["尾段" "增长速度相同, 二者相减只剩下折点间距."]]
          ["第一条" #(nn/rectify0 (- % a))] ["第二条" #(nn/rectify0 (- % b))] ["半条带" #(nn/half-strip % theta)]))))
    (lab 41 "错开两个半条带" "保留相同高度, 让第二条向左或向右移动."
      [["第二条起点" 0.0 4.0 0.05 3.0]]
      (fn [[a]] (let [other [[1.0] (- a) (- (+ a 0.5))]]
        (strip-plot strip-domain [["错开距离" (- a 1)] ["第二组偏置" (vecstr (rest other))]]
          [["固定斜率" "前两个偏置是 −1 和 −1.5."] ["整体平移" "保持两个偏置之差等于 0.5, 让末端相减为零."]]
          ["半条带一" #(nn/half-strip % ramp)] ["半条带二" #(nn/half-strip % other)]))))
    (lab 43 "全条带的四个转折" "依次经过 1, 1.5, 3 和 3.5, 分别读出两个半条带和差值."
      [(assoc location 4 3.25)]
      (fn [[x]] (let [f #(nn/full-strip % trapezoid) l (nn/half-strip x ramp)]
        (plot [["第一条" l] ["第二条" (- l (f x))] ["全条带" (f x)]]
              [["两端" "左边两条同时为零, 右边两条同时达到 0.5."] ["内部" "1 到 1.5 上升, 1.5 到 3 持平, 3 到 3.5 下降."]]
              ["位置" "差值"] ["全条带" (points strip-domain f)] ["所选" [[x (f x)]]]))))
    (lab 44 "独立控制两个斜坡" "保留中间水平段, 单独调整上升宽度、下降宽度和高度."
      [["左坡宽" 0.1 1.5 0.1 0.5] ["右坡宽" 0.1 1.5 0.1 0.5] ["高度" 0.1 2.0 0.1 0.5]]
      (fn [[a b h]] (let [p (/ h a) q (/ h b) theta [[p] (- p) (- (+ p h)) [q] (* -3 q) (- (* -3 q) h)]]
        (strip-plot strip-domain [["上升斜率" p] ["下降斜率" (- q)] ["右端" (+ 3 b)]]
          [["形状转参数" "以 1 为左端, 3 为右坡起点. 斜率大小为高度除以坡宽."] ["平衡" "两个半条带最终高度相同, 保证差值回到零."]]
          ["全条带" #(nn/full-strip % theta)]))))
    (lab 47 "全条带加半条带" "把书中的加法改为减法, 查看远端是否还会归零."
      [["半条带系数" -1.0 1.0 0.1 1.0]]
      (fn [[a]] (let [f #(nn/full-strip % trapezoid) g #(* a (nn/half-strip % ramp)) h #(+ (f %) (g %))]
        (strip-plot strip-domain [["x=2" (h 2)] ["x=4" (h 4)]]
          [["重叠" "全条带和额外的半条带复用相同左坡形状."] ["右端" "全条带归零后, 只剩系数乘 0.5."]]
          ["全条带" f] ["额外半条带" g] ["合成" h]))))
    (lab 48 "参数和调用次数分别数" "每条带使用独立参数. 比较结构规模与实际神经元调用数."
      [["全条带数" 0 10 1 1] ["半条带数" 0 10 1 1]]
      (fn [[f h]] (let [n (+ (* 2 f) h)]
        (bars [["总参数" (* 3 n)] ["神经元调用" (* 2 n)]]
              [["分解" (str "等价于 " n " 个半条带.")] ["共享" "半条带内两次调用共享一个权重, 各有一个偏置."]]
              ["类别" "数量"] ["参数" "调用"] [["全条带" (* 6 f) (* 4 f)] ["半条带" (* 3 h) (* 2 h)]]))))
    (lab 52 "用全条带堆出抛物线" "用可精确计算的 4x(1−x) 演示书中近似思想. 每叠一层都补上相邻高度差."
      [["条带数" 1 12 1 5]]
      (fn [[n]] (let [f (approximation n) xs (linspace 0 1 (inc (* 8 n)))
                      err (map #(abs (- (parabola %) (f %))) xs)]
        (strip-plot xs [["ReLU 调用" (* 4 n)] ["最大绝对误差" (apply max err)] ["平均绝对误差" (avg err)]]
          [["分层" "把左半边等分, 每条带的左坡连接相邻目标高度, 右坡与左坡对称."]
           ["核验" "分段直线通过各分点. 抛物线在相邻分点的中点与直线差得最多."]]
          ["目标" parabola] ["条带和" f]))))]})

(def ^:private input-size ["输入长度 n" 1 10 1 7])
(def ^:private width ["层宽 m" 1 10 1 4])
(def ^:private shape-input ["输入长度" 1 64 1 32])
(def ^:private width1 ["第一层宽" 1 96 1 64])
(def ^:private width2 ["第二层宽" 1 96 1 45])
(def ^:private width3 ["第三层宽" 1 64 1 26])
(def ^:private target-widths [32 64 45 26])
(def ^:private layer-index ["层下标" 0 2 1 1])
(def ^:private simple-weights [[2.0 1.0 3.1] [3.7 4.0 6.1]])
(def ^:private simple-input [1.3 0.4 3.3])
(defn- demo-input [n] (linspace -1.0 1.0 n))
(defn- params-for [widths rng] (nn/demo-params (nn/network-shapes widths) rng))
(defn- positive [xs] (count (filter pos? xs)))
(defn- shape-rows [shapes]
  (map-indexed (fn [i d] [i (if (even? i) "W" "b") (str d) (reduce * d)]) shapes))
(def ^:private shape-header ["θ 下标" "角色" "形状" "标量数"])
(defn- layer-table [trace]
  (map-indexed (fn [i row]
                 [(if (zero? i) "输入" (str "层 " i))
                  (count row) (positive row) (apply max row) (Math/sqrt (sum (map sq row)))])
               trace))
(def ^:private trace-header ["位置" "宽度" "正值数" "最大值" "二范数"])
(def ^:private layers
  {:sections [[1 "多个神经元读取同一输入"] [9 "四个神经元的权重和偏置"] [16 "手写全连接层"]
              [21 "矩阵和向量的乘积"] [27 "从线性输出到整层 ReLU"] [33 "由宽度推形状表"]
              [38 "从一层到两层"] [45 "按位置分配参数"] [52 "递归构造任意深度"]
              [59 "跟踪前向传播和参数下标"] [65 "32 维输入的三层网络"]]
   :models
   [(lab 7 "一份输入, 多个判断" "固定一组演示权重, 修改共享输入的首项, 看哪些输出会响应."
      [["首项" -3.0 3.0 0.1 -1.0] seed]
      (fn [[x s]] (let [v (demo-input 7) p (params-for [7 4] s) f #((nn/relu %) p)
                        before (f v) after (f (assoc v 0 x))]
        (bars [["输入长度" 7] ["输出长度" (count after)] ["正输出" (positive after)]]
              [["共享输入" "四个神经元同时读到第一个坐标的改变."] ["独立决策" "每行权重和偏置不同, 变化可被截断挡住."]]
              ["神经元下标" "输出"] ["原输入" "修改后"] (zip-bars before after)))))
    (lab 14 "把四行权重排成矩阵" "切换 n 和 m. 每行属于一个神经元, 每列连接一个输入."
      [input-size width]
      (fn [[n m]] (let [[w b] (params-for [n m] 42)]
        (rows [["W 形状" (dim w)] ["b 形状" (dim b)] ["参数数" (+ (* m n) m)]]
              [["每行" (str "需要 " n " 个权重.")] ["每层" (str "共 " m " 行, 每行另有一个偏置. 表中只显示每行首尾权重.")]]
              ["神经元" "首项" "末项" "偏置"] (mapv vector (range) (map first w) (map peek w) b)))))
    (lab 17 "展开四次单神经元调用" "选择其中一行, 查看每个输入坐标的乘积和累计值."
      [["神经元下标" 0 3 1 0] seed]
      (fn [[i s]] (let [[w b] (params-for [7 4] s) x (demo-input 7) prod (nn/mul x (w i))
                         y (mapv #((nn/relu11 x) [%1 %2]) w b)]
        (rows [["偏置" (b i)] ["偏置前" (sum prod)] ["输出" (y i)] ["整层" (vecstr y)]]
              [["抽取" (str "本神经元使用 W 的第 " i " 行和 b 的第 " i " 项.")] ["收集" "乘积累计后加偏置再截断, 标量输出排进向量."]]
              ["输入" "权重" "乘积" "累计"] (mapv vector x (w i) prod (reductions + prod))))))
    (lab 20 "全连接一层要多少次运算" "在每行有 n 个权重的条件下计算乘法、加法和非线性判断次数."
      [input-size width]
      (fn [[n m]] (let [p (* m n)]
        (bars [["输入连接" p] ["偏置" m] ["参数总数" (+ p m)]]
              [["一行" "n 次乘法, n−1 次求和, 1 次偏置加法, 1 次截断."] ["全部" "各项乘以 m, 这里只计一次前向传播的数学运算."]]
              ["项目" "次数"] ["总量"] [["乘法" p] ["求和" (* m (dec n))] ["偏置" m] ["截断" m]]))))
    (lab 23 "矩阵逐行乘同一个向量" "在 2×3 示例中查看输入的某个分量如何影响两行乘积."
      [["第 0 项" -4.0 5.0 0.1 1.3] ["第 1 项" -4.0 5.0 0.1 0.4] ["第 2 项" -4.0 5.0 0.1 3.3]]
      (fn [x] (let [a (nn/mul21 simple-weights x)]
        (rows [["输入" (dim x)] ["中间矩阵" (dim a)]]
              [["送入 *²˒¹" (str "权重达到基础秩 2, 输入 " (vecstr x) " 达到秩 1.")] ["尚未求和" "每个原权重都对应一个乘积."]]
              ["权重行" "乘积行"] (mapv vector (map vecstr simple-weights) (map vecstr a))))))
    (lab 25 "检验矩阵为方阵时的配对" "将示意矩阵的行数从 2 调到 3, 检查插曲五的同长下降规则."
      [["行数 m" 1 5 1 2] seed]
      (fn [[m s]] (let [[w _] (params-for [3 m] s) a (nn/sum (nn/mul21 w simple-input)) b (nn/dot21 w simple-input)]
        (bars [["形状" (dim w)] ["结果差距" (sum (map #(abs (- %1 %2)) a b))]]
              [["按插曲五" "若 m=n, 普通乘法先让每行与单个输入配对."] ["按神经元定义" "每一行都要与完整输入做点积. 此处和后续 dense 用显式逐行点积兼容方阵."]]
              ["行" "结果"] ["扩展后求和" "逐行点积"] (zip-bars a b)))))
    (lab 26 "核算 13.23 和 26.54" "按图中三列权重取输入 [1.3 0.4 3.3]. 中文正文的六个整数与矩阵列数不匹配."
      [idx3 ["选中项增量" -3.0 3.0 0.1 0.0]]
      (fn [[i d]] (let [x (update simple-input i + d) z (nn/mul21 simple-weights x) y (nn/dot21 simple-weights x)]
        (rows [["输入" (vecstr x)] ["输出" (vecstr y)]]
              [["按列相乘" "输入必须有三项. 表中两列分别给出两行的加数."] ["沿行相加" "消去长度 3 的最后一维, 保留两个神经元."]]
              ["输入" "第一行贡献" "第二行贡献"] (conj (mapv vector x (z 0) (z 1)) ["合计" (y 0) (y 1)])))))
    (lab 30 "把偏置和截断接到矩阵后面" "两个偏置分别改变各自的输出. 把第二项移到零以下看截断."
      [["第一偏置" -30.0 10.0 0.1 -14.0] ["第二偏置" -30.0 10.0 0.1 -10.0]]
      (fn [b] (let [p [simple-weights b] a (nn/dot21 simple-weights simple-input)
                    z ((nn/linear simple-input) p) y ((nn/relu simple-input) p)]
        (bars [["偏置后" (vecstr z)] ["截断后" (vecstr y)]]
              [["加同形向量" "z = Wt + b."] ["整体截断" "rectify 递归处理每个坐标, 各自保留正数."]]
              ["神经元" "数值"] ["点积" "加偏置" "截断"] (mapv #(vector (str %1) %2 %3 %4) (range) a z y)))))
    (lab 32 "单次层调用与逐个调用对照" "在一般的 m×n 形状上比较两种前向传播写法."
      [input-size width seed]
      (fn [[n m s]] (let [x (demo-input n) [w b :as p] (params-for [n m] s)
                          single (mapv #((nn/relu11 x) [%1 %2]) w b) dense ((nn/relu x) p)]
        (rows [["输出形状" (dim dense)] ["完全相等" (yes (= dense single))]]
              [["分别调用" "逐个传入 [wᵢ bᵢ], 收集 relu¹˒¹."] ["整层" "传一次 [W b], 比较各个坐标."]]
              ["下标" "逐个" "整层" "差"] (mapv vector (range) single dense (map - dense single))))))
    (lab 36 "从 4 维输入设计 3 个神经元" "先推权重形状, 再决定偏置, 最后合成这一层的 shape list."
      [(assoc input-size 4 4) (assoc width 4 3)]
      (fn [[n m]] (let [shapes (nn/dense-shapes n m)]
        (rows [["形状表" (str shapes)] ["输出长度" m] ["参数数" (nn/parameter-count shapes)]]
              [["列数" (str "输入有 " n " 项.")] ["行数" (str "权重行数和偏置长度都必须是 " m ".")]]
              shape-header (shape-rows shapes)))))
    (lab 42 "单层本身就是网络" "把同一批演示输入交给 relu 和 k=1 的网络. 检验每个样本."
      [["样本数" 1 6 1 3] width seed]
      (fn [[n m s]] (let [p (params-for [4 m] s)
                          xs (mapv #(nn/add (demo-input 4) (* 0.1 %)) (range n))
                          a ((nn/relu xs) p) b ((nn/one-relu xs) p)]
        (rows [["输入" (dim xs)] ["输出" (dim b)] ["每项相同" (yes (= a b))]]
              [["固定模型" "输入在外层变化, 权重与偏置跨样本共享."] ["比较" "逐行检查直接层调用和网络调用的结果."]]
              ["样本" "层的第一项" "网络第一项" "一致"] (mapv #(vector %1 (first %2) (first %3) (yes (= %2 %3))) (range) a b)))))
    (lab 44 "第二层读取第一层的输出" "改变隐藏层宽度, 看两层参数的内侧尺寸如何联动."
      [["隐藏层宽" 1 10 1 5] seed]
      (fn [[m s]] (let [w [4 m 3] p (params-for w s) trace (nn/layer-trace (demo-input 4) p 2)]
        (rows [["第一层 W" (dim (p 0))] ["第二层 W" (dim (p 2))] ["终值" (vecstr (peek trace))]]
              [["输入到隐藏" (str "4 维输入变为 " m " 维隐藏向量.")] ["隐藏到输出" "第二层必须读取完整的隐藏向量."]]
              trace-header (layer-table trace)))))
    (lab 47 "给内外两层分配 θ" "一次只调整一层的第一个偏置, 观察最终输出和隐藏状态."
      [["层下标" 0 1 1 0] ["偏置增量" -3.0 3.0 0.1 1.0] seed]
      (fn [[i d s]] (let [p (params-for [4 5 3] s) j (inc (* 2 i)) q (update-in p [j 0] + d)
                          x (demo-input 4) h #((nn/relu x) %) y #((nn/two-relu x) %)]
        (bars [["修改张量" (str "θ" j)] ["隐藏层是否改变" (yes (not= (h p) (h q)))]]
              [["内层" "使用 θ₀, θ₁."] ["外层" "跳过两个张量, 使用 θ₂, θ₃."]]
              ["输出下标" "结果"] ["修改前" "修改后"] (zip-bars (y p) (y q))))))
    (lab 50 "取从下标 i 开始的后缀" "从七项列表示例取后缀. 末端多提供一个空列表位置."
      [["起点 i" 0 7 1 4]]
      (fn [[i]] (let [v [2 4 8 9 6 3 7] suffix (nn/suffix v i)]
        (rows [["后缀" (str suffix)] ["长度" (count suffix)]]
              [["从零计数" (str "跳过前 " i " 项.")] ["索引平移" "原来的第 i 项, 在后缀中的下标为 0."]]
              ["原下标" "成员" "新下标"] (mapv #(vector %1 %2 (if (< %1 i) "移除" (- %1 i))) (range) v)))))
    (lab 53 "三层等于一层再接两层" "在演示网络 4→5→3→2 中, 把余下两层当作一个整体调用."
      [["输入比例" -2.0 3.0 0.1 1.0] seed]
      (fn [[a s]] (let [x (nn/mul (demo-input 4) a) p (params-for [4 5 3 2] s)
                        h ((nn/relu x) p) y ((nn/two-relu h) (nn/suffix p 2)) z ((nn/three-relu x) p)]
        (rows [["第一层输出" (vecstr h)] ["计算相同" (yes (= y z))]]
              [["剥去一层" "第一层消耗 θ 的前两个张量."] ["复用" "将中间值和其余四个张量交给 two-relu."]]
              ["坐标" "一层接两层" "三层"] (mapv vector (range) y z)))))
    (lab 58 "把深度先交给 k-relu" "先得到网络, 再传入输入, 最后交给它参数. 将 k 设成 0 测试恒等情况."
      [["深度 k" 0 8 1 4] seed]
      (fn [[k s]] (let [widths (vec (repeat (inc k) 4)) p (params-for widths s)
                        network (nn/k-relu k) x (demo-input 4) target (network x) y (target p)]
        (bars [["张量个数" (count p)] ["输出" (vecstr y)]]
              [["分阶段调用" "构造网络只需要 k. 输入 x 进入第二阶段, θ 最后提供."] ["终止" "每消耗两个参数张量, k 减一. 零层直接返回 x."]]
              ["坐标" "数值"] ["输入" "输出"] (zip-bars x y)))))
    (lab 59 "展开四层网络" "沿 4→6→5→3→2 演示网络前进, 跟踪递归剩余层数和参数位置."
      [["已调用层数" 0 4 1 4] seed]
      (fn [[n s]] (let [p (params-for [4 6 5 3 2] s) trace (nn/layer-trace (demo-input 4) p n)]
        (rows [["剩余层数" (- 4 n)] ["剩余参数张量" (- 8 (* n 2))] ["当前结果" (vecstr (peek trace))]]
              [["展开" "初始 k 是 4, 每次先用一对参数."] ["跟踪" "θ 起点记录下一步的首个参数, 到末尾时直接返回输出."]]
              ["剩余 k" "θ 起点" "输入宽度" "正值数"]
              (map-indexed #(vector (- 4 %1) (* 2 %1) (count %2) (positive %2)) trace)))))
    (lab 64 "从参数下标反查层号" "在六个参数张量中选一个, 用奇偶性辨认它的用途."
      [["参数下标 j" 0 5 1 2]]
      (fn [[j]] (let [shapes (nn/network-shapes target-widths)]
        (rows [["层下标" (quot j 2)] ["类型" (if (even? j) "权重" "偏置")] ["形状" (str (shapes j))]]
              [["层号" "j 除以 2 取整数部分得到 i."] ["角色" "2i 为权重, 2i+1 为偏置."]]
              ["位置" "层下标" "W" "b"] (for [i (range 3)] [(if (= i (quot j 2)) "当前" "") i (* 2 i) (inc (* 2 i))])))))
    (lab 70 "推导三层参数的六个形状" "保留书中的 32→64→45→26 配置, 单独改一处宽度再看受影响的张量."
      [shape-input width1 width2 width3]
      (fn [widths] (let [shapes (nn/network-shapes widths)]
        (rows [["张量个数" (count shapes)] ["总标量数" (nn/parameter-count shapes)] ["输出宽度" (peek widths)]]
              [["取相邻两项" "相邻的 n→m 给出 [m n] 和 [m]."] ["依层排列" "改变隐藏宽度会同时改变本层和下一层的形状."]]
              shape-header (shape-rows shapes)))))
    (lab 71 "实跑 32→64→45→26" "使用可复现的演示参数. 观察正输出的个数和向量长度, 此处尚未训练."
      [seed ["输入比例" -2.0 2.0 0.05 1.0]]
      (fn [[s a]] (let [x (nn/mul a (demo-input 32)) p (params-for target-widths s)
                        trace (nn/layer-trace x p 3) y ((nn/three-relu x) p)]
        (rows [["输出形状" (dim y)] ["首项" (first y)] ["逐层核对" (yes (= y (peek trace)))]]
              [["填入参数" "权重在 ±√(6/n) 之间均匀抽取, 偏置在 ±0.2 之间."] ["实际前向计算" "分别调用整个网络和逐层计算, 再检查结果."]]
              trace-header (layer-table trace)))))]})

(defn- blocks-for [widths] (mapv #(apply nn/dense-block %) (partition 2 1 widths)))
(defn- evaluate [block x p] (((nn/block-fn block) x) p))
(defn- concat-shapes [a b] (into (vec a) b))
(def ^:private blocks
  {:sections [[1 "把网络和形状放在一起"] [6 "定义和拆开 block"] [13 "堆叠三个 block"]
              [18 "组合函数与连接参数"] [24 "从 stack2 到 stack-blocks"] [30 "用 dense-block 生成网络"]]
   :models
   [(lab 4 "两份定义是否一致" "让网络固定为三层, 单独改变提供的形状表长度, 在申请参数前检查."
      [["已配形状的层数" 1 4 1 3]]
      (fn [[n]] (let [widths (subvec (conj target-widths 12) 0 (inc n)) shapes (nn/network-shapes widths)]
        (rows [["所需张量" 6] ["提供张量" (count shapes)] ["结构" (cond (< n 3) "不足" (= n 3) "吻合" :else "多余")]]
              [["分开维护" "三层网络按序读取六个张量. 演示的第四层宽 12."] ["合在一起" "每个 block 携带自己的形状, 堆叠时同步累计."]]
              shape-header (shape-rows shapes)))))
    (lab 10 "逐层装箱" "在原例的三层之间切换, 确认每个 block 携带的两种形状."
      [layer-index]
      (fn [[i]] (let [n (target-widths i) m (target-widths (inc i))
                      b (nn/block nn/relu [[m n] [m]]) shapes (nn/block-ls b)]
        (rows [["输入宽度" n] ["输出宽度" m] ["参数数" (nn/parameter-count shapes)]]
              [["关联" "把 relu 函数和形状表存为二元组."] ["局部视角" "每个 block 单独观察时, 权重和偏置的局部下标仍是 0 和 1."]]
              shape-header (shape-rows shapes)))))
    (lab 12 "拆出函数和形状分别使用" "从同一个 block 中读出函数和形状表. 根据形状生成参数, 交给函数实际运行."
      [layer-index seed]
      (fn [[i s]] (let [b ((blocks-for target-widths) i) p (nn/demo-params (nn/block-ls b) s)
                        x (demo-input (target-widths i)) y (evaluate b x p)]
        (rows [["输入形状" (dim x)] ["输出形状" (dim y)] ["正值数" (positive y)]]
              [["block-ls" (str "给出 " (nn/block-ls b) ".")] ["block-fn" "取出函数并传入输入和参数. 表中展示前六个结果."]]
              ["神经元" "偏置" "结果"] (take 6 (map vector (range) (second p) y))))))
    (lab 15 "堆叠后的结果仍是 block" "从原例取前一、二或三层, 追踪堆叠后的输入宽度、输出宽度和参数数."
      [["层数" 1 3 1 3]]
      (fn [[n]] (let [bs (take n (blocks-for target-widths)) b (nn/stack-blocks bs) ls (nn/block-ls b)]
        (rows [["形状条目" (count ls)] ["总标量数" (nn/parameter-count ls)] ["输出宽度" (target-widths n)]]
              [["逐个读取" "从左往右使用各层输出, 下一层输入宽度等于上一层输出宽度."] ["合并" "每叠一层, 都会在总形状表尾部加入新层的形状."]]
              ["层" "输入" "输出" "本层参数数"]
              (map-indexed #(vector (inc %1) (target-widths %1) (target-widths (inc %1))
                                     (nn/parameter-count (nn/block-ls %2))) bs)))))
    (lab 17 "逐层传递与组合后一次调用" "实际运行三层网络, 比较逐层使用局部 θ 和交给整体的完整 θ."
      [seed ["输出下标" 0 25 1 0]]
      (fn [[s i]] (let [bs (blocks-for target-widths) block (nn/stack-blocks bs) p (params-for target-widths s)
                        x (demo-input 32) y (reduce (fn [v [b q]] (evaluate b v q)) x (map vector bs (partition 2 p)))
                        z (evaluate block x p)]
        (bars [["选中坐标" i] ["分层值" (y i)] ["组合值" (z i)] ["全部相同" (yes (= y z))]]
              [["逐层" "把六个参数张量切为三对, 分给相应 block."] ["合并" "一次传入完整参数表, 让各 block 自己按位置读取."]]
              ["坐标" "输出"] ["逐层" "组合"]
              (for [j (range (max 0 (- i 3)) (min 26 (+ i 4)))] [(str j) (y j) (z j)])))))
    (lab 19 "为什么跳过 j 个张量" "在两层 4→4→4 的演示网络中, 让外层误用内层参数. 同形张量会让错误不易察觉."
      [["跳过的参数对数" 0 1 1 1] seed]
      (fn [[k s]] (let [j (* 2 k) x (demo-input 4) p (params-for [4 4 4] s)
                        f (nn/block-compose nn/relu nn/relu j) y ((f x) p) ref ((nn/two-relu x) p)]
        (bars [["j" j] ["外层读取" (str "[θ" j " θ" (inc j) "]")] ["误差平方和" (sum (map #(sq (- %1 %2)) y ref))]]
              [["第一层" "读取两个张量, 用于权重和偏置."] ["第二层" "正确的 j 为 2. 若 j=0, 第二层会再次使用第一层的参数."]]
              ["输出" "数值"] ["正确" "当前"] (zip-bars ref y)))))
    (lab 22 "append 只连接外层" "改变左右列表的分界位置. 连接始终保持原有顺序."
      [["分界位置" 0 5 1 3]]
      (fn [[i]] (let [v [3 6 1 7 2] a (subvec v 0 i) b (nn/suffix v i) r (concat-shapes a b)]
        (rows [["左" (str a)] ["右" (str b)] ["合并" (str r)]]
              [["按序" "先把左侧成员放入结果, 然后接上右侧成员."] ["下标" "右侧局部下标加左侧长度成为全局下标."]]
              ["全局" "来源" "局部" "值"] (mapv #(vector %1 (if (< %1 i) "左" "右") (if (< %1 i) %1 (- %1 i)) %2) (range) r)))))
    (lab 23 "连接两个形状表" "用 [64 32] 和 [45 64] 两个矩阵的例子查看形状是否保持完整."
      [width1 width2]
      (fn [[m k]] (let [a (nn/dense-shapes 32 m) b (nn/dense-shapes m k) ls (concat-shapes a b)]
        (rows [["形状条目" (count ls)] ["总维数条目" (count (flatten ls))] ["总标量数" (nn/parameter-count ls)]]
              [["左侧" (str a)] ["右侧" (str b " 接在后面. 每一个形状向量仍然是一个成员.")]]
              shape-header (shape-rows ls)))))
    (lab 25 "stack2 的左边可以有多层" "让左 block 先含一层或两层, 再把紧邻的一层堆在上面, 推导实际跳过的长度."
      [["左 block 层数" 1 2 1 2] seed]
      (fn [[k s]] (let [bs (blocks-for target-widths) a (nn/stack-blocks (take k bs)) b (bs k) c (nn/stack2 a b)
                        j (count (nn/block-ls a)) p (nn/demo-params (nn/block-ls c) s)
                        x (demo-input 32) ref (evaluate b (evaluate a x p) (nn/suffix p j)) y (evaluate c x p)]
        (rows [["跳过 j" j] ["输出长度" (count y)] ["组合结果相同" (yes (= y ref))]]
              [["求 j" "j 是左 block 形状表的条目数, 可能大于 2."] ["验证" "右 block 从 j 开始读取参数."]]
              shape-header (shape-rows (nn/block-ls c))))))
    (lab 29 "跟踪 stacked-blocks 的累加器" "模拟递归中剩余的 block 和已合并的网络, 再验证不同结合顺序."
      [["已合并层数" 1 3 1 3] seed]
      (fn [[n s]] (let [bs (take n (blocks-for target-widths)) stages (vec (reductions nn/stack2 bs))
                        a (peek stages) b (reduce #(nn/stack2 %2 %1) (reverse bs))
                        p (nn/demo-params (nn/block-ls a) s) x (demo-input 32)]
        (rows [["形状相等" (yes (= (nn/block-ls a) (nn/block-ls b)))] ["输出相等" (yes (= (evaluate a x p) (evaluate b x p)))]]
              [["左折叠" "先取第一个 block, 反复用 stack2 合并下一个."] ["重新加括号" "保持输入到输出的顺序, 从最右边开始配对."]]
              ["已合并" "全网尚余" "条目" "参数数"]
              (map-indexed #(let [ls (nn/block-ls %2)] [(inc %1) (- 2 %1) (count ls) (nn/parameter-count ls)]) stages)))))
    (lab 31 "只给宽度, 构造完整网络" "通过 dense-block 和 stack-blocks 生成各层, 实际执行并与 k-relu 核对."
      [shape-input width1 width2 width3 seed]
      (fn [[n m k r s]] (let [w [n m k r] b (nn/dense-network w) ls (nn/block-ls b)
                              p (nn/demo-params ls s) x (demo-input n) y (evaluate b x p) z ((nn/three-relu x) p)]
        (rows [["标量参数数" (nn/parameter-count ls)] ["输出形状" (dim y)] ["与三层函数相同" (yes (= y z))]]
              [["生成" (str "相邻宽度 " w " 给出三个 dense-block.")] ["执行" "用演示参数执行前向计算, 每层都能从自身形状表恢复参数边界."]]
              trace-header (layer-table (nn/layer-trace x p 3))))))]})

(def units
  {"c06" samples "c07" representations "c08" momentum "i04" smoothing "c09" adam
   "i05" extension "c10" relus "c11" layers "c12" blocks})

