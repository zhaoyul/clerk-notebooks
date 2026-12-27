(ns hamming.learn.l15
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all]))
(def sections [[1 "三点与五点平均的串联"] [7 "让一个频率通过, 另一个消失"] [23 "截断级数与 Gibbs 过冲"]
               [34 "Lanczos 平均与半权端点"] [49 "序列卷积与频域相乘"] [60 "有限观测的频谱"]
               [69 "Hann 窗与 Hamming 窗"] [81 "窗的命名与成果署名"]])
(def ^:private pi Math/PI)
(defn- c [f] (Math/cos (* 2 pi f)))
(defn- snc [x] (if (zero? x) 1.0 (/ (Math/sin (* pi x)) (* pi x))))
(defn- box [n f] (/ (snc (* n f)) (snc f)))
(defn- series [m sigma t]
  (sum (for [i (range m) :let [j (inc (* 2 i))]]
         (* (/ 4 pi j) (sigma j) (Math/sin (* j t))))))
(defn- level [x] (* 20 (Math/log10 (max 1e-5 (abs x)))))
(defn- spectrum [m a f]
  (let [g (fn [x] (sum (for [j (range (- m) (inc m))]
                         (* (c (* j x)) (+ a (* (- 1 a) (c (/ j (* 2 m)))))))))]
    (/ (g f) (+ (* 2 m a) (* 2 a) -1))))
