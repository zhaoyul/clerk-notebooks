(ns learner.networks
  "Frame-specific experiments. Training, prediction and shifts use local seeded streams.
   The readers contain the original figures; every graphic below is computed from the controls."
  (:require [learner.lab :refer [lab fmt linspace points sq sum avg pct]]
            [learner.training :as n]
            [learner.signal :as s]
            [clojure.edn :as edn]
            [clojure.java.io :as io]
            [clojure.string :as str]))

(defn- rows [values] (mapv (fn [i v] [(str i) v]) (range) values))
(defn- tagged [label values] [label (mapv vector (range) values)])
(defn- vstr [xs] (str "[" (str/join "  " (map fmt xs)) "]"))
(defn- cls-bars [v] (mapv vector s/species v))
(defn- data [records k] (nth records (dec k)))
(defn- variance [xs] (let [m (avg xs)] (avg (map #(sq (- % m)) xs))))
(defn- loss [u v] (sum (map #(sq (- %1 %2)) u v)))
(defn- scale [x a] (mapv #(* a %) x))
(defn- scaled-values [xs] (mapv #(/ % 100.0) xs))
(defn- distribution [xs]
  (let [total (sum xs)] (if (pos? total) (scale xs (/ 1.0 total)) (vec (repeat (count xs) (/ 1.0 (count xs)))))))
(defn- heat [a]
  (let [limit (reduce max 1.0e-12 (map abs (mapcat identity a)))
        color (fn [x] (cond (zero? x) 0 (neg? x) (if (< x (* -0.5 limit)) 2 4)
                            :else (if (> x (* 0.5 limit)) 1 3)))]
    {:grid (mapv #(mapv color %) a) :cells (mapv #(mapv fmt %) a)
     :legend ["零" "较大正值" "较大负值" "较小正值" "较小负值"]}))
(defn- with-scores [pred y]
  {:metrics [["预测" (s/species (s/argmax pred))] ["实际" (s/species (s/argmax y))] ["平方误差和" (loss pred y)]]
   :bars (mapv vector s/species pred y) :legend ["分类器得分" "目标"]})
(def iris-data (s/split-iris 13))
(def fitted-iris (delay (n/train-iris {})))
(defn iris-model [x] (n/classify @fitted-iris x))
(def iris-test (delay (n/evaluate @fitted-iris (:test iris-data))))
(defn- feature [i] (dec i))
(defn- feature-group [k j] (mapv #(get-in % [:x j]) (filter #(= k (:class %)) s/iris)))
(defn- one-measure [x j value] (assoc x (feature j) value))
(defn- param-table [network]
  (let [sh (n/shapes network)]
    (into [["参数" "形状" "标量数" "初始方差"]]
          (map-indexed (fn [i shape] [(str "θ" i) (vstr shape) (reduce * shape) (fmt (s/he-var shape))]) sh))))

(def c13
  {:sections [[1 "150 朵花与四个测量值"] [9 "把类别编码成向量"]
              [18 "从输出层倒推分类器"] [26 "选择隐藏层与参数形状"]
              [33 "同一初值带来的对称性"] [42 "层间传播与数值稳定性"]
              [48 "随机权重的均值和方差"] [55 "从形状生成初始参数"]
              [61 "按类别留出测试集"] [67 "随机梯度下降训练鸢尾网络"]
              [72 "固定参数, 预测新花朵"]]
   :models
   [(lab 5 "逐类看四项测量的分布" "1 到 4 依次为萼片长、萼片宽、花瓣长、花瓣宽. 使用本机 scikit-learn 内置的 Fisher 鸢尾数据."
      [["测量列" 1 4 1 3]]
      (fn [[j]]
        (let [xs (mapv #(feature-group % (dec j)) (range 3))]
          {:metrics (mapv #(vector %1 (avg %2) "cm") s/species xs)
           :lines (mapv #(tagged %1 (sort %2)) s/species xs) :axes ["类内排序 (从 0 起)" (str (s/features (dec j)) " / cm")]
           :steps [["按品种分组" "三个品种各有 50 行. 同一条曲线从小到大排列, 横坐标不是采样时间."]
                   ["比较范围" (str "三组极差为 " (vstr (map #(- (reduce max %) (reduce min %)) xs)) " cm. 比较范围重叠有助于判断单个特征是否够用.")]]})))
    (lab 8 "把一条记录拆成 x 和 y" "选择真实样本行号. 书中第 7 个 Frame 的花瓣与萼片标签和标准数据列顺序互换, 此处以原始 CSV 列顺序为准."
      [["数据行" 1 150 1 1]]
      (fn [[k]] (let [{:keys [x class y]} (data s/iris k)]
        {:metrics [["类别" (s/species class)] ["类别索引" class] ["y" (vstr y)]]
         :bars (mapv vector s/features x) :legend ["测量值 / cm"]
         :steps [["读取输入" (str "四个连续量组成 " (vstr x) ". 这里不把目标类别放进输入.")]
                 ["读取标签" (str "第 " k " 行的目标类别为 " (s/species class) ". 仅调换两个列名不会改变数值, 但会改变对特征的解释.")]]})))
    (lab 12 "一个品种只有一个亮点" "移动索引, 观察 Kronecker 指示量怎样把一个类别写成稀疏向量."
      [["品种编号" 0 2 1 1]]
      (fn [[c]] (let [y (s/one-hot 3 c)]
        {:metrics [["品种" (s/species c)] ["分量和" (sum y)]] :bars (cls-bars y) :legend ["目标值"]
         :steps [["分配位置" (str "给三个类别分配 0、1、2, 当前编号 " c ".")]
                 ["编码" (str "位置 i 等于类别编号时写 1, 否则写 0. 得到 " (vstr y) ".")]]})))
    (lab 16 "从确定标签到有保留的判断" "将非目标类别平均分配剩余份额, 对照硬标签. 这是解释置信程度的示例, 不修改训练数据."
      [["目标类别" 0 2 1 0] ["给目标的份额" 0 100 1 100 "%"]]
      (fn [[c p]] (let [x (/ p 100.0) rest-score (/ (- 1.0 x) 2) u (assoc [rest-score rest-score rest-score] c x) y (s/one-hot 3 c)]
        {:metrics [["剩余各占" (pct rest-score)] ["平方距离" (loss y u)]]
         :bars (mapv vector s/species u y) :legend ["示例分配" "独热目标"]
         :steps [["百分数" (str p " ÷ 100 = " (fmt x) ".")]
                 ["守恒" (str "另两个位置各取 (1 − " (fmt x) ")/2. 当目标占满时, 就得到独热编码.")]]})))
    (lab 21 "猜错输出宽度会怎样" "改变分类器输出长度, 核对哪些预测可以直接与三个目标分量逐项相减."
      [["输出宽度" 1 7 1 3] ["批次大小" 1 24 1 8]]
      (fn [[w b]]
        {:metrics [["预测标量" (* b w)] ["目标标量" (* b 3)] ["形状" (if (= w 3) "匹配" "不匹配")]]
         :table [["轴" "预测" "目标"] ["样本" b b] ["品种" w 3]]
         :steps [["固定类别数" "每行目标都是三个数, 不随批次大小改变."]
                 ["对齐" (str "预测形状 [" b " " w "], 目标形状 [" b " 3]. " (if (= 3 w) "可以逐项求差." "必须调整输出层."))]]}))
    (lab 25 "三个得分怎样变成品种" "从书中 [0.2 0.7 0.1] 出发. ReLU 输出不保证总和为 1, 最高分仅表示分类决定."
      [["Setosa" 0 100 1 20 "%"] ["Versicolor" 0 100 1 70 "%"] ["Virginica" 0 100 1 10 "%"]]
      (fn [v] (let [u (scaled-values v) a (s/argmax u)]
        {:metrics [["预测" (s/species a)] ["最大值" (u a)] ["和" (sum u)]]
         :bars (cls-bars u) :legend ["输出值"]
         :steps [["选取最大位置" (str "argmax " (vstr u) " = " a ".")]
                 ["检查平局" "按书中从末端倒序扫描, 严格比较, 平局保留最大下标. 总和与置信度校准是另一个问题."]]})))
    (lab 29 "宽度增加一格的代价" "比较宽度为 2、6、8 时的标量数. 宽度是要试验的超参数."
      [["隐藏层宽度" 1 24 1 6]]
      (fn [[h]] (let [first-layer (* 5 h) second-layer (* 3 (inc h))]
        {:metrics [["第一层" first-layer] ["第二层" second-layer] ["总计" (+ first-layer second-layer)]]
         :lines [["参数总数" (points (range 1 25) #(+ 3 (* 8 %)))] ["当前宽度" [[h (+ first-layer second-layer)]]]]
         :axes ["隐藏宽度" "标量数"]
         :steps [["输入到隐藏层" (str h " 个神经元各有 4 个权重和 1 个偏置.")]
                 ["隐藏到输出层" (str "3 个神经元各有 " h " 个权重和 1 个偏置. 总数为 8h+3.")]]})))
    (lab 32 "堆叠两个 dense-block" "核对 W₁、b₁、W₂、b₂ 的形状和列数. 每层在加偏置后执行 ReLU."
      [["隐藏宽度" 1 16 1 6] ["批大小" 1 32 1 8]]
      (fn [[h b]] (let [net (n/iris-network h)]
        {:metrics [["输入" (vstr [b 4])] ["中间" (vstr [b h])] ["输出" (vstr [b 3])]]
         :table (param-table net)
         :steps [["连接条件" "第二层的输入长度等于第一层的输出宽度. 每个样本使用同一组权重."]
                 ["展平核对" (str "四个张量共含 " (n/size net) " 个数, 不乘上批大小.")]]})))
    (lab 38 "完全相同的神经元会学出什么" "令两个神经元各连接相同的下游权重. 打开一点初值扰动, 看同一损失的梯度是否还相同."
      [["共同权重" 0.1 1.0 0.1 0.2] ["第二个权重扰动" 0.0 0.5 0.01 0.0] ["输入" 1 5 1 2]]
      (fn [[w delta x]] (let [a (* w x) b (* (+ w delta) x) ga (* 2 x (- a 1)) gb (* 2 x (- b 1))]
        {:metrics [["输出差" (- b a)] ["梯度差" (- gb ga)]]
         :bars [["单元 1" a ga] ["单元 2" b gb]] :legend ["输出" "权重梯度"]
         :steps [["同一目标" "并列比较两个输入相同、各自目标为 1 的单元, 损失是两项平方差之和."]
                 ["同一步更新" (str "单个梯度为 2(wx−1)x. 此时梯度差为 2δx² = " (fmt (- gb ga)) ", 在完全对称的条件下相同初值会保持一致.")]]})))
    (lab 41 "让第一层学会作不同决定" "使用真实鸢尾输入, 对照常量权重与随机权重的六个神经元."
      [["样本行" 1 150 1 1] ["随机种子" 1 50 1 11]]
      (fn [[k seed]] (let [x (:x (data s/iris k)) w (first (s/init-theta seed [[6 4]]))
                         a (mapv #(max 0.0 (s/dot x %)) w) same (* 0.1 (sum x))]
        {:metrics [["点亮数" (count (filter pos? a))] ["随机输出方差" (variance a)]]
         :bars (mapv #(vector (str %) (a %) same) (range 6)) :legend ["随机初始化" "全部 0.1"]
         :steps [["常量权重" (str "每个隐藏单元都输出 0.1 × Σx = " (fmt same) ".")]
                 ["随机权重" "六行独立抽样的权重通常不相同, 负的加权和仍会被截断为 0."]]})))
    (lab 46 "一条路径上的放大与衰减" "每次把同一正权重乘到输入上. 单路径忽略了偏置和其他输入."
      [["权重 w" 0.5 1.5 0.05 1.1] ["层数" 2 30 1 12]]
      (fn [[w n]] (let [f #(Math/pow w %) a (f n)]
        {:metrics [["最终幅值" a] ["倍数" (if (> a 1) "放大" (if (< a 1) "衰减" "不变"))]]
         :lines [["wᵏ" (points (range (inc n)) f)] ["单位幅值" [[0 1] [n 1]]]] :axes ["层" "幅值"]
         :steps [["从 1 开始" "每层只做一次乘法, 权重为正, ReLU 不截断."]
                 ["连乘" (str "经过 " n " 层得到 " (fmt w) "^" n " = " (fmt a) ".")]]})))
    (lab 47 "沿同一路径把梯度传回来" "输出端传入梯度 1. 在不同深度读出反向传播还剩多少信号."
      [["局部导数" 0.4 1.4 0.05 0.8] ["观察层" 0 16 1 4]]
      (fn [[a i]] (let [f #(Math/pow a (- 16 %))]
        {:metrics [["还需经过" (- 16 i) "层"] ["该层梯度" (f i)] ["输入处梯度" (f 0)]]
         :lines [["链式法则" (points (range 17) f)] ["当前位置" [[i (f i)]]]] :axes ["所在层" "反向梯度"]
         :steps [["从右向左" "第 16 层视作输出, 回退一层就乘一次局部导数."]
                 ["累乘" (str "观察点的梯度为 " (fmt a) "^" (- 16 i) ". 若中途 ReLU 关闭, 这条路径的乘积会变为零.")]]})))
    (lab 51 "给 random-tensor 指定均值和方差" "固定同一组标准高斯样本, 改变中心和尺度. 经验统计量会波动."
      [["中心 c" -2.0 2.0 0.1 0.0] ["方差 v" 0.0 3.0 0.1 0.5] ["抽样数" 10 200 10 60]]
      (fn [[c v n]] (let [xs (s/random-tensor (java.util.Random. 13) c v [n])]
        {:metrics [["样本均值" (avg xs)] ["样本方差" (variance xs)] ["目标标准差" (Math/sqrt v)]]
         :lines [(tagged "抽样" xs) ["中心" [[0 c] [(dec n) c]]]] :axes ["抽样序号" "权重"]
         :steps [["尺度" "从标准正态抽取 z, 令 w=c+√v·z. 乘以标准差而不是方差."]
                 ["样本检查" (str "用分母 " n " 计算实际方差. 只有目标方差为 0 时所有样本都严格相同.")]]})))
    (lab 54 "为什么方差是 2/n" "在独立、零均值和对称输入假设下, 对比不同权重方差传播的二阶矩."
      [["输入长度" 1 64 1 4] ["方差分子" 1.0 3.0 0.1 2.0] ["深度" 1 15 1 8]]
      (fn [[n k d]] (let [v (/ k n) gain (* 0.5 v n)]
        {:metrics [["权重方差" v] ["每层增益" gain] ["二阶矩比例" (Math/pow gain d)]]
         :lines [["理论近似" (points (range (inc d)) #(Math/pow gain %))] ["2/n" [[0 1] [d 1]]]]
         :axes ["层数" "相对二阶矩"]
         :steps [["求和" "n 个独立权重项的二阶矩合计大致放大 n·v 倍, 前一层的激活二阶矩作为基数."]
                 ["截断" (str "对称分布经 ReLU 后剩下一半二阶矩. n·v/2 = " (fmt gain) ". 这是期望关系, 单次运行仍会波动.")]]})))
    (lab 57 "从一维形状生成零偏置" "偏置初始化不需要消耗随机抽样. 调整长度并让一个单元带上偏置作对照."
      [["层宽" 1 10 1 5] ["首项偏置" -2.0 2.0 0.1 0.0]]
      (fn [[m b]] (let [base (first (s/init-theta 13 [[m]])) a (assoc base 0 b)]
        {:metrics [["标量数" m] ["非零项" (count (remove zero? a))]]
         :bars (rows a) :legend ["偏置"]
         :steps [["查看形状" (str "shape = [" m "], 因此默认生成 " m " 个 0.")]
                 ["比较" (str "首项偏置改成 " (fmt b) " 时, 对应神经元的激活分界移到加权输入 " (fmt (- b)) ".")]]})))
    (lab 60 "检查 init-θ 的随机权重矩阵" "把第一层的输出长度和输入长度分开, 用颜色读出正负权重."
      [["行 m" 1 8 1 6] ["列 n" 1 6 1 4] ["种子" 1 50 1 11]]
      (fn [[m n seed]] (let [[w b] (s/init-theta seed [[m n] [m]])]
        (merge (heat w)
               {:metrics [["理论方差" (/ 2.0 n)] ["实际方差" (variance (mapcat identity w))] ["偏置和" (sum b)]]
                :steps [["解析形状" (str "每个单元接收 " n " 个输入. 递归对 " m " 行分别采样.")]
                        ["检查尺度" "改变行数并不改变单个单元的 fan-in, 因此不会直接改变目标方差."]]}))))
    (lab 64 "把三类花分别留出" "每个类别独立打乱, 再取相同数量作为测试样本. 这样不会把排在文件末端的一整个品种当成测试集."
      [["每类测试数" 1 20 1 5] ["切分种子" 1 50 1 13]]
      (fn [[k seed]] (let [{:keys [train test]} (s/split-iris seed k 0)]
        {:metrics [["训练集" (count train)] ["测试集" (count test)] ["留出比例" (pct (/ k 50.0))]]
         :table (into [["品种" "训练" "测试" "首个测试行"]]
                      (map-indexed (fn [i name] [name (- 50 k) k (inc (:id (test (* i k))))]) s/species))
         :steps [["分层抽样" (str "每个品种有 50 朵, 各自先留 " k " 朵.")]
                 ["核对" (str "训练 " (* 3 (- 50 k)) " 朵, 测试 " (* 3 k) " 朵, 行号无交集.")]]})))
    (lab 66 "训练、验证、测试的分工" "在原书划分上增加调参用的验证集. 选模型和报告最后结果用不同数据."
      [["每类验证数" 0 15 1 5] ["每类测试数" 1 15 1 5]]
      (fn [[v k]] (let [parts (s/split-iris 13 k v) [a b c] (map #(count (parts %)) [:train :validation :test])]
        {:metrics [["训练样本" a] ["测试分辨率" (pct (/ 1.0 c))]]
         :bars [["训练" a] ["验证" b] ["测试" c]] :legend ["记录数"]
         :steps [["保留测试集" (str "用 " a " 行更新参数, 测试集暂时封存.")]
                 ["选择配置" (if (pos? b) (str "用 " b " 行独立验证后再做最终测试.") "没有验证集时可在训练集内部交叉验证.")]]})))
    (lab 70 "跟踪一次真实的参数更新" "选择第一层权重. 用 1 条训练记录计算平方误差的反向梯度, 再预测一次."
      [["训练行" 1 135 1 1] ["权重序号" 0 23 1 0] ["步长 ×10⁻⁴" 1 10 1 2]]
      (fn [[i j k]] (let [model (n/initialize (n/iris-network) 11) record (data (:train iris-data) i)
                         {:keys [loss grads]} (n/differentiate model record) g (get-in grads [0 j])
                         ps (n/parameter-vectors model) a (get-in ps [0 j]) b (- a (* k 1e-4 g))
                         after (n/restore (n/iris-network) (assoc-in ps [0 j] b))]
        {:metrics [["梯度" g] ["更新前损失" loss] ["更新后损失" (:loss (n/differentiate after record))]]
         :bars [["原权重" a] ["只改此项" b]] :legend ["权重"]
         :steps [["前向与反向" (str "记录编号 " (inc (:id record)) ". 先求三项平方差之和, 再沿激活的路径传回偏导.")]
                 ["单坐标检查" (str "w ← " (fmt a) " − " (fmt (* k 1e-4)) " × " (fmt g) ". 关闭的 ReLU 可能给出零梯度.")]]})))
    (lab 71 "现场训练 4 → 6 → 3" "每次调整后, 在 JVM 上重新训练. 记录每 100 次更新时的训练损失. 首次试验固定切分种子 13, 展示种子 11 根据训练集准确率选取."
      [["迭代次数" 0 4000 100 2000] ["步长 ×10⁻⁴" 1 4 1 2] ["批大小" 1 8 1 8] ["初始种子" 1 80 1 11]]
      (fn [[revs k batch seed]]
        (let [history (volatile! []) observe (fn [i m] (vswap! history conj [i (:loss (n/evaluate m (:train iris-data)))]))
              m (n/train-iris {:revs revs :alpha (* 1e-4 k) :batch-size batch :seed seed :observe observe})
              acc (:accuracy (n/evaluate m (:train iris-data)))]
          {:metrics [["最终损失" (second (peek @history))] ["训练正确率" (pct acc)] ["使用样本次数" (* batch revs)]]
           :lines [["每样本平方误差 (训练集)" @history]] :axes ["更新次数" "平均平方误差和"]
           :steps [["初始化" (str "51 个参数, 权重为 He 初始化, 偏置为零. 固定初始化和抽样种子 " seed " 可复算.")]
                   ["随机梯度" (str "每步有放回抽取 " batch " 行, 对批内平方误差求和, 以 α = " (fmt (* k 1e-4)) " 更新. 死亡的输出单元可能使训练停滞. 后面的实验单独使用默认配置.")]]})))
    (lab 74 "把训练好的 θ 封进 model" "选一个留出样本, 查看固定模型的三个得分与真实独热标签."
      [["测试行" 1 15 1 1]]
      (fn [[i]] (let [{:keys [x y id]} (data (:test iris-data) i) pred (iris-model x)]
        (assoc (with-scores pred y) :steps
               [["输入" (str "CSV 第 " (inc id) " 行, x = " (vstr x) ".")]
                ["固定参数" (str "不再做任何训练, 只前向求值. 结果 " (vstr pred) ".")]]))))
    (lab 76 "花瓣长度改变, 判别会翻转吗" "固定其他三项, 扫描同一条记录的花瓣长度. 扫描产生的测量组合不一定存在于自然界."
      [["测试行" 1 15 1 7] ["花瓣长度" 1.0 7.0 0.1 4.5 "cm"]]
      (fn [[i x]] (let [base (:x (data (:test iris-data) i)) f #(iris-model (one-measure base 3 %))
                        out (f x) xs (linspace 1.0 7.0 61) ys (mapv f xs)]
        {:metrics [["预测" (s/species (s/argmax out))] ["最高分" (reduce max out)]]
         :lines (conj (mapv (fn [k] [(s/species k) (mapv #(vector %1 (%2 k)) xs ys)]) (range 3))
                      ["所选位置" [[x (reduce max out)]]]) :axes ["花瓣长 / cm" "网络输出"]
         :steps [["控制变量" (str "原始测量为 " (vstr base) ", 仅替换第 3 项.")]
                 ["找边界" "两条最高曲线相交时, argmax 可能切换. 横坐标远离训练范围时应谨慎解读."]]})))]})

;; Interlude 6. Validation is distinct from the fifteen final test records.
(def grid-data (s/split-iris 13 5 5))
(def grid-opts
  (vec (for [r [500 1000 2000 4000] a [0.0001 0.0002 0.0005] b [4 8 16]]
         {:revs r :alpha a :batch-size b :seed 11})))
(def grid-results
  (mapv (fn [opts]
          (delay (:accuracy (n/evaluate (n/train (n/iris-network) (:train grid-data) opts)
                                          (:validation grid-data))))) grid-opts))
(defn- guess [i] (get-in @iris-test [:predictions i]))
(defn- true-label [i] (get-in iris-data [:test i :y]))
(defn- hit [i] (s/class= (guess i) (true-label i)))
(def i06
  {:sections [[1 "每朵花都要过关吗"] [8 "给好模型定个标准"] [12 "从右向左寻找最大值"]
              [17 "把命中变成数字"] [21 "准确率能告诉我们什么"] [24 "列出超参数组合"]
              [30 "用验证集筛选"] [34 "找到合格组合就停下"]]
   :models
   [(lab 5 "逐朵核对" "切换留出的样本, 找到本次训练分错的那朵花." [["测试序号" 1 15 1 8]]
         (fn [[i]] (let [j (dec i) p (guess j) y (true-label j)]
                     (assoc (with-scores p y) :steps
                            [["输入" (vstr (:x (data (:test iris-data) i)))]
                             ["核对" (str "两行最大项的下标分别是 " (s/argmax p) " 和 " (s/argmax y) ".")]]))))
    (lab 9 "多错一朵的代价" "书中以超过 90% 为目标. 改变测试规模, 看允许的错误数."
         [["样本数" 5 100 1 15] ["目标" 50 99 1 90 "%"]]
         (fn [[k target]]
           (let [least (inc (quot (* k target) 100))]
             {:metrics [["至少答对" least] ["允许出错" (- k least)] ["刚过线" (pct (/ least k))]]
              :axes ["答对数" "准确率"] :lines [["准确率" [[0 0] [k 1]]] ["门槛" [[0 (* 0.01 target)] [k (* 0.01 target)]]]
                                            ["首次达标" [[least (/ (double least) k)]]]]
              :steps [["解不等式" (str "命中数 > " (fmt (* k 0.01 target)) ", 再取最小可行整数.")]
                      ["有限样本" (str "每多判对一朵, 准确率增加 " (pct (/ 1.0 k)) ".")]]})))
    (lab 12 "返回下标还是分值" "调整三个类别的分值, 观察下标从 0 开始." [["A" 0 100 1 20] ["B" 0 100 1 70] ["C" 0 100 1 10]]
         (fn [args] (let [p (scaled-values args) k (s/argmax p)]
                      {:metrics [["argmax" k] ["最大值" (p k)] ["类别" (s/species k)]]
                       :bars (cls-bars p) :legend ["得分"]
                       :steps [["读取" (vstr p)] ["解码" (str "取索引 " k " 处的标签, 不要求分值之和是 1.")]]})))
    (lab 16 "并列时谁留下" "把第 0 项调到与第 2 项相等. 再调高一点." [["左端" 0 10 1 8] ["中间" 0 10 1 2] ["右端" 0 10 1 8]]
         (fn [v]
           (let [best (reductions #(if (> (v %2) (v %1)) %2 %1) [2 1 0])]
             {:metrics [["保留位置" (last best)] ["并列数" (count (filter #{(reduce max v)} v))]]
              :table (into [["扫描位置" "本项得分" "当前最佳位置"]] (map vector [2 1 0] (reverse v) best))
              :steps [["起点" "先保留最右边的位置 2."] ["严格比较" "向左遇到更大的分数才替换. 相等时上一轮的下标仍然有效."]]})))
    (lab 18 "class= 的两次查找" "把同一预测和三个标签轮流比较." [["样本" 1 15 1 10] ["对照标签" 0 2 1 1]]
         (fn [[i k]] (let [p (guess (dec i)) y (s/one-hot 3 k)]
                       (assoc (with-scores p y) :metrics [["预测下标" (s/argmax p)] ["指定下标" k] ["class=" (s/class= p y)]]
                              :steps [["构造对照" (str "此处手工指定 " (vstr y) ".")]
                                      ["记数" "只比较两个最大值所在的位置, 相同记 1, 其余记 0."]]))))
    (lab 20 "边读边统计" "样本按种类分组. 为什么只看前五条很乐观?" [["已读样本" 1 15 1 15]]
         (fn [[k]] (let [a (mapv hit (range k))]
                     {:metrics [["累计正确" (sum a)] ["当前准确率" (pct (avg a))]]
                      :lines [["累计命中率" (points (range 1 (inc k)) #(avg (take % a)))]] :axes ["样本数" "累计比例"]
                      :steps [["逐项比较" (vstr a)] ["取均值" (str "命中总数除以 " k ". 前缀可能缺少整个类别.")]]})))
    (lab 22 "错认成哪一类" "选择实际品种, 对照混淆矩阵的同一行. 横向是预测品种." [["实际品种" 0 2 1 2]]
         (fn [[i]] (let [a (:confusion @iris-test) r (a i)]
                     {:metrics [["真实类别" (s/species i)] ["召回率" (pct (/ (r i) (sum r)))] ["总准确率" (pct (:accuracy @iris-test))]]
                      :table (into [(into ["真 / 预测"] s/species)] (map #(into [%1] %2) s/species a))
                      :steps [["按行看" (str (s/species i) " 的去向依次是 " (vstr r) ".")]
                              ["沿对角线" "把对角线的三个计数相加除以 15. 书中的全对结果会随数据划分和初始权重改变."]]})))
    (lab 29 "展开网格" "按嵌套循环生成 4 × 3 × 3 种设置. 最内层的批量最先改变." [["组合编号" 1 36 1 5]]
         (fn [[i]] (let [{:keys [revs alpha batch-size]} (data grid-opts i)]
                     {:metrics [["迭代" revs] ["步长" alpha] ["批量" batch-size]]
                      :table (into [["编号" "迭代" "步长" "批量"]]
                                   (for [j (range (max 1 (- i 2)) (min 37 (+ i 3))) :let [r (data grid-opts j)]]
                                     [(str (if (= i j) "→ " "") j) (:revs r) (:alpha r) (:batch-size r)]))
                      :steps [["笛卡尔积" "每选定一档迭代次数, 都要列出 9 对步长和批量."] ["成本" (str "本次将抽样 " (* revs batch-size) " 次.")]]})))
    (lab 32 "合格谓词" "每组设置重新训练, 留出 15 朵验证, 另有 15 朵测试在此完全不用." [["组合编号" 1 36 1 23] ["门槛" 60 100 1 90 "%"]]
         (fn [[j t]] (let [a @(data grid-results j) lim (* 0.01 t)]
                       {:metrics [["验证准确率" (pct a)] ["通过" (if (> a lim) "是" "否")]]
                        :bars [["验证" a] ["门槛" lim]] :legend ["准确率"]
                        :steps [["本次设置" (pr-str (data grid-opts j))] ["判定" "good-enough? 使用严格大于. 门槛设为 100% 时必然失败."]]})))
    (lab 37 "先到先得的代价" "调换搜索顺序, 比较首个合格设置和实际训练次数." [["门槛" 60 100 1 90 "%"] ["倒序" 0 1 1 0] ["预算" 1 36 1 16 "组"]]
         (fn [[t rev k]]
           (let [order (vec (take k (if (pos? rev) (reverse (range 36)) (range 36))))
                 ok? #(> (* % 100) t) results (atom [])
                 match (s/grid-search ok? order (fn [i] (let [a @(grid-results i)] (swap! results conj a) a)))]
             {:metrics [["尝试次数" (count @results)] ["首个达标编号" (if match (inc (:settings match)) "尚无")]]
              :axes ["第几次尝试" "验证准确率"]
              :lines [["验证" (mapv vector (range 1 37) @results)] ["门槛" [[1 (* 0.01 t)] [k (* 0.01 t)]]]]
              :steps [["返回值" (if match (pr-str (grid-opts (:settings match))) "本轮预算内没有达标的组合.")]
                      ["停止规则" "一旦通过就不再训练后续组合. 这能节省时间, 也会漏掉更优设置."]]})))]})

;; Interlude 7. Use horizontal segments to draw a rectangular pulse without interpolation.
(defn- stairs [title xs]
  (let [n (double (count xs))]
    [title (vec (mapcat (fn [i v] [[(/ i n) v] [(/ (inc i) n) v]]) (range) xs))]))
(defn- letter [i] (str (s/alphabet i) "  " (s/codes i)))
(defn- choose-letter [i] ["字母序号" 0 25 1 i "a=0"])
(defn- impulses [& positions] (mapv #(if (contains? (set positions) %) 1 0) (range 16)))
(def impulse (impulses 3))
(def endpoints (impulses 0 15))
(def inner (impulses 1 14))
(def noisy-y [0.05 1.2 0.96 -0.03 1.1 0.09 1.0 0.9 -0.02 1.1 1.2 0.2 -0.01 -0.04 0.1 0.08])
(defn- noise [x level seed] (s/noisy (java.util.Random. seed) x (/ level 100.0)))
(defn- offset [i start] (min start (- 16 (count (s/pulse i)))))
(defn- read-fit [file]
  (let [e (edn/read-string (slurp (io/resource (str "learner/morse-" file ".edn"))))
        model (n/restore (n/morse-network (:skip? e)) (:parameters e))]
    (assoc e :model model :test (n/evaluate model (s/morse-set 1512 16 0.08)))))
(def morse-models [(delay (read-fit "fcn")) (delay (read-fit "skip"))])
(defn- model-at [k] (:model @(morse-models k)))
(defn- strongest [v] (take 5 (sort-by #(v %) > (range 26))))
(defn- top-bars [v] (mapv #(vector (s/alphabet %) (v %)) (strongest v)))
(defn- runs [xs] (str/join ", " (map #(str (fmt (first %)) " × " (count %)) (partition-by identity xs))))
(def i07
  {:sections [[1 "用明灭发出字母"] [9 "光强如何变成电压"] [16 "把 y 画在一秒内"] [21 "每段取一个数"]
              [26 "时间轴与张量的秩"] [32 "同一时刻的多个通道"] [39 "晚一点开始"] [42 "噪声和接收机"]]
   :models
   [(lab 7 "点与划的时钟" "a 是点划, b 是划点点点. 改变长划的时值, 比较发送时间."
         [(choose-letter 1) ["划的时值" 2 5 1 3 "格"]]
         (fn [[i d]]
           (let [xs (vec (apply concat (interpose [0] (map #(repeat (if (= % \.) 1 d) 1) (s/codes i)))))]
             {:metrics [["电码" (letter i)] ["点亮" (sum xs) "格"] ["码内间隔" (- (count xs) (sum xs)) "格"]]
              :bars (rows xs) :legend ["灯亮为 1"]
              :steps [["计时" "一格表示一点, 符号之间插入一格黑暗. 此处不含首尾等待."]
                      ["加总" (str "从第一次亮到最后一次灭, 合计 " (count xs) " 格.")]]})))
    (lab 8 "一秒钟够发哪些字母" "按一划三格计算, 观察最慢的字母何时能送完." [["时间预算" 1 16 1 13 "格"]]
         (fn [[k]]
           (let [lengths (mapv #(count (s/pulse %)) (range 26)) ok (filter #(<= (lengths %) k) (range 26))]
             {:metrics [["能发完" (count ok) "个"] ["最长电码" (apply max lengths) "格"]]
              :bars (mapv vector s/alphabet lengths) :legend ["总时长"]
              :steps [["累加" "点数加三倍划数, 再加符号数减一."] ["可发送" (str/join "  " (map s/alphabet ok))]]})))
    (lab 15 "从闪光到电压" "在一秒内发 a. 调节光电转换增益和暗电压, 观察高低电平." [(choose-letter 0) ["增益" 10 200 5 100 "%"] ["暗电压" 0 50 5 0 "mV"]]
         (fn [[i g b]] (let [f #(+ (* 0.01 % g) (* 0.001 b)) x (mapv f (s/signal i))]
                       {:metrics [["字母" (letter i)] ["低电平" (f 0) "V"] ["高电平" (f 1) "V"]]
                        :axes ["秒" "伏特"] :lines [(stairs "理想传感器" x)]
                        :steps [["换算" "伏特值 = 暗电压 + 增益 × 灯的开关状态."] ["示意" "用阶跃近似光电传感器响应, 忽略上升和下降时间."]]})))
    (lab 17 "解开 y 的四个符号" "把时间指针从头移到尾, 区分起始等待和码内停顿." [["时间格" 0 15 1 5]]
         (fn [[t]] (let [x (s/signal 24)]
                    {:metrics [["编码" (letter 24)] ["时刻" (/ (+ t 0.5) 16) "s"] ["采样值" (x t)]]
                     :axes ["秒" "电平"] :lines [(stairs "y" x) ["选中" [[(/ (+ t 0.5) 16) (x t)]]]]
                     :steps [["读亮段" "从第 1 格起依次亮 3, 1, 3, 3 格. 每两个亮段之间灭一格."]
                             ["逐段记数" (runs x)]]})))
    (lab 23 "中点采样" "减少采样点数, 看哪些短闪光会从数据里消失." [(choose-letter 24) ["采样数" 2 32 1 16]]
         (fn [[i k]]
           (let [x (s/signal i) y (s/sample-midpoints x k)]
             {:metrics [["字母" (letter i)] ["间隔" (/ 1000.0 k) "ms"] ["采到亮灯" (sum y) "次"]]
              :axes ["秒" "电压"] :lines [(stairs "电压" x) ["样本" (mapv vector (map #(/ (+ % 0.5) k) (range k)) y)]]
              :steps [["时刻" "第 i 个采样时刻是 (i + 0.5) / N 秒."] ["采样值" (vstr y)]]})))
    (lab 25 "从 16 格张量读回字母" "调节分辨率, 寻找采样结果完全相同的字母." [(choose-letter 24) ["分段数" 1 16 1 16]]
         (fn [[i k]]
           (let [sample #(s/sample-midpoints (s/signal %) k) y (sample i)
                 same (filter #(= y (sample %)) (range 26))]
             (merge (heat [(mapv int y)])
                    {:metrics [["输入" (letter i)] ["兼容字母" (count same)]]
                     :steps [["相同序列" (str/join ", " (map s/alphabet same))]
                             ["信息损失" "若多个字母采样后完全相同, 单凭这组输入无法唯一解码. 这里固定起点."]]}))))
    (lab 27 "把重复的 0 和 1 折叠" "默认四灭四亮, 重复两次. 改变周期后观察末尾的短段." [["灭" 1 8 1 4 "格"] ["亮" 1 8 1 4 "格"]]
         (fn [[off on]] (let [x (vec (take 16 (cycle (concat (repeat off 0) (repeat on 1)))))]
                          (merge (heat [x])
                                 {:metrics [["长度" 16] ["连续段" (count (partition-by identity x))] ["亮灯占比" (pct (avg x))]]
                                  :steps [["缩写" (runs x)] ["还原" "每一段按次数展开, 按时间顺序串接成 16 项."]]}))))
    (lab 36 "逐时刻配对 s 和 t" "固定时间格, 同时读取两个传感器. 再把 s 的脉冲挪到边上." [["时间格" 0 15 1 0] ["s 的亮点" 0 15 1 3]]
         (fn [[j pos]] (let [x (impulses pos) y (s/zip-signals x endpoints)]
                         (merge (heat [x endpoints])
                                {:metrics [["形状" "[16 2]"] ["选中向量" (vstr (y j))]]
                                 :steps [["图例" "为便于沿时间阅读, 上行为 s, 下行为 t, 每列对应一个时间格."]
                                         ["配对" (str "取列 " j ", 得到 " (vstr (y j)) ".")]]}))))
    (lab 38 "第三路输入改变哪一维" "加入边缘向内缩一格的 u, 逐段看新的时间序列." [["深度" 1 3 1 3] ["时间格" 0 15 1 1]]
         (fn [[d t]] (let [xs (subvec [impulse endpoints inner] 0 d) y (apply s/zip-signals xs)]
                       (merge (heat xs)
                              {:metrics [["时间格数" (count y)] ["每格深度" d] ["标量总数" (* d 16)]]
                               :steps [["取样" (str "第 " t " 格是 " (vstr (y t)) ".")]
                                       ["两个维度" "图中一行一个通道. 底层张量按时间在外, 通道在内存储."]]}))))
    (lab 40 "同一封电报, 不同起点" "把 a 从第 1 格平移到第 4 格, 然后越过边界." [(choose-letter 0) ["右移" -3 15 1 3 "格"]]
         (fn [[i k]] (let [x (s/signal i) y (s/shift x k)]
                       (merge (heat [x y])
                              {:metrics [["编码" (letter i)] ["丢失亮格" (- (sum x) (sum y))] ["逐格平方距离" (loss x y)]]
                               :steps [["平移" "下行第 t 格读取上行第 t−位移 格, 窗外补 0."]
                                       ["不变性" "完整电码平移后仍应指向同一标签. 越界截断则可能改变含义."]]}))))
    (lab 44 "让传感器带上噪声" "固定噪声种子, 提高标准差. 观察 0.5 V 的阈值何时判错." [(choose-letter 0) ["标准差" 0 80 1 8 "×0.01 V"] ["种子" 1 99 1 14]]
         (fn [[i level seed]] (let [x (s/signal i) y (noise x level seed) binary (mapv #(if (> % 0.5) 1 0) y)]
                               {:metrics [["翻转格数" (loss binary x)] ["实测均方噪声" (/ (loss x y) 16)]]
                                :lines [(tagged "理想" x) (tagged "测量" y) ["判决线" [[0 0.5] [15 0.5]]]] :axes ["时格" "电压"]
                                :steps [["模拟" "在每个采样点加独立高斯噪声, 作为本地实验模型."] ["阈值化" (vstr binary)]]})))
    (lab 45 "逐项检查书中的带噪 y" "比较示例读数和第 25 帧的理想波形. 试试改变判决阈值." [["阈值" 0 125 5 50 "×0.01 V"]]
         (fn [[th]] (let [x (s/signal 24) y (mapv #(if (> (* 100 %) th) 1 0) noisy-y)
                         misses (filter #(not (== (x %) (y %))) (range 16))]
                     {:metrics [["差异格数" (count misses)] ["最小测量" (reduce min noisy-y)] ["最大测量" (reduce max noisy-y)]]
                      :lines [(tagged "理想 y" x) (tagged "原读数" noisy-y) (tagged "判决" y)] :axes ["时格" "电平"]
                      :steps [["差异下标" (vstr misses)] ["对齐" "两组数据在多处开关位置也不同. 应同时考虑起点与时长差异."]]})))
    (lab 46 "把闪光送进接收机" "试用第 15 章的残差网络. 起点自动限制在完整电码能放下的范围." [(choose-letter 24) ["起点" 0 15 1 2] ["噪声" 0 50 1 8 "×0.01 V"]]
         (fn [[i j level]] (let [start (offset i j) x (noise (s/signal i start) level 99) p (n/classify (model-at 1) (s/preprocess x))]
                             {:metrics [["发送" (letter i)] ["实际起点" start] ["接收" (letter (s/argmax p))]]
                              :bars (top-bars p) :legend ["前五个得分"]
                              :steps [["输入" (vstr x)] ["解码" "按书中码表生成样本, 用随机平移和高斯噪声训练. 26 个输出中最高者胜出, 分值无需相加为 1."]]})))]})

;; Chapter 14. The small examples use the direct vector implementation, so each
;; cell can also be rebuilt from the exact window displayed beside it.
(def detector [0 1 0])
(def pair-bank [[0 2 1] [1 2 -1]])
(def st (s/zip-signals impulse endpoints))
(def st-bank [[[0 0] [0 1] [0 0]]
              [[0 0] [1 0] [0 0]]
              [[0 1] [1 0] [0 0]]
              [[0 0] [1 0] [1 0]]])
(defn- transpose [x] (apply mapv vector x))
(defn- matrix-str [x] (str/join " " (map vstr x)))
(defn- overlap-lab [source pos w]
  (let [overlap (subvec source pos (+ pos 3)) mul (mapv * overlap w)]
    {:metrics [["起点" pos] ["中心" (inc pos)] ["点积" (s/dot overlap w)]]
     :bars (mapv #(vector (str (+ pos %)) (overlap %) (w %) (mul %)) (range 3))
     :legend ["窗口" "滤波器" "逐项积"]
     :steps [["截取" (str "取 s[" pos ".." (+ pos 2) "] = " (vstr overlap) ".")]
             ["收缩" (str (vstr mul) " 各项相加, 得 " (fmt (sum mul)) ".")]]}))
(def c14
  {:sections [[1 "在长信号里找一个点"] [9 "滤波器与局部点积"] [18 "向右滑动, 找到峰值"]
              [25 "有效相关为什么会缩短"] [31 "两端补零"] [36 "对齐之后再相关"] [42 "边缘是怎样的特征"]
              [48 "一次使用多个滤波器"] [54 "把各路结果按时间合并"] [59 "输入与输出深度"]
              [64 "逐通道相乘, 逐时间求和"] [70 "多通道相关与批处理"]]
   :models
   [(lab 7 "位置变了, 字母呢" "让单个点从左端移到右端. 和固定起点的模板比较."
         [["亮点位置" 0 15 1 3] ["模板位置" 0 15 1 0]]
         (fn [[i j]]
           (let [x (impulses i) ref (impulses j)]
             (merge (heat [x ref])
                    {:metrics [["电码" (letter 4)] ["固定点积" (s/dot x ref)] ["位移" (- i j)]]
                     :steps [["上下比较" "上行是实际收到的信号, 下行是固定模板. 两个点都只持续一格."]
                             ["为什么要扫描" "只要两点错开, 对整段做一次点积就得 0. 改在多个位置比较可以找到它."]]}))))
    (lab 11 "奇数长度的好处" "改变窗口半径, 验证中心系数始终是唯一的 1." [["半径" 0 7 1 1] ["中心增益" -3 3 1 1]]
         (fn [[r gain]]
           (let [m (inc (* 2 r)) w (assoc (vec (repeat m 0)) r gain)]
             {:metrics [["滤波器长度" m] ["中心下标" r] ["两侧各留" r "格"]]
              :bars (rows w) :legend ["系数"]
              :steps [["构造" (str "m = 2 × " r " + 1, 得 " (vstr w) ".")]
                      ["效果" "左右两侧权重全为 0. 当前输出只依赖正中那一格和增益."]]})))
    (lab 14 "三格重叠, 一次点积" "从位置 0 开始. 让不同位置的光点进入窗口." [["窗口起点" 0 13 1 0] ["亮点位置" 0 15 1 3]]
         (fn [[i p]] (overlap-lab (impulses p) i detector)))
    (lab 19 "光点已经进来了, 为什么还是零" "默认亮点落在最右格. 给右端权重一个非零值." [["窗口起点" 0 13 1 1] ["右端权重" -2 2 1 0]]
         (fn [[i w]] (overlap-lab impulse i [0 1 w])))
    (lab 21 "扫描到第三次" "增加扫描次数. 点积第一次非零时, 窗口起点和脉冲下标差多少?" [["扫描次数" 1 14 1 3] ["脉冲位置" 1 14 1 3]]
         (fn [[k j]] (let [out (subvec (s/valid (impulses j) detector) 0 k)]
                       {:metrics [["已扫窗口" k] ["本次点积" (peek out)] ["峰值位置" (if (pos? (sum out)) (s/argmax out) "未发现")]]
                        :bars (rows out) :legend ["各窗口点积"]
                        :steps [["扫描范围" (str "窗口起点 0 到 " (dec k) ", 最后一次读取下标 " (dec k) " 到 " (inc k) ".")]
                                ["命中条件" (str "滤波器中间权重是 1. 故起点必须为 " (dec j) ".")]]})))
    (lab 26 "最后一扇合法窗口" "把滤波器拉长到接近输入长度, 顺手验证 n−m+1." [["源长度 n" 9 30 1 16] ["滤波器 m" 1 9 1 3]]
         (fn [[len m]]
           (let [last-start (- len m) xs (vec (repeat len 1)) v (s/valid xs (vec (repeat m 1)))]
             {:metrics [["最后起点" last-start] ["实际输出长度" (count v)] ["减少" (dec m)]]
              :bars [["源信号" len] ["输出" (count v)] ["被减去" (dec m)]] :legend ["长度"]
              :steps [["最后一个窗口" (str "从 " last-start " 到 " (dec len) ", 正好占满末尾.")]
                      ["别漏掉起点 0" (str len " − " m " + 1 = " (count v) ".")]]})))
    (lab 28 "响应往左偏了几格" "让光点处于内部, 把有效相关的起点换回原信号坐标." [["半径" 1 5 1 1] ["光点" 5 10 1 5]]
         (fn [[r j]] (let [x (impulses j) w (s/window (impulses 7) (inc (* 2 r)) 7) y (s/valid x w)]
                       {:metrics [["输出峰值下标" (s/argmax y)] ["原信号下标" (+ r (s/argmax y))] ["偏移量" r]]
                        :lines [(tagged "输入" x) (tagged "按起点编号" y)] :axes ["下标" "数值"]
                        :steps [["用起点编号" "输出中的 i 对应输入的 i 到 i+2r, 中心在 i+r."]
                                ["还原" (str (s/argmax y) " + " r " = " j ".")]]})))
    (lab 31 "为什么两个端点都不见了" "把亮点从两端向内移动. 对比完全重叠和补零两种输出." [["向内" 0 7 1 0 "格"] ["半径" 1 5 1 1]]
         (fn [[k r]]
           (let [x (impulses k (- 15 k)) w (s/window (impulses 7) (inc (* 2 r)) 7)
                 a (s/valid x w) b (s/correlate-1 x w)]
             {:metrics [["有效相关命中" (sum a)] ["补零命中" (sum b)] ["有效长度" (count a)]]
              :lines [["有效相关" (mapv vector (range r 16) a)] (tagged "补零相关" b)] :axes ["中心下标" "点积"]
              :steps [["可用中心" (str "完整窗口只覆盖中心 " r " 至 " (- 15 r) ".")]
                      ["端点" "若让中心从 0 到 15, 越界的部分可以用 0 代替."]]})))
    (lab 34 "补零以后多了多少窗口" "让滤波器越过两端. 成对比较补几格与输出长度."
         [["半径 r" 1 5 1 1] ["每侧补零 p" 0 5 1 1]]
         (fn [[r p]]
           (let [z (repeat p 0) x (vec (concat z endpoints z)) w (s/window (impulses 7) (inc (* 2 r)) 7) y (s/valid x w)]
             {:metrics [["输入加补零" (count x)] ["输出" (count y)] ["与输入等长" (if (= 16 (count y)) "是" "否")]]
              :bars (rows y) :legend ["输出"]
              :steps [["计算" (str "16 + 2p − (2r + 1) + 1 = " (count y) ".")]
                      ["等长条件" "步幅为一且核长为奇数时, 取 p = r 即可让输入输出长度相同."]]})))
    (lab 37 "负起点的窗口" "左边界的起点是 −1. 把中心移动到最后一格, 看另一端如何补零." [["中心" 0 15 1 0]]
         (fn [[j]]
           (let [x (s/window endpoints 3 j)]
             {:metrics [["起点" (dec j)] ["终点" (inc j)] ["响应" (s/dot x detector)]]
              :table (into [["下标" "来源" "值" "权重" "乘积"]]
                           (for [i (range 3) :let [t (+ j i -1)]] [t (if (< -1 t 16) "源" "补零") (x i) (detector i) (* (x i) (detector i))]))
              :steps [["定位" (str "窗口 " (vstr x) ".")] ["对齐" "输出下标始终取窗口中心, 两端也各有一个对应值."]]})))
    (lab 40 "反复相关会怎样" "用三点平均核逐次平滑, 比较脉冲扩散和边缘流失." [["层数" 1 6 1 2] ["脉冲位置" 0 15 1 3]]
         (fn [[k j]] (let [x (impulses j) kernel (vec (repeat 3 (/ 1.0 3))) ys (take (inc k) (iterate #(s/correlate-1 % kernel) x))
                         y (last ys)]
                     {:metrics [["各层长度" (count y)] ["末层总和" (sum y)] ["末层峰值" (apply max y)]]
                      :lines [(tagged "输入" x) (tagged "第一层" (second ys)) (tagged "最后一层" y)] :axes ["时格" "电平"]
                      :steps [["连用" "每个输出是当前位置及左右一格的平均, 再把这个输出交给下一层."]
                              ["观察" "每过一层传播半径扩大一格. 到达边界后, 一部分数值落到保留范围外."]]})))
    (lab 43 "上升沿探测器" "让后一个读数减去前一个. 翻转符号后再看负峰." [(choose-letter 0) ["方向" 0 1 1 0 "0 上升 · 1 下降"] ["噪声" 0 30 1 0 "×0.01 V"]]
         (fn [[i dir level]] (let [x (noise (s/signal i) level 5) w (if (zero? dir) [-1 1 0] [1 -1 0])
                                  y (s/correlate-1 x w)]
                              {:metrics [["电码" (letter i)] ["最大响应" (apply max y)] ["强响应数" (count (filter #(> % 0.5) y))]]
                               :axes ["时间格" "响应"] :lines [(tagged "接收" x) (tagged "差分" y)]
                               :steps [["系数" (vstr w)] ["检测" "用 0.5 作为示范门槛. 相邻读数近似相等时会抵消, 锐利变化留下峰值."]]})))
    (lab 47 "信号和标签为什么不一样长" "换一个发送字母, 只移动起点, 看标签是否跟着变." [(choose-letter 1) ["起点" 0 15 1 1]]
         (fn [[i p]] (let [j (offset i p) y (s/one-hot 26 i)]
                       {:metrics [["电码" (letter i)] ["实际起点" j] ["目标下标" (s/argmax y)]]
                        :bars (mapv vector s/alphabet y) :legend ["类别目标"]
                        :steps [["输入" (vstr (s/signal i j))]
                                ["类别" "起点按完整发送的最长可用延迟截断. 输入由 16 个时间格组成, 输出 26 项由字母表决定."]]})))
    (lab 52 "把滤波器叠成一组" "调节核宽和滤波器数量. 每一行来自相同种子的随机初始化." [["滤波器 b" 1 6 1 2] ["半径" 1 4 1 1] ["种子" 1 100 1 16]]
         (fn [[b r seed]]
           (let [m (inc (* 2 r)) bank (first (s/init-theta seed [[b m]]))]
             (merge (heat bank)
                    {:metrics [["权重形状" (str [b m])] ["参数数" (* b m)] ["每格输出" b]]
                     :steps [["读图" "每一行是一条独立的滤波器, 同一行的权重在每一个时间格重用."]
                             ["输出" (str "输入长 16, 补零后输出包含 " (* 16 b) " 个标量.")]]}))))
    (lab 57 "两个核对同一个点的响应" "复算原例, 再单独调整第二个核的末端系数. 哪个位置最先变化?"
         [["点的位置" 0 15 1 3] ["第二个核的末项" -3 3 1 -1]]
         (fn [[j w]] (let [x (impulses j) bank (assoc-in pair-bank [1 2] w)
                          [a b] (map #(s/correlate-1 x %) bank)]
                      {:metrics [["源脉冲" j] ["第一路总和" (sum a)] ["第二路总和" (sum b)]]
                       :lines [(tagged "源" x) (tagged "第一路" a) (tagged "第二路" b)] :axes ["时间格" "点积"]
                       :steps [["系数" (matrix-str bank)]
                               ["先后" "从左向右移动时, 滤波器最右端先碰到脉冲, 所以先看到最右端系数."]]})))
    (lab 58 "两条结果拼成一条有深度的信号" "按时间取列, 查看同一时刻的两个分量." [["时间格" 0 15 1 2]]
         (fn [[j]] (let [a (mapv #(s/correlate-1 impulse %) pair-bank) y (apply s/zip-signals a)]
                     (merge (heat a)
                            {:metrics [["拼接前" "[2 16]"] ["拼接后" "[16 2]"] ["所选时刻" (vstr (y j))]]
                             :steps [["图上按行" "两行各有 16 个标量, 分别来自一个滤波器."]
                                     ["数据按列" (str "拼接时第 " j " 列转为下层的一次输入, 其深度为 2.")]]}))))
    (lab 62 "让形状跟着实际运算走" "调节 d 和 b, 找出输出中哪一个维度不再出现." [["时间长 n" 4 16 1 16] ["深度 d" 1 6 1 2] ["滤波器 b" 1 8 1 4] ["半径" 1 3 1 1]]
         (fn [[len d b r]] (let [m (inc (* 2 r)) [x w] (s/init-theta 17 [[len d] [b m d]]) y (s/correlate x w)]
                             {:metrics [["实际输出" (str [(count y) (count (first y))])] ["点积中的乘项" (* m d)]]
                              :table [["对象" "形状" "标量数"] ["源" (str [len d]) (* len d)] ["核组" (str [b m d]) (* b m d)]
                                      ["响应" (str [len b]) (* len b)]]
                              :steps [["收缩" "每个窗口和一个滤波器都含 m 行 d 列, 全部配对相乘再求和."]
                                      ["保留" "输出的时间长度由源决定, 深度由滤波器数量决定."]]})))
    (lab 64 "拆开四个二通道核" "第一列看 s, 第二列看 t. 换一个核, 找到它选中的通道和相对时刻." [["滤波器" 1 4 1 1] ["中心" 0 15 1 0]]
         (fn [[i j]]
           (let [w (data st-bank i) x (s/window st 3 j)]
             (merge (heat w)
                    {:metrics [["形状" "[3 2]"] ["非零权重" (sum (flatten w))] ["响应" (get-in (s/correlate st [w]) [j 0])]]
                     :steps [["读图" "三行对应左邻, 当前, 右邻. 两列依次接 s 和 t."]
                             ["实际窗口" (matrix-str x)]]}))))
    (lab 69 "先沿通道点积, 再沿窗口求和" "复算起点 −1 的第一项. 换核或移动位置, 看每一项来自哪里."
         [["核序号" 1 4 1 1] ["窗口起点" -1 14 1 -1]]
         (fn [[i j]]
           (let [x (s/window st 3 (inc j)) w (data st-bank i) partials (mapv s/dot x w)]
             {:metrics [["中心" (inc j)] ["三个点积" (vstr partials)] ["总和" (sum partials)]]
              :table (into [["位置" "源向量" "系数" "行点积"]]
                           (mapv vector (range j (+ 3 j)) (map vstr x) (map vstr w) partials))
              :steps [["内层" "长度为 2 的向量两两配对, 每个时间格产生一个标量."]
                      ["外层" (str "把三项相加 = " (fmt (sum partials)) ", 与整组相关的对应项相同.")]]})))
    (lab 72 "从两条输入得到四列特征" "比较四路的非零位置, 读出某个时间格完整的四维向量." [["时格" 0 15 1 3] ["s 的亮点" 0 15 1 3]]
         (fn [[j p]] (let [y (s/correlate (s/zip-signals (impulses p) endpoints) st-bank)]
                       (merge (heat (transpose y))
                              {:metrics [["结果" "[16 4]"] ["本格输出" (vstr (y j))]]
                               :steps [["逐行看" "图中从上到下对应四个滤波器. 前两行分别取出 t 和 s."]
                                       ["检查相加" "第三路读取当前 s 和左邻 t, 第四路读取当前及右邻 s."]]}))))
    (lab 76 "把相关扩展到整批" "固定权重, 一次接收多条信号. 选择一个通道比较不同样本." [["批量" 1 8 1 4] ["查看通道" 1 4 1 2]]
         (fn [[batch b]]
           (let [inputs (mapv #(s/zip-signals (impulses %) endpoints) (range batch)) out (mapv #(s/correlate % st-bank) inputs)]
             (merge (heat (mapv #(mapv (fn [row] (row (dec b))) %) out))
                    {:metrics [["输入" (str [batch 16 2])] ["权重" "[4 3 2]"] ["输出" (str [batch 16 4])]]
                     :steps [["扩展" "每个样本第一通道的脉冲位置依次右移一格. 对它们应用同一个核组."]
                             ["切片" "图中每行对应一个样本, 每列一个时格. 样本之间不做点积."]]}))))]})


;; Chapter 15. The two rows from Frames 17 and 18 describe individual times.
;; Examples using many copies of those rows are explicitly hypothetical.
(def peak-q [0.1 0.0 0.2 0.0 0.1 0.0 0.1 0.0 0.2 0.0 0.1 0.0 0.1 0.0 0.2 0.0
             0.8 0.0 0.1 0.0 0.2 0.0 0.1 0.0 0.1 0.0])
(def quiet-q [0.2 0.1 0.2 0.0 0.1 0.0 0.1 0.0 0.0 0.0 0.1 0.0 0.1 0.1 0.0 0.0
              0.0 0.0 0.0 0.1 0.1 0.0 0.0 0.0 0.2 0.0])
(defn- q-rows [k n] (vec (concat (repeat k peak-q) (repeat (- n k) quiet-q))))
(defn- bank1 [filters] (mapv #(mapv vector %) filters))
(defn- demo-input [i] (s/preprocess (s/signal i)))
(defn- demo-example [i] {:x (demo-input i) :y (s/one-hot 26 i)})
(defn- classify-letter [k x] (n/classify (model-at k) x))
(defn- sizes [network]
  (mapv (fn [{:keys [b m d skip]}] (+ (* d m b) b (* b (:d skip 0)))) network))
(defn- branch-names [model]
  (vec (mapcat (fn [i l] (cond-> [(str "L" (inc i))] (:skip l) (conj (str "S" (inc (quot i 2)))))) (range) model)))
(defn- rms [v] (Math/sqrt (avg (map sq v))))
(defn- tiny-run [seed revs alpha]
  (let [xs (s/morse-set 1510 3 0.08) trace (atom [])
        opts (merge n/morse-options {:seed seed :revs revs :alpha alpha :report-every 10
                                     :observe (fn [i model]
                                                (let [e (n/evaluate model xs)]
                                                  (swap! trace conj [i (:loss e) (:accuracy e)])))})]
    (n/train (n/morse-network false [4 26]) xs opts)
    @trace))
(def model-picker ["网络" 0 1 1 0 "0 普通 · 1 残差"])
(def c15
  {:sections [[1 "相关的线性与偏置"] [7 "构造 ReCU"] [13 "从卷积到字母峰值"] [19 "对时间轴求和"]
              [24 "平均池化与分类"] [29 "层数与感受野"] [34 "组装八层网络"] [39 "核组的初始化"]
              [45 "每个输出用到多少项"] [49 "从原始电平到输入张量"] [55 "训练和评估电报码接收机"]
              [61 "深网络中的捷径"] [66 "用宽度 1 的核改变深度"] [71 "训练残差分支"]
              [74 "两套接收机的盲测"]]
   :models
   [(lab 4 "把叠加原理代进点积" "固定一个滤波器, 比较先叠加再相关与先相关再叠加. 系数也可设为负." [["系数 a" -4 4 1 2] ["系数 b" -4 4 1 -1] ["核右项" -3 3 1 1]]
         (fn [[a b r]]
           (let [f #(s/correlate-1 % [1 -2 r]) add #(mapv + (scale %1 a) (scale %2 b))
                 lhs (f (add impulse endpoints)) rhs (add (f impulse) (f endpoints))]
             {:metrics [["平方差之和" (loss lhs rhs)] ["核" (vstr [1 -2 r])]]
              :lines [(tagged "C(as+bt)" lhs) (tagged "aC(s)+bC(t)" rhs)] :axes ["时间格" "响应"]
              :steps [["固定权重" "C 的每一项都是窗口内输入的加权和. 把括号展开即可分别提出 a 和 b."]
                      ["读图" "两路输出应完全重合. 若加上偏置, 还需另外处理常数项."]]})))
    (lab 6 "一个通道共用一个偏置" "改变两路偏置, 一整条轨迹会一起移动." [["通道 1" -10 10 1 3 "×0.1"] ["通道 2" -10 10 1 -4 "×0.1"]]
         (fn [[a b]]
           (let [x (s/correlate (mapv vector impulse) (bank1 pair-bank)) bias (scale [a b] 0.1)
                 [p q] (transpose (mapv #(mapv + % bias) x))]
             {:metrics [["偏置向量" (vstr bias)] ["被加数目" (* 2 (count x))] ["偏置参数" (count bias)]]
              :lines [(tagged "通道 1" p) (tagged "通道 2" q)] :axes ["时间格" "加偏置后"]
              :steps [["广播" "输入有 16 格, 每格两个响应. 同一偏置向量广播到 16 个位置."]
                      ["性质" "把输入设为 0 后仍留下偏置, 所以严格说这一步是仿射变换."]]})))
    (lab 8 "相关, 加偏置, 整流" "调低偏置让整条通道沉默. 观察哪些值刚好通过零点." [(choose-letter 0) ["偏置" -15 15 1 -2 "×0.1"]]
         (fn [[i b]] (let [x (demo-input i) w (bank1 [[-1 1 0]]) bias (* 0.1 b)
                          raw (mapv first (s/correlate x w)) y (mapv first (s/recu x w [bias]))]
                      {:metrics [["活跃位置" (count (filter pos? y))] ["最大输出" (reduce max y)]]
                       :lines [(tagged "相关" raw) (tagged "加偏置" (map #(+ % bias) raw)) (tagged "ReCU" y)] :axes ["时间格" "响应"]
                       :steps [["线性部分" "比较当前值和前一格, 再对每格加同一个偏置."]
                               ["整流" "输出 max(0, z). 只有正的部分能形成亮峰."]]})))
    (lab 11 "为一个 ReCU 块分配 θ" "把输入深度 d 与输出通道 b 分开计数." [["d" 1 26 1 1] ["b" 1 26 1 4] ["半径" 1 3 1 1]]
         (fn [[d b r]]
           (let [m (inc (* 2 r)) net [(n/layer d b m)] [w bias] (n/shapes net)]
             {:metrics [["权重项" (* m d b)] ["偏置项" b] ["总参数" (n/size net)]]
              :table [["输入" "核组" "偏置" "输出"] [(str [16 d]) (str w) (str bias) (str [16 b])]]
              :steps [["形状" "输入每格 d 项. 每个滤波器在 m 个时刻各读 d 项, 共 b 个滤波器."]
                      ["共享" "参数数目与输入的时长无关. 单个样本有 16 个位置也只需一份权重."]]})))
    (lab 13 "把核翻转, 就得到卷积" "先选不对称核, 再令左右两端相等, 比较两条结果." [["左系数" -3 3 1 1] ["右系数" -3 3 1 -1] ["脉冲位置" 1 14 1 6]]
         (fn [[l r j]] (let [x (impulses j) w [l 2 r] rev (vec (reverse w)) a (s/correlate-1 x w) b (s/correlate-1 x rev)]
                        {:metrics [["平方差" (loss a b)] ["核对称" (if (= w rev) "是" "否")]]
                         :lines [(tagged "相关" a) (tagged "卷积" b)] :axes ["时间格" "响应"]
                         :steps [["相关" (str "按输入顺序使用 " (vstr w) ".")]
                                 ["卷积" (str "改用 " (vstr rev) ". 可学习核能通过反转自身表示另一种运算.")]]})))
    (lab 18 "从背景中辨认 q" "插值比较书中两条 26 维向量. q 的峰什么时候超过所有竞争项?" [["峰值向量占比" 0 100 1 100 "%"]]
         (fn [[p]] (let [v (mapv + (scale peak-q (* p 0.01)) (scale quiet-q (* (- 100 p) 0.01)))]
                     {:metrics [["最高项" (s/alphabet (s/argmax v))] ["q 的位置" 16] ["q 的值" (v 16)]]
                      :bars (mapv vector s/alphabet v) :legend ["单格得分"]
                      :steps [["两端" "设为 100% 读取第 17 帧的峰值向量, 0% 读取第 18 帧的背景向量."]
                              ["中间值" "两向量加权插值只是为了观察 argmax 的切换. 一个局部峰还不能代表整个样本."]]})))
    (lab 20 "逐行累加到第几格" "假设第一格为书中的 q 峰值, 其余各格都重复同一背景. 比较 q 与 a 的和."
         [["已加时间格" 1 16 1 5]]
         (fn [[k]]
           (let [totals (vec (reductions #(mapv + %1 %2) (q-rows 1 k))) y (peek totals)]
             {:metrics [["a" (y 0)] ["q" (y 16)] ["累计最大项" (s/alphabet (s/argmax y))]]
              :axes ["累计格数" "列和"] :lines [["a" (mapv vector (range 1 17) (map first totals))]
                                             ["q" (mapv vector (range 1 17) (map #(nth % 16) totals))]]
              :steps [["同列相加" "每次只把相同字母的分数累加. 16 × 26 最后变成 26 项."]
                      ["偏置背景" "这里有意重复同一背景. 低而持续的响应可能超过单个峰值."]]})))
    (lab 23 "手算一个通道的平均值" "调节峰值出现的次数, 追踪一列从 16 项到一个标量." [(choose-letter 16) ["峰值格数" 0 16 1 3]]
         (fn [[i k]]
           (let [x (q-rows k 16) total ((s/sum-cols x) i) y ((s/signal-avg x) i)]
             {:metrics [["字母" (s/alphabet i)] ["列和" total] ["列均值" y]]
              :bars (rows (map #(nth % i) x)) :legend ["时间格响应"]
              :steps [["分组" (str k " × " (fmt (peak-q i)) " + " (- 16 k) " × " (fmt (quiet-q i)) " = " (fmt total) ".")]
                      ["平均" (str (fmt total) " / 16 = " (fmt y) ". 平均层没有额外的可训练参数.")]]})))
    (lab 24 "平均真的会改变赢家吗" "对同一条序列, 同时计算总和与平均. 再比较它们离独热标签有多远." [["峰值格数" 0 16 1 5]]
         (fn [[k]]
           (let [x (q-rows k 16) a (s/sum-cols x) b (s/signal-avg x) target (s/one-hot 26 16)]
             {:metrics [["总和赢家" (s/alphabet (s/argmax a))] ["均值赢家" (s/alphabet (s/argmax b))]]
              :bars [["总和" (loss a target)] ["平均" (loss b target)]] :legend ["与目标的平方误差和"]
              :steps [["核对本帧" "固定序列中所有类别都除以相同正数, argmax 不变. 仅取平均无法消除背景占优."]
                      ["训练差异" "总和和均值的尺度不同. 和单位独热标签比较时, 损失及反向梯度会改变."]]})))
    (lab 26 "给每个样本单独池化" "批中每条序列有不同数目的 q 峰. 在同一列看各行均值." [["批量" 1 8 1 4] ["相邻样本多几格峰" 1 5 1 3] (choose-letter 16)]
         (fn [[b dk j]] (let [x (mapv #(q-rows (min 16 (* dk %)) 16) (range b)) ys (mapv s/signal-avg x)]
                         {:metrics [["输入" (str [b 16 26])] ["输出" (str [b 26])] ["列" (s/alphabet j)]]
                          :bars (rows (mapv #(% j) ys)) :legend ["各样本均值"]
                          :steps [["逐样本" "先选一个样本, 再消掉其中的时间轴. 批量和类别轴都保留."]
                                  ["核查" (str "最后一条序列的第 " j " 列均值为 " (fmt ((peek ys) j)) ".")]]})))
    (lab 31 "八层到底能看到多远" "从某一格倒推能影响它的原始输入. 每层核宽 3, 步幅 1." [["层数" 1 8 1 8] ["输出位置" 0 15 1 7]]
         (fn [[k t]]
           (let [layers (mapv (fn [r] (mapv #(if (<= (abs (- t %)) r) 1 0) (range 16))) (range (inc k)))]
             {:metrics [["理论宽度" (inc (* k 2))] ["实际输入格数" (sum (peek layers))] ["补零占位" (- (inc (* k 2)) (sum (peek layers)))]]
              :grid layers :legend ["不可达" "可达"]
              :steps [["逐层回推" "首行是输出位置. 每向下一行多经过一层, 左右各扩大一格, 直至遇到边界."]
                      ["理论和实际" "只表示结构允许影响的位置. 某些权重或整流门可能把实际影响截断."]]})))
    (lab 35 "一对 ReCU 的中间结果" "从已训练的第一对滤波器取出一个通道, 比较第一次与第二次相关." [(choose-letter 0) ["通道" 0 3 1 2]]
         (fn [[i j]] (let [x (demo-input i) [a b] (n/layer-outputs (model-at 0) x)
                          take-j #(mapv (fn [row] (row j)) %)]
                      {:metrics [["第一层峰" (apply max (take-j a))] ["第二层峰" (apply max (take-j b))]]
                       :lines [(tagged "输入" (map first x)) (tagged "第一层" (take-j a)) (tagged "第二层" (take-j b))] :axes ["时间格" "数值"]
                       :steps [["第一层" "4 个宽 3 深 1 的核扫描单通道输入."]
                               ["第二层" "4 个宽 3 深 4 的核读取上一层所有通道. 图中只摘取同编号的两条曲线, 它们并非单独相连."]]})))
    (lab 36 "走过四个块" "选择一层查看真实激活. 多于 6 个通道时, 显示平均绝对响应最大的 6 个." [(choose-letter 24) ["层" 1 8 1 8]]
         (fn [[i j]]
           (let [xs (transpose (data (n/layer-outputs (model-at 0) (demo-input i)) j))
                 top (vec (take 6 (sort-by #(avg (map abs (xs %))) > (range (count xs)))))]
             (merge (heat (mapv xs top))
                    {:metrics [["层输出" (str [16 (count xs)])] ["通道编号" (vstr top)]]
                     :steps [["分组" "每两层一组. 深度依次为 4, 8, 16, 26. 每一行对应所列的一个通道."]
                             ["末层" "第八层通道 0 到 25 对应 a 到 z. 此处采用本地模拟数据实际训练后的参数."]]}))))
    (lab 38 "参数集中在哪里" "改变前两组通道数, 固定后两组为 16 和 26. 每一条柱代表一个 ReCU." [["第一组" 1 12 1 4] ["第二组" 2 20 1 8]]
         (fn [[a b]] (let [net (n/morse-network false [a b 16 26]) v (sizes net)]
                       {:metrics [["总参数" (n/size net)] ["最后两层" (sum (take-last 2 v))] ["最后两层占比" (pct (/ (sum (take-last 2 v)) (sum v)))]]
                        :bars (mapv #(vector (str "L" %1) %2) (range 1 9) v) :legend ["参数个数"]
                        :steps [["每层" "把 b × 3 × d 个权重与 b 个偏置相加, 输入深度继承自上一层."]
                                ["合计" "平均池化不增加参数. 此处只统计不带捷径的八层网络."]]})))
    (lab 43 "给三种 θ 选择初始化法" "切换偏置, 权重矩阵和相关核. 看 shape 的长度如何决定规则." [["参数秩" 1 3 1 3] ["输入深度" 1 26 1 4] ["输出深度" 1 26 1 8]]
         (fn [[r d b]]
           (let [shape (data [[b] [b d] [b 3 d]] r) xs (vec (flatten (first (s/init-theta 15 [shape]))))]
             {:metrics [["形状" (str shape)] ["目标方差" (s/he-var shape)] ["抽样方差" (variance xs)]]
              :bars (rows (take 12 xs)) :legend ["最多前 12 项"]
              :steps [["分派" "一维偏置全部为零, 矩阵使用 2/d, 三维核组使用 2/(m×d)."]
                      ["抽样" (str "固定种子 15, 共生成 " (count xs) " 项. 单次实际方差和设计值可能不同.")]]})))
    (lab 46 "fan-in 是 m × d" "改变滤波器数量 b. 同一输出标量使用的输入数会变吗?" [["核宽 m" 1 7 2 3] ["深度 d" 1 26 1 4] ["个数 b" 1 26 1 8]]
         (fn [[m d b]]
           (let [fan (* m d)]
             {:metrics [["单个输出的乘项" fan] ["核组标量数" (* b fan)] ["初始化方差" (s/he-var [b m d])]]
              :lines [["固定 d" (points [1 3 5 7] #(s/he-var [b % d]))] ["当前" [[m (s/he-var [b m d])]]]] :axes ["核宽" "权重方差"]
              :steps [["数乘项" (str "每个窗口 " m " 行, 每行 " d " 个通道. 一个核总共读 " fan " 个标量.")]
                      ["消去 b" "b 决定重复做几次这样的计算. 单个输出没有把 b 个核再相加, 所以分母不乘 b."]]})))
    (lab 48 "打开一个随机滤波器" "切换到八层网络里的某一层, 查看第一个核的权重." [["层号" 1 8 1 2] ["随机种子" 1 100 1 7]]
         (fn [[j seed]]
           (let [{:keys [d m b]} (data (n/morse-network false) j)
                 [w bias] (s/init-theta seed [[b m d] [b]])]
             (merge (heat (transpose (mapv #(subvec % 0 (min 8 d)) (first w))))
                    {:metrics [["形状" (str [b m d])] ["目标方差" (s/he-var [b m d])] ["偏置和" (sum bias)]]
                     :steps [["图例" "横向为三个时间位置, 纵向按输入通道排列. 当通道超过 8 时仅显示前八个."]
                             ["本层独立抽样" (str "全核组的经验方差为 " (fmt (variance (flatten w))) ". 未读取训练后的权重.")]]}))))
    (lab 50 "给每格添上通道轴" "沿时间逐项检查相同的标量如何装入长度为 1 的向量." [(choose-letter 24) ["第一格" 0 12 1 1]]
         (fn [[i t]]
           (let [x (s/signal i) y (s/zip-signals x)]
             {:metrics [["输入" "[16]"] ["增加通道后" "[16 1]"] ["标量总数" (count (flatten y))]]
              :table (into [["t" "原标量" "向量" "向量第 0 项"]] (for [j (range t (+ t 4))] [j (x j) (vstr (y j)) ((y j) 0)]))
              :steps [["形状" "每格只有一个传感器读数. 把它放进向量后就能使用统一的多通道相关."]
                      ["不改标签" "目标 26 维向量只在最终损失里使用, 无需增加时间或通道轴."]]})))
    (lab 53 "减去 0.5 等于零均值吗" "比较不同亮灯占比的字母, 让高低电平围绕零点对称." [(choose-letter 0) ["平移量" 0 100 1 50 "×0.01 V"] ["噪声" 0 25 1 0 "×0.01 V"]]
         (fn [[i h sigma]] (let [x (noise (s/signal i) sigma 15) y (mapv #(- % (* h 0.01)) x)]
                             {:metrics [["原均值" (avg x)] ["新均值" (avg y)] ["新方差" (variance y)]]
                              :lines [(tagged "原始信号" x) (tagged "平移后" y)] :axes ["时间格" "数值"]
                              :steps [["预处理" "标准设置下 0 与 1 分别对应 −0.5 和 0.5. 两者距离保持为 1."]
                                      ["区别" "亮灯和灭灯格数通常不相等. 减掉电平中点不保证一条序列的样本均值为零."]]})))
    (lab 56 "现场跑一次小批量 Adam" "为便于拖动, 这里用缩小到 4 层的模型. 每类 3 条模拟记录, 批量 8, 每 10 步记录一次." [["更新步数" 10 150 10 60] ["步长" 1 20 1 5 "×10⁻⁴"] ["种子" 1 30 1 7]]
         (fn [[r a seed]]
           (let [trace (tiny-run seed r (* a 0.0001)) [_ final acc] (peek trace)]
             {:metrics [["平均损失" final] ["训练命中率" (pct acc)] ["抽样次数" (* r 8)]]
              :lines [["训练损失" (mapv (fn [[t l]] [t l]) trace)]] :axes ["更新次数" "每例平方误差和"]
              :steps [["前向与反向" "每批有放回抽取 8 条, 对各目标维度的平方误差求和, 经平均层和 ReCU 反传."]
                      ["更新" "μ=0.9, β=0.999. 依书中做法保留一阶与二阶滑动量. 这条短训练轨迹只检查更新过程."]]})))
    (lab 57 "回放两万次更新" "完整八层模型由 Clojure 在本地训练. 拖动检查点, 比较训练集与验证集. 每 500 步保存一次统计量." [model-picker ["步数" 0 20000 500 20000] ["纵轴" 0 1 1 1 "0 损失 · 1 准确率"]]
         (fn [[k rev metric]]
           (let [{:keys [trace options]} @(morse-models k) i (quot rev 500) [step train-loss a val-loss b] (trace i)
                 series (fn [tag col] [tag (mapv #(vector (first %) (% col)) trace)])]
             {:metrics [["更新" step] ["训练" (if (zero? metric) (fmt train-loss) (pct a))]
                        ["验证" (if (zero? metric) (fmt val-loss) (pct b))] ["种子" (:seed options)]]
              :axes ["迭代" (if (zero? metric) "每例平方误差和" "命中率")]
              :lines [(series "训练" (+ 1 metric)) (series "验证" (+ 3 metric)) ["所选验证值" [[step ((trace i) (+ 3 metric))]]]]
              :steps [["数据来源" "按书中电码和时移规则模拟. 高斯噪声 σ=0.08, 训练 832 条, 验证 312 条. 步长 0.0005, 每批 8 条."]
                      ["选择" "普通网络按验证准确率从种子 42, 7, 13, 23, 77 中选 7. 残差版用 42. 测试集没有参与选择."]]})))
    (lab 59 "逐封验收普通网络" "每个字母保留 16 封独立模拟电报. 在实际误判上比较第一和第二高分." [(choose-letter 16) ["样本号" 1 16 1 1]]
         (fn [[i j]]
           (let [idx (+ (* i 16) (dec j)) {:keys [predictions accuracy]} (:test @(morse-models 0))
                 p (predictions idx) [a b] (strongest p)]
             {:metrics [["真实" (letter i)] ["预测" (letter a)] ["前两名分差" (- (p a) (p b))] ["全测试集" (pct accuracy)]]
              :bars (top-bars p) :legend ["普通网络前五名"]
              :steps [["独立测试" "随机种子 1512. 每类 16 条共 416 条, 训练和验证使用另外两个随机流."]
                      ["读数" "书中普通网络报告 94%. 这里使用自行合成的数据, 不能和原书数字作同一测试集上的比较."]]})))
    (lab 63 "短路径能传回多少梯度" "把每个块简化为 f(x)=a·x, 让捷径为 p·x, 从输出端传回 1." [["块数" 1 12 1 4] ["主支 a" -9 9 1 2 "×0.1"] ["捷径 p" 0 12 1 8 "×0.1"]]
         (fn [[k a p]]
           (let [f (fn [x] (points (range (inc k)) #(Math/pow (* 0.1 x) %))) x (f a) y (f (+ a p))]
             {:metrics [["原始梯度" (second (last x))] ["加捷径后" (second (last y))]]
              :lines [["主支" x] ["主支 + 捷径" y]] :axes ["回传块数" "梯度"]
              :steps [["链式法则" "重复 k 次的主支梯度为 a 的 k 次方. 相加后每一步的局部导数变为 a+p."]
                      ["限制" "这里只是标量线性示意. 捷径也可能放大梯度, 或与主支抵消."]]})))
    (lab 65 "输入和输出直接相加" "主支只保留正的上升沿, 同形状捷径把原始电平带回来." [(choose-letter 0) ["主支增益" 0 20 1 10 "×0.1"]]
         (fn [[i a]] (let [x (demo-input i) f (s/recu x (bank1 [(scale [-1 1 0] (* 0.1 a))]) [0]) y (s/residual x f [[[1]]])]
                       {:metrics [["三个张量形状" "[16 1]"] ["相加后最小值" (reduce min (map first y))]]
                        :lines [(tagged "输入 x" (map first x)) (tagged "主支 f" (map first f)) (tagged "输出" (map first y))]
                        :axes ["时间格" "输出"]
                        :steps [["主支" "用差分核再整流, 得到非负的局部特征."]
                                ["逐项相加" "恒等捷径给出 f(x)+x. 所以即使主支此格输出 0, 仍然能传递原来的正负值."]]})))
    (lab 68 "为什么捷径不用整流" "用一格宽的核做一次投影, 对照给捷径额外加上 ReLU 后丢失的项." [(choose-letter 24) ["投影系数" -20 20 1 10 "×0.1"]]
         (fn [[i a]] (let [x (demo-input i) w [[[(* 0.1 a)]]] p (mapv first (s/correlate x w)) q (mapv first (s/recu x w [0]))]
                       {:metrics [["负项数" (count (filter neg? p))] ["额外整流的平方差" (loss p q)]]
                        :lines [(tagged "线性投影" p) (tagged "额外整流" q)] :axes ["时间格" "数值"]
                        :steps [["逐格投影" "核宽为 1, 本格只使用本格的数值. 允许带符号的结果."]
                                ["损失" "额外整流将所有负值压到 0. 实际训练的捷径没有偏置, 也不再整流."]]})))
    (lab 70 "宽度一的核如何改变深度" "对每个时刻单独做从 d 到 b 的线性映射. 调整通道数, 查看一组具体权重." [["输入 d" 1 6 1 2] ["输出 b" 1 8 1 4] ["时格" 0 15 1 3]]
         (fn [[d b t]] (let [x (apply s/zip-signals (take d (cycle [impulse endpoints inner])))
                             shape [b 1 d] w (first (s/init-theta 16 [shape])) y (s/correlate x w)]
                         (merge (heat (mapv first w))
                                {:metrics [["核组" (str shape)] ["新增参数" (* b d)] ["输出形状" (str [16 b])]]
                                 :steps [["本格输入" (str "第 " t " 格的向量是 " (vstr (x t)) ". 每一行权重与它点积.")]
                                         ["本格输出" (vstr (y t))]]}))))
    (lab 72 "分离真实网络的两条路径" "读取已训练残差块的投影权重, 用 Clojure 向量相关重算旁路. 看主支与旁路如何相加."
         [(choose-letter 16) ["残差块" 1 4 1 2] ["输出通道" 0 25 1 1]]
         (fn [[i k j]]
           (let [m (model-at 1) x (demo-input i) states (into [x] (n/layer-outputs m x)) end (* 2 k)
                 input (states (- end 2)) y (states end) d (count (first input)) b (count (first y)) idx (min (dec b) j)
                 weights (get-in (n/parameter-vectors m) [(dec (* 3 k))])
                 projection (mapv (fn [w] [(vec w)]) (partition d weights))
                 pick #(mapv (fn [row] (row idx)) %)
                 shortcut (pick (s/correlate input projection)) out (pick y) main (mapv - out shortcut)]
             {:metrics [["投影形状" (str [b 1 d])] ["实际通道" idx] ["捷径均方根" (rms shortcut)]]
              :lines [(tagged "主支" main) (tagged "投影" shortcut) (tagged "总输出" out)] :axes ["时间格" "激活值"]
              :steps [["读取" (str "取第 " k " 块的输入, 用该块训练好的宽度 1 核投影. 通道限制在 0 到 " (dec b) ".")]
                      ["反算" "从块输出减去投影值即为主支激活. 捷径可带负值, 块输出不一定非负."]]})))
    (lab 73 "反向传播也走两条路" "基于一封干净电报求真实损失梯度, 比较八层主支和四个投影支路. S 表示投影." [model-picker (choose-letter 0)]
         (fn [[k i]]
           (let [m (model-at k) {:keys [loss grads dx]} (n/differentiate m (demo-example i))]
             {:metrics [["本例损失" loss] ["输入梯度均方根" (rms dx)] ["参数组" (count grads)]]
              :bars (mapv vector (branch-names m) (map rms grads)) :legend ["各组参数梯度均方根"]
              :steps [["路径" "L 是含权重和偏置的主层, S 是附在每个块后面的投影权重. 输入收到两条路径的梯度之和."]
                      ["比较" "每组用平方均值再开方, 降低参数个数不同的影响. 两套模型各自训练, 不能由单例归因."]]})))
    (lab 75 "在同一批信号上并排测试" "从 26 个字母中选一个, 比较全局命中率以及这个字母的两组错误." [(choose-letter 24)]
         (fn [[i]]
           (let [[a b] (map #(-> @% :test) morse-models)
                 row #(get-in % [:confusion i]) ar (row a) br (row b)
                 shown (filter #(or (= % i) (pos? (+ (ar %) (br %)))) (range 26))]
             {:metrics [["普通网络" (pct (:accuracy a))] ["残差网络" (pct (:accuracy b))]
                        ["所选字母" (letter i)] ["新增参数" (- (n/size (n/morse-network true)) (n/size (n/morse-network false)))]]
              :bars (mapv #(vector (s/alphabet %) (ar %) (br %)) shown) :legend ["普通网络预测次数" "残差网络预测次数"]
              :steps [["同一批 416 条模拟电报" (str "在 " (s/alphabet i) " 的 16 条样本中, 普通版答对 " (ar i) " 条, 残差版答对 " (br i) " 条.")]
                      ["解释范围" "只展示此次训练. 两个模型的参数数目和初始种子均不同, 单次差异不能作为实验因果结论."]]})))
    (lab 77 "把同一封电报交给两台接收机" "增加噪声或推迟起点. 看两个真实模型是否仍然给出相同字母."
         [(choose-letter 24) ["延迟" 0 15 1 1 "格"] ["噪声" 0 80 1 8 "×0.01 V"] ["种子" 1 100 1 37]]
         (fn [[i j level seed]]
           (let [start (offset i j) raw (noise (s/signal i start) level seed) x (s/preprocess raw)
                 a (classify-letter 0 x) b (classify-letter 1 x) selected (distinct (concat [i] (strongest a) (strongest b)))]
             {:metrics [["发送" (letter i)] ["普通版" (letter (s/argmax a))] ["残差版" (letter (s/argmax b))] ["实际延迟" start]]
              :bars (mapv #(vector (s/alphabet %) (a %) (b %)) selected) :legend ["普通版得分" "残差版得分"]
              :steps [["原始读数" (vstr raw)]
                      ["公平比较" "自动把延迟限制在不截断电码的范围. 以同一噪声实例并排比较真实类别和两边各自前五名的得分."]]})))]})

(def units {"c13" c13 "i06" i06 "i07" i07 "c14" c14 "c15" c15})

