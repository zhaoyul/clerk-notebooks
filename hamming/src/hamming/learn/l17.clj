(ns hamming.learn.l17
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all]))
(def sections [[1 "实时因果性和稳态传递函数"] [12 "淋浴调温与反馈延迟"] [15 "校正公式与有限回声"]
               [20 "256 道计数谱的求导"] [25 "自由度和跨专业协作"] [30 "非线性与中值滤波"] [34 "分辨率和观察工具"]])
(def ^:private tau (* 2 Math/PI))
(defn- gauss [t m w] (exp (* -0.5 (sq (/ (- t m) w)))))
(defn- loop-path [r d]
  (reduce (fn [y i] (conj y (- (peek y) (* r (y (max 0 (- i d))))))) [1.0] (range 25)))
(defn- indexed [v] (mapv vector (range) v))
(def models
  [(lab 4 "实时与离线能看到的样本" "三点平均和更长奇数窗. 对同一阶跃分别使用过去的读数和中心两侧的读数."
     [["半窗" 1 6 1 2]]
     (fn [[k]]
       (let [x (range -10 15) u #(if (neg? %) 0 1)
             g (fn [t] (/ (sum (map u (range (- t k) (+ t k 1)))) (inc (* 2 k))))]
         {:metrics [["实时的中心延迟" k "步"] ["离线零点" (g 0)] ["实时零点" (g (- k))]]
          :steps [["时间戳" (str "中心窗需读到 n+" k ", 其中一部分尚未发生.")]
                  ["实时化" (str "将整窗向过去平移 " k " 格, 转折点也随之推迟.")]]
          :lines [["信号" (points x u)] ["居中" (points x g)] ["因果" (points x #(g (- % k)))]]})))
   (lab 11 "反馈分母怎样形成" "一阶递推 yₙ=(1−a)uₙ+a yₙ₋₁. 对比稳态幅度和相位."
     [["记忆 a" 0.05 0.95 0.05 0.7] ["频率" 0 0.5 0.01 0.1]]
     (fn [[a f]]
       (let [g #(/ (- 1 a) (sqrt (+ 1 (sq a) (* -2 a (Math/cos (* tau %))))))
             phase (- (Math/atan2 (* a (Math/sin (* tau f))) (- 1 (* a (Math/cos (* tau f))))))]
         {:metrics [["稳态增益" (g f)] ["相位差" (* 360 (/ phase tau)) "°"]]
          :steps [["代入复指数" "延迟一格等于乘 exp(−iω), 移项得 H=(1−a)/(1−a exp(−iω))."]
                  ["取模" (str "分母模长为 " (fmt (/ (- 1 a) (g f))) ", 初始瞬态已略去.")]]
          :lines [["|H|" (points (linspace 0 0.5 100) g)] ["测试" [[f (g f)]]]]})))
   (lab 14 "管道延迟让温差反复过零" "示意反馈模型以初始温差为 1. 比较依据旧读数调节和立即看到变化两种情况."
     [["延迟" 0 5 1 2] ["修正比" 0.1 1.3 0.05 0.8]]
     (fn [[d r]]
       (let [v (loop-path r d)]
         {:metrics [["首次更新" (v 1)] ["峰值绝对温差" (apply max (map abs v))] ["末次温差" (peek v)]]
          :steps [["读取" (str "第 n 次调整使用第 n−" d " 步的温差, 开始前设为 1.")]
                  ["反馈" (str "从当前值扣去旧温差的 " (pct r) ". 前四次结果 " (mapv fmt (subvec v 1 5)) ".")]]
          :lines [["有延迟" (indexed v)] ["即时" (indexed (loop-path r 0))] ["目标温差" [[0 0] [25 0]]]]})))
   (lab 17 "预测器与校正器的双重反馈" "用 y′=−y 演示 Euler 预测和梯形校正, 与精确衰减比较."
     [["步长 h" 0.1 1.9 0.1 1.3]]
     (fn [[h]]
       (let [a (- 1 h) b (+ a (* 0.5 h h)) t (range 13)]
         {:metrics [["预测倍率" a] ["校正倍率" b] ["精确倍率" (exp (- h))]]
          :steps [["显式预测" (str "y*=(1−h)y, 比值 " (fmt a) ".")]
                  ["代回导数" (str "yₙ₊₁=yₙ−h(yₙ+y*)/2, 比值 " (fmt b) ".")]]
          :lines [["预测" (points t #(pow a %))] ["校正" (points t #(pow b %))] ["精确" (points t #(exp (* (- h) %)))]]})))
   (lab 18 "递归实现也可以只有有限回声" "构造反例 yₙ=yₙ₋₁+uₙ−uₙ₋ₘ. 比较零初始条件下的冲激响应."
     [["记忆长度 m" 2 12 1 5] ["另一滤波器极点" 0.2 0.95 0.05 0.8]]
     (fn [[m a]]
       (let [r (reductions + (for [i (range 21)] (cond (zero? i) 1 (= i m) -1 :else 0)))]
         {:metrics [["非零项" (count (filter pos? r))] ["第 m 步另一响应" (pow a m)]]
          :steps [["累加再抵消" (str "单位冲激在第 0 步加 1, 到第 " m " 步正好减 1.")]
                  ["因式约分" "把延迟算子记作 D, (1−Dᵐ)/(1−D)=1+D+…+Dᵐ⁻¹. 非零初值或舍入误差可能残留."]]
          :lines [["递归滑动和" (indexed r)] ["几何尾" (points (range 21) #(pow a %))]]})))
   (lab 23 "宽峰之上的窄峰" "在书中的 256 道网格上生成教学数据. 拖动窄峰宽度, 观察差分对交替扰动的放大."
     [["窄峰宽度" 1 8 0.5 3] ["交替扰动" 0 20 1 5]]
     (fn [[w a]]
       (let [u #(+ (* 180 (gauss % 128 45)) (* 58 (gauss % 104 w)) (* 40 (gauss % 148 w)))
             q #(+ (u %) (if (odd? %) a (- a))) d (fn [f i] (- (f i) (f (dec i)))) t (range 1 256)]
         {:metrics [["道数" 256] ["差分扰动幅度" (* 2 a)] ["真实最大斜率" (apply max (map #(d u %) t))]]
          :steps [["合成" (str "宽度 45 的背景上加入两条宽度 " (fmt w) " 的高斯峰.")]
                  ["差分" "相邻扰动反号, 相减后成为幅度两倍的高频项."]]
          :lines [["理想差分" (points t #(d u %))] ["干扰后" (points t #(d q %))]]})))
   (lab 24 "在已知真值上选择微分截止" "用周期延拓的 256 道合成曲线, 对保留的各频率单独求导后相加. 低阈值遗漏细节, 高阈值引入干扰."
     [["保留至频格" 1 110 1 19]]
     (fn [[k]]
       (let [w (fn [j x] (* (/ tau 256) j x)) synth (fn [pairs x] (sum (for [[j a] pairs] (* (- a) (w j 1) (Math/sin (w j x))))))
             truth [[2 12] [6 4] [18 2]] kept (filter #(<= (first %) k) (into truth [[27 0.9] [93 0.4]])) t (range 256)
             e (sqrt (/ (sum (map #(sq (- (synth kept %) (synth truth %))) t)) 256))]
         {:metrics [["截止频率" (/ k 256.0)] ["保留谐波" (count kept)] ["均方根误差" e]]
          :steps [["标注真值" "有效谐波为 2, 6, 18. 干扰为 27, 93."]
                  ["限带求导" (str "保留 " (mapv first kept) ", 每项 cos(ωn) 变为 −ω sin(ωn).")]]
          :lines [["理想导数" (points t #(synth truth %))] ["滤波结果" (points t #(synth kept %))]]})))
   (lab 25 "开方能否稳定计数方差" "按 Poisson 概率递推作有限求和. 比较小计数时的实际方差与一阶近似 1/4."
     [["平均计数 λ" 0.5 30 0.5 5]]
     (fn [[l]]
       (let [v (fn [x] (let [ps (reductions (fn [p i] (* p (/ x i))) (exp (- x)) (range 1 121))]
                           (- x (sq (sum (map-indexed (fn [i p] (* (sqrt i) p)) ps))))))]
         {:metrics [["原方差" l] ["开方后" (v l)] ["一阶近似" 0.25]]
          :steps [["近似" "Var(√X) ≈ (1/(2√λ))²λ = 1/4."]
                  ["核验" (str "对 0…120 求 E√X, 用 λ−(E√X)² 得 " (fmt (v l)) ". 低计数时偏差不能忽略.")]]
          :lines [["开方后方差" (points (linspace 0.5 30 59) v)] ["一阶值" [[0.5 0.25] [30 0.25]]] ["当前" [[l (v l)]]]]})))
   (scenario 27 "物理学家要求逐段调参数" "实验员了解信号形状, Kaiser 熟悉滤波设计. 谁检验选择偏差?" "安排一条分析路径"
     [["按眼前的峰调" "同一批数据中每一段都选最容易显出峰的截止值." "多次筛选给随机波动提供了入选机会." "必须报告这些选择所用的自由度."]
      ["先做合成实验" "由实验员指定候选形状, 用模拟数据选择并冻结规则." "设计者和实验员共同确认对窄峰的影响, 再用于实测." "结论依赖模拟模型, 仍需独立数据复核."]])
   (lab 32 "为什么中值能保住阶跃" "高平台在第 0 格降为低平台. 加一个孤立异常点, 比较中心滑动平均与中位数."
     [["半窗" 1 5 1 2] ["异常点位置" -7 7 1 -4] ["异常幅度" -2 3 0.5 2]]
     (fn [[m j a]]
       (let [u #(+ (if (neg? %) 1 0) (if (= j %) a 0)) win #(map u (range (- % m) (+ % m 1)))
             avg #(/ (sum (win %)) (inc (* 2 m))) med #(nth (sort (win %)) m) t (range -11 12)]
         {:metrics [["中央平均" (avg 0)] ["中央中位数" (med 0)]]
          :steps [["排序" (str "中央窗为 " (vec (sort (win 0))) ".")] ["比较" (str "排名第 " (inc m) " 的数由多数一侧决定. 平均值受每一个读数影响.")]]
          :lines [["读数" (points t u)] ["平均" (points t avg)] ["中值" (points t med)]]})))
   (lab 34 "时域和频域不能同时任意收紧" "取能量归一的高斯脉冲. 比较 |g|² 与其频谱功率各自的标准差."
     [["时间标准差 σ" 0.1 2 0.1 0.5]]
     (fn [[s]]
       (let [f (/ 0.5 tau s) t (linspace -4 4 180)]
         {:metrics [["时宽" s] ["频宽" f] ["乘积" (* s f)]]
          :steps [["高斯变换" "g(t) 正比于 exp(−t²/(4σ²)), 变换后幅度正比于 exp(−4π²σ²f²)."]
                  ["平方后读方差" "频率按周数计, 标准差为 1/(4πσ). 图中两条功率曲线各自按峰值归一."]]
          :lines [["时间切面" (points t #(gauss % 0 s))] ["频率切面" (points t #(gauss % 0 f))]]})))
   (lab 35 "渔网决定能观察到的最小尺寸" "假设示例海域有 1 到 12 级大小, 网孔以下全部漏过."
     [["网孔等级" 1 11 1 5]]
     (fn [[k]]
       (let [g #(- 13 %) t (range 1 13)]
         {:metrics [["捕获最小级" k] ["漏掉比例" (pct (/ (sum (map g (range 1 k))) (sum (map g t))))]]
          :steps [["观察算子" (str "等级小于 " k " 的计数统一乘 0.")] ["反推限制" "捕获记录中的零可能来自筛选, 无法单独确定海里有无小鱼."]]
          :bars (mapv #(vector (str %) (g %) (if (< % k) 0 (g %))) t) :legend ["示意鱼群" "网内"]})))])