(def models
  [(lab 6 "串联相当于乘增益" "重画早期先三点再五点的平滑器. 试探 1/5 和 1/3 处的零点."
     [["频率" 0 0.5 0.01 0.2]]
     (fn [[f]]
       (let [a #(box 3 %) b #(box 5 %) g #(* (a %) (b %)) x (linspace 0 0.5 120)]
         {:metrics [["三点" (a f)] ["五点" (b f)] ["串联" (g f)]]
          :steps [["以中心对称相加" "长度 n 的平均器增益为 sin(nπf)/(n sin πf), 直流取极限 1."]
                  ["复用输出" (str (fmt (a f)) " × " (fmt (b f)) " = " (fmt (g f)) ".")]]
          :lines [["三点" (points x a)] ["五点" (points x b)] ["串联" (points x g)] ["当前" [[f (g f)]]]]})))
   (lab 18 "解出三点滤波器的两个权重" "设置通带与零点. 用每 60 个采样点内的周期数指定频率, 默认 10/60 和 20/60."
     [["通带周期数" 0 14 1 10] ["零点周期数" 16 30 1 20]]
     (fn [[u v]]
       (let [x (/ u 60) y (/ v 60) a (/ 0.5 (- (c x) (c y))) b (* -2 a (c y)) h #(+ b (* 2 a (c %)))]
         {:metrics [["两端 a" a] ["中心 b" b] ["直流增益" (h 0)]]
          :steps [["两条条件" (str "b + 2a × " (fmt (c x)) " = 1, b + 2a × " (fmt (c y)) " = 0.")]
                  ["相减消元" (str "a = " (fmt a) ", 回代得 b = " (fmt b) ".")]]
          :lines [["H" (points (linspace 0 0.5 120) h)] ["通过" [[x 1]]] ["阻断" [[y 0]]]]})))
   (lab 21 "逐行计算书中三列表格" "输入为 cos(2πn/6) 加上可变强度的 cos(2πn/3). 观察中心输出保留哪一列."
     [["干扰幅度" 0 4 0.5 1] ["中央行 n" 1 7 1 1]]
     (fn [[a n]]
       (let [u #(+ (c (/ % 6)) (* a (c (/ % 3)))) t (range (dec n) (+ n 2))
             g (fn [i] (* 0.5 (+ (u (dec i)) (u i) (u (inc i)))))]
         {:metrics [["中心输入" (u n)] ["输出" (g n)] ["目标" (c (/ n 6))]]
          :steps [["套窗口" (str "三个样本 " (mapv #(fmt (u %)) t) " 的和除以 2.")]
                  ["验证" "1/6 处 H=1, 1/3 处 H=0. H(1/4)=1/2, H(1/2)=−1/2, 可核对原文括号中的频率."]]
          :lines [["输入" (points (range 9) u)] ["输出" (points (range 1 8) g)] ["选中" [[n (g n)]]]]})))
   (scenario 26 "Michelson 的仪器出了问题吗" "75 项的重建在跳变附近超出原高度. 选择检验." "怎样分开机械与数学误差"
     [["调仪器" "先重新校准各个谐波通道." "可以排除部分机械误差, 却无法说明理想求和会怎样." "需要一个独立于仪器的计算基准."]
      ["计算部分和" "直接用解析系数相加, 比较首峰高度和位置." "即使系数无误也会过冲, 增加项数使峰向间断点靠拢." "这解释了为什么检查硬件之外还要检查理论假设."]])
   (lab 30 "首峰向跳变靠近, 超量却不消失" "以 −1 到 +1 的矩形跳变为例. 把保留的奇次项从 1 增加到 75."
     [["奇次项数 m" 1 75 1 5]]
     (fn [[m]]
       (let [g #(series m (constantly 1) %) x (/ pi 2 m) y (g x)]
         {:metrics [["首峰位置" x] ["首峰高度" y] ["相对跳幅" (pct (/ (- y 1) 2))]]
          :steps [["求导" "S′ 与 cos t + cos 3t + … 成正比, 化为 sin(2mt)/(2sin t)."]
                  ["取首个零点" (str "x=π/(2m)=" (fmt x) ", S(x)=" (fmt y) ".")]
                  ["统一量纲" "跳幅是 2, 所以过冲为 (S−1)/2, 极限约 8.949%."]]
          :lines [["局部部分和" (points (linspace (* -2 x) (* 2 x) 160) g)] ["首峰" [[x y]]]]})))
   (lab 33 "端点光滑性和系数衰减" "对照分段光滑且满足相应周期拼接条件时的示意包络. 纵轴用对数显示."
     [["幂次 p" 1 4 1 2] ["谐波 n" 2 80 1 10]]
     (fn [[p n]]
       (let [g #(* (- p) (Math/log10 %))]
         {:metrics [["系数包络" (pow n (- p))] ["频率加倍后的比例" (pow 2 (- p))]]
          :steps [["分部积分" "边界项消失时, 每多一次可用的分部积分便多一个 1/n 因子."]
                  ["比较" (str "n=" n " 处, 1/n^" p " = " (fmt (pow n (- p))) ".")]]
          :axes ["n" "log10 幅度"] :lines [["包络" (points (range 1 81) g)] ["当前" [[n (g n)]]]]})))
   (lab 43 "Lanczos 平均后的 sigma 因子" "对称区间长度为最高谐波的一个周期. 对比同样项数下的两条边沿."
     [["奇次项数" 2 30 1 8]]
     (fn [[m]]
       (let [n (dec (* 2 m)) x (linspace -1 1 150) g #(snc (/ % n))]
         {:metrics [["最高阶 N" n] ["基波权重" (g 1)] ["最高权重 σ(N,N)" (g n)]]
          :steps [["平均" (str "对中心两侧各 1/" (* 2 n) " 周期积分, 再乘 " n ".")]
                  ["积出因子" "第 k 阶系数乘 sin(πk/N)/(πk/N), k=0 取 1."]]
          :lines [["直接截断" (points x #(series m (constantly 1) %))] ["平均后" (points x #(series m g %))]]})))
   (lab 48 "只把两个端点改为半权" "比较宽度 2N+1 的矩形和梯形窗. 在 Nyquist 点查看额外的余弦因子."
     [["N" 2 16 1 5] ["频率" 0 0.5 0.01 0.5]]
     (fn [[n f]]
       (let [g #(* (box (* 2 n) %) (c (/ % 2))) b #(box (inc (* 2 n)) %) x (linspace 0 0.5 200)]
         {:metrics [["全权" (b f)] ["半权" (g f)] ["附加因子" (c (/ f 2))]]
          :steps [["归一化" (str "总权重从 " (inc (* 2 n)) " 变为 " (* 2 n) ".")]
                  ["相邻平移取平均" "两个长度 2N 的窗口错开一格, 以中心为准叠加给出 cos(πf) 因子."]]
          :lines [["矩形" (points x b)] ["半权" (points x g)] ["取值" [[f (g f)]]]]})))
   (lab 59 "相乘为什么产生卷积" "演示有限系数 A=[1,2,1], B=[1,b,1]. 选定输出索引检查有几对有效乘积."
     [["中间系数 b" -3 3 0.5 -2] ["索引 n" 0 4 1 2]]
     (fn [[b n]]
       (let [a [1 2 1] w [1 b 1] terms (fn [j] (mapv #(* (a %) (get w (- j %) 0)) (range 3)))]
         {:metrics [["第 n 项" (sum (terms n))] ["全体系数和" (* 4 (+ 2 b))]]
          :steps [["配指数" (str "k+m=" n ", 越界项补零.")]
                  ["相加" (str "按 k 排列的贡献为 " (terms n) ".")]]
          :bars (mapv (fn [i] [(str i) (sum (terms i)) (if (= i n) (sum (terms i)) 0)]) (range 5)) :legend ["卷积" "当前"]})))
   (lab 68 "有限观测与连续矩形窗" "假定样本间隔为 1, 连续窗长等于样本数. 比较周期响应与连续 sinc 的差别."
     [["半宽 N" 1 14 1 4]]
     (fn [[n]]
       (let [m (inc (* 2 n)) t (linspace 0 0.8 240)]
         {:metrics [["样本" m] ["首零点" (/ 1.0 m)] ["离散 Nyquist 增益" (box m 0.5)]]
          :steps [["几何级数" (str "Σ exp(2πijf)/" m " 的实数形式为 sin(mπf)/(m sin πf).")]
                  ["连续积分" "连续矩形的分母为 mπf. 两者在零点附近接近, 远处会分离."]]
          :lines [["离散" (points t #(box m %))] ["连续" (points t #(snc (* m %)))]]})))
   (lab 74 "余弦窗拆成相邻三项" "中心系数由 0.50 改为 0.54, 看 Hann 窗怎样抬高两端."
     [["中心权重" 0.5 0.68 0.01 0.5] ["半宽 N" 4 20 1 10]]
     (fn [[a n]]
       (let [t (range (- n) (inc n)) w (fn [v j] (+ v (* (- 1 v) (c (/ j (* 2 n))))))]
         {:metrics [["侧权" (/ (- 1 a) 2)] ["端点" (w a n)] ["中央" (w a 0)]]
          :steps [["展开" "cos θ = (eⁱᶿ + e⁻ⁱᶿ)/2, 两侧平分余弦项."]
                  ["端点" (str "θ=π 时, a−(1−a)=" (fmt (w a n)) ".")]]
          :lines [["Hann" (points t #(w 0.5 %))] ["当前窗" (points t #(w a %))]]})))
   (lab 80 "强谱线穿过旁瓣的程度" "比较 65 点 Hann 与 Hamming 窗. 从主瓣外两个频格起扫描, 估计最大旁瓣, 曲线在 −100 dB 截止."
     [["偏离频格" 2 12 0.1 2.4]]
     (fn [[d]]
       (let [x (linspace 2 12 240) g (fn [a i] (level (spectrum 32 a (/ i 64))))
             h #(g 0.54 %) v #(g 0.5 %)]
         {:metrics [["Hann" (v d) "dB"] ["Hamming" (h d) "dB"] ["Hamming 扫描峰" (apply max (map h x)) "dB"]]
          :steps [["归一化" "每个实对称窗作余弦加权和, 除以各自的直流值."]
                  ["幅度转分贝" (str "20 log10 |H|. 在此偏移处, Hamming 比 Hann 高 " (fmt (- (h d) (v d))) " dB.")]
                  ["判断" "最大旁瓣低与所有频点的泄漏都小是不同要求."]]
          :axes ["偏移频格" "相对幅度 dB"] :lines [["Hann" (points x v)] ["Hamming" (points x h)] ["位置" [[d (v d)] [d (h d)]]]]})))
   (scenario 83 "Tukey 给窗函数命名" "设想你负责计算, 同事提出物理模型并解释数据. 怎么安排发表?" "选择分工"
     [["先写物理解释" "从计算结果出发, 独自写出解释并投稿." "同事可能认为其观察和问题选择没有得到承认." "数值工作与物理发现有不同贡献, 应先确认边界."]
      ["共同核对" "让物理研究者起草, 计算者提供方法和检验, 再协商署名." "像 Tukey 在命名前询问那样, 给合作者表达意愿的机会." "原文是 Hamming 的个人实践, 具体署名还要依据实际贡献."]])])
