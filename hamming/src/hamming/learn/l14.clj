(ns hamming.learn.l14
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all]))

(def sections
  [[1 "从继电器转型到写滤波教材"] [8 "为什么选 Fourier 基底"] [16 "量化与频率折叠"]
   [25 "采样率的三个现场判断"] [31 "电话复用与非递归滤波"] [38 "直线拟合与滑动平均"]
   [54 "二次拟合的负权重"] [69 "从对称系数到频率响应"] [82 "正交投影与 Bessel 界"]])

(def ^:private tau (* 2 Math/PI))
(defn- wave [f t] (Math/cos (* tau f t)))
(defn- sinc [x] (if (zero? x) 1.0 (/ (Math/sin (* Math/PI x)) (* Math/PI x))))
(defn- fold-f [x] (- x (Math/floor (+ 0.5 x))))
(defn- samples [e] (fn [t] (+ 2.0 (* 0.6 t) (* -0.3 t t) (if (zero? t) e 0.0))))
(defn- side [k] (range (- k) (inc k)))
(defn- fir [coeff f] (sum (map-indexed (fn [i v] (* v (wave f (- i 2)))) coeff)))

(def models
  [(scenario 4 "谁来承担技术迁移的成本" "扮演走廊里与 Baker 交谈的 Hamming." "提出哪种方案"
     [["等到切换" "让熟悉继电器的人等电子交换机到货后再自学." "原有经验不容易直接迁移到示波器和数字设备." "原文回顾的两次转型都留下了难以重新安置的专家."]
      ["提前铺路" "在数字传输全面铺开前提供入门教材和练习工具." "老工程师有时间把模拟经验映射到离散表示." "Baker 同意判断, 同时把编写责任交还给提议者."]])
   (scenario 7 "没有交稿的合作者" "Kaiser 具备知识, 却没有写出章节. 试着改变分工." "如何得到反馈"
     [["只等专家" "继续让 Kaiser 单独写." "没有新稿就无法暴露新手真正的困难." "研究与撰写入门书占用的是同一段时间."]
      ["午餐授课" "作者提问, 专家讲解, 作者随即起草." "教材和学习同步推进, 最终按实际贡献署名." "口头指导和成文是不同工作."]
      ["边写边教" "把初稿拿去做 UCLA 一周短课." "真实听众会暴露推导中跳过的步骤." "短课能检验可理解性, 公式仍需单独核对."]])
   (lab 11 "平移为什么只改相位" "比较复指数的实部. 对线性且时不变的系统, 延迟分量可按同一频率相加."
     [["每单位周数" 0.05 0.45 0.05 0.2] ["延迟" 0 5 0.25 1]]
     (fn [[f d]]
       (let [x (linspace 0 12 180)]
         {:metrics [["相位差" (* -360 f d) "°"] ["模长比" 1]]
          :steps [["平移" (str "t 换成 t − " (fmt d) ", 提取与 t 无关的因子.")]
                  ["特征值" (str "exp(−i2πfd) = " (fmt (wave f d)) " + i × " (fmt (- (Math/sin (* tau f d))))) ]]
          :lines [["原波" (points x #(wave f %))] ["延迟" (points x #(wave f (- % d)))]]})))
   (lab 13 "有限样本能重建到什么程度" "让频率接近再越过 0.5. 增大截断范围只会减少截断误差, 不能消除混叠."
     [["频率" 0.05 0.85 0.05 0.35] ["左右各取" 4 35 1 9]]
     (fn [[f m]]
       (let [r (fn [t] (sum (for [n (side m)] (* (wave f n) (sinc (- t n))))))
             x (linspace -3 3 120)]
         {:metrics [["样本" (inc (* 2 m))] ["折叠后频率" (abs (fold-f f))] ["最大偏差" (apply max (map #(abs (- (r %) (wave f %))) x))]]
          :steps [["基函数" "每个整数点放一个以样本为高度的 sinc(t−n)."]
                  ["求和" (str "t=0.5 时重建值 " (fmt (r 0.5)) ", 原值 " (fmt (wave f 0.5)) ".")]]
          :lines [["原始" (points x #(wave f %))] ["截断重建" (points x r)] ["样本" (points (side 3) #(wave f %))]]})))
   (lab 17 "灰度量化的阶梯" "用归一化灰度斜坡比较二级, 四级与八级量化."
     [["位数" 1 6 1 2]]
     (fn [[b]]
       (let [k (dec (pow 2 b)) x (linspace 0 1 256)]
         {:metrics [["等级" (inc k)] ["最大舍入误差界" (/ 0.5 k)]]
          :steps [["均分" (str "相邻灰度差 1/" (fmt k) ".")] ["取最近等级" (str "0.4 映到 " (fmt (/ (Math/round (* 0.4 k)) k)) ".")]]
          :lines [["原灰度" (points x identity)] ["量化" (points x #(/ (Math/round (* k %)) k))]]})))
   (lab 24 "相差整圈的信号" "看实部在整数采样点重合, 而采样点之间不同."
     [["输入频率" 0.05 3 0.05 1.7]]
     (fn [[f]]
       (let [a (fold-f f) x (linspace 0 5 300)]
         {:metrics [["整圈" (- f a)] ["带符号余频" a] ["实余弦频率" (abs a)]]
          :steps [["移除整圈" (str "f − floor(f + 1/2) = " (fmt a) ".")]
                  ["对照样本" (str "第 3 个时刻两波均为 " (fmt (wave a 3)) "." )]]
          :lines [["原波" (points x #(wave f %))] ["折叠" (points x #(wave a %))] ["整数点" (points (range 6) #(wave f %))]]})))
   (lab 28 "从 28 个方程到一次简谐振动" "用四阶 Runge-Kutta 作独立检验. 七到十点是书中经验, 不是所有积分器的精度保证."
     [["每周期样本" 4 24 1 10] ["最高频率" 1 30 1 10 "Hz"]]
     (fn [[n f]]
       (let [h (/ tau n) a (+ 1 (* -0.5 h h) (/ (pow h 4) 24)) b (- h (/ (pow h 3) 6))
             y (take (inc (* 3 n)) (iterate (fn [[u v]] [(+ (* a u) (* b v)) (- (* a v) (* b u))]) [1 0]))]
         {:metrics [["时间步" (/ 1.0 n f) "s"] ["单步位置误差" (abs (- a (Math/cos h)))] ["三周期后位置" (ffirst (take-last 1 y))]]
          :steps [["无量纲化" (str "h = 2π/" n ", y(0)=1, y′(0)=0.")]
                  ["截断" (str "一步位置为 1−h²/2+h⁴/24 = " (fmt a) ", 精确值 " (fmt (Math/cos h)) ".")]
                  ["计算规模" (str "28 个方程每秒共 " (* 28 n f) " 个分量步, 未计每步内的阶段数.")]]
          :axes ["时间 s" "位置"] :lines [["精确" (points (linspace 0 (/ 3.0 f) 150) #(wave f %))]
                                      ["步进" (mapv (fn [i [u _]] [(/ (double i) n f) u]) (range) y)]]})))
   (lab 29 "从量级异常追到二进制移位" "用书中的七位误移检验数量级. 这里只比较数字表示和采样频率."
     [["误移位数" 0 10 1 7] ["观测速率" 1000 10000 100 10000 "Hz"]]
     (fn [[b r]]
       (let [factor (pow 2 b) q (/ r factor)]
         {:metrics [["放大倍数" factor] ["反推速率" q "Hz"] ["与 70–100 相符" (if (<= 70 q 100) "是" "否")]]
          :steps [["还原比例" (str r " / 2^" b " = " (fmt q) ".")] ["核对" "量级回到预期可提示检查移位, 仍需查证实际代码."]]
          :bars [["下限" 70] ["还原" q] ["上限" 100]]})))
   (lab 30 "让采样器完成降频" "示例用已隔离的窄频带. 改变中心和带宽, 检查是否跨过折返点."
     [["中心频率" 12 28 0.5 23 "kHz"] ["带宽" 0.5 5 0.5 2 "kHz"]]
     (fn [[fc bw]]
       (let [g #(abs (* 10 (fold-f (/ % 10)))) a (g fc) margin (- (min a (- 5 a)) (/ bw 2))]
         {:metrics [["输出中心" a "kHz"] ["边界余量" margin "kHz"] ["判定" (if (pos? margin) "带内单调" "触边或折叠")]]
          :steps [["设采样率 10 kHz" (str "先除 10 再折入 ±0.5 圈, 取幅频坐标得 " (fmt a) " kHz.")]
                  ["检查整段" "带宽的一半不得超过中心到 0 或 5 的距离. 还要滤掉同频折入的其他信号."]]
          :lines [["折叠函数" (points (linspace 8 32 240) g)] ["输入带" (points (linspace (- fc (/ bw 2)) (+ fc (/ bw 2)) 36) g)]]})))
   (lab 34 "电话复用的两个边带" "把两个余弦相乘. 保留一个边带即可把原频带搬到另一位置."
     [["语音单频" 1 4 0.5 2 "kHz"] ["载波" 6 16 1 10 "kHz"]]
     (fn [[f c]]
       (let [x (linspace 0 1 220)]
         {:metrics [["下边带" (- c f) "kHz"] ["上边带" (+ c f) "kHz"]]
          :steps [["积化和差" (str "2 cos(2πft) cos(2πct) = cos(2π×" (fmt (- c f)) "t) + cos(2π×" (fmt (+ c f)) "t).")]
                  ["选频" "只保留上边带, 再乘原载波并低通, 可恢复原频率."]]
          :axes ["毫秒" "幅度"] :lines [["调制" (points x #(* (wave f %) (wave c %)))] ["上边带" (points x #(* 0.5 (wave (+ f c) %)))]]})))
   (lab 50 "五点直线拟合" "给中央样本加一个扰动. 用两条法方程分别求出截距和斜率."
     [["中央扰动" -2 2 0.1 1]]
     (fn [[e]]
       (let [u (samples e) t (side 2) a (/ (sum (map u t)) 5) b (/ (sum (map #(* % (u %)) t)) 10)]
         {:metrics [["中心估计 a" a] ["斜率 b" b]]
          :steps [["对 a 求导" (str "Σt = 0, 5a = Σu = " (fmt (* 5 a)) ".")]
                  ["对 b 求导" (str "Σt² = 10, 10b = Σtu = " (fmt (* 10 b)) ".")]]
          :lines [["样本" (points t u)] ["直线" (points t #(+ a (* b %)))]]})))
   (lab 53 "移动窗口怎样抑制交替噪声" "用中心对称的奇数窗滑过低频信号与正负交替干扰的叠加."
     [["半窗 k" 1 8 1 2] ["干扰幅度" 0.1 1 0.1 0.5]]
     (fn [[k a]]
       (let [n (inc (* 2 k)) u #(+ (wave 0.04 %) (* a (wave 0.5 %))) t (range 30)]
         {:metrics [["窗长" n] ["交替分量剩余幅度" (/ a n)]]
          :steps [["构造系数" (str "每点权重为 1/" n ".")] ["配对" "相邻正负干扰相消, 奇数窗剩余一个带符号的样本."]]
          :lines [["输入" (points t u)] ["输出" (points t (fn [i] (/ (sum (map #(u (+ i %)) (side k))) n)))]]})))
   (lab 65 "消去二次项得到负权重" "对同一组数据比较中心值. 二次拟合能复现抛物线, 也更容易保留中央扰动."
     [["中央扰动" -2 2 0.1 0]]
     (fn [[e]]
       (let [t (side 2) u (samples e) s (sum (map u t)) r (sum (map #(* % % (u %)) t))
             a (/ (- (* 17 s) (* 5 r)) 35) c (/ (- s (* 5 a)) 10)]
         {:metrics [["直线中心" (/ s 5)] ["二次中心" a] ["二次系数" c]]
          :steps [["列方程" (str "5a+10c=" (fmt s) ", 10a+34c=" (fmt r) ".")]
                  ["消去 c" (str "35a = 17Σu − 5Σt²u = " (fmt (* 35 a)) ".")]
                  ["读权重" "代入 t = −2,…,2, 分子系数依次为 −3,12,17,12,−3."]]
          :lines [["样本" (points t u)] ["二次拟合" (points (linspace -2 2 80) #(+ a (* 0.6 %) (* c % %)))]]})))
   (lab 77 "两条五点滤波器的频率响应" "负增益对应反相. 改变测试频率, 对比图 14.4 和 14.5."
     [["每样本周数" 0 0.5 0.01 0.2]]
     (fn [[f]]
       (let [a #(fir (repeat 5 0.2) %) b #(fir (map (fn [x] (/ x 35.0)) [-3 12 17 12 -3]) %) t (linspace 0 0.5 100)]
         {:metrics [["平均增益" (a f)] ["二次增益" (b f)]]
          :steps [["提取公共项" "每一对 ±j 的复指数之和为 2cos(2πjf)."]
                  ["代入" (str "平均窗为 (1+2cos θ+2cos 2θ)/5, 二次窗为 (17+24cos θ−6cos 2θ)/35, θ=" (fmt (* tau f)) ".")]]
          :lines [["直线" (points t a)] ["二次" (points t b)] ["取样" [[f (a f)] [f (b f)]]]]})))
   (lab 80 "拆开偶部和奇部" "将一组不对称的三点权重与反转序列相加或相减."
     [["左侧" -1 1 0.1 -0.5] ["右侧" -1 1 0.1 0.7]]
     (fn [[a b]]
       (let [e (/ (+ a b) 2) o (/ (- b a) 2)]
         {:metrics [["直流增益" (+ a b 1)] ["奇部右系数" o]]
          :steps [["偶部" (str "两侧取平均 " (fmt e) ", 中央不动.")]
                  ["奇部" (str "两侧互为相反数, 右端 " (fmt o) ", 中央为 0.")]]
          :legend ["原系数" "偶部" "奇部"] :bars [["−1" a e (- o)] ["0" 1 1 0] ["1" b e o]]})))
   (lab 90 "正交性挑出单个 Fourier 系数" "信号为 1+2cos(2t)+0.6sin(3t). 对一个周期做 128 点等距求和."
     [["谐波 k" 0 7 1 2]]
     (fn [[k]]
       (let [t (range 128) u #(+ 1 (* 2 (wave 2 (/ % 128))) (* 0.6 (Math/sin (* tau 3 (/ % 128)))))
             c (fn [i] (* (u i) (wave k (/ i 128)))) s (fn [i] (* (u i) (Math/sin (* tau k (/ i 128)))))]
         {:metrics [["aₖ" (/ (sum (map c t)) 64)] ["bₖ" (/ (sum (map s t)) 64)]]
          :steps [["投影" "先把信号逐点乘以待检验的正弦或余弦."] ["归一化" "求平均后乘 2. k=0 时常数项实际取 a₀/2."]]
          :lines [["乘余弦" (points t c)] ["乘正弦" (points t s)]]})))
   (lab 105 "Bessel 界还剩多少能量" "用幅度为 1/k 的八个正弦分量构造有限信号. 改变保留阶数及末项系数偏差."
     [["保留到第 k 阶" 1 8 1 3] ["末项偏差" -0.5 0.5 0.05 0]]
     (fn [[k d]]
       (let [e #(sum (for [j (range 1 (inc %))] (/ 0.5 (* j j)))) r (- (e 8) (e k))]
         {:metrics [["信号均方" (e 8)] ["正交残差" r] ["实际均方误差" (+ r (* 0.5 d d))]]
          :steps [["正交积分" "不同频率的交叉项积分为 0, 第 j 阶贡献 1/(2j²)."]
                  ["Bessel 界" (str "已保留均方 " (fmt (e k)) ", 不超过总均方.")]
                  ["最小二乘" (str "偏离投影系数多付出 δ²/2 = " (fmt (* 0.5 d d)) ".")]]
          :lines [["保留均方" (points (range 9) e)] ["总均方" [[0 (e 8)] [8 (e 8)]]] ["本次误差" [[k (+ r (* 0.5 d d))]]]]})))])
