(ns hamming.learn.l20
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all]))
(def sections [[1 "输入误差能传多远"] [15 "从切线外推到预测校正"] [20 "训练器的验收目标"]
               [25 "耦合, 反馈与灵敏度"] [37 "利用不稳定性解边值问题"] [45 "随机开关与模式错觉"]
               [50 "独立验证和盲法"]])
(defn- target [k x] (let [z (* k x)] (ln (+ z (sqrt (inc (sq z)))))))
(defn- path [k slope]
  ;; Velocity Verlet, finite horizon x=3. Stop a runaway path before sinh overflows.
  (loop [i 0 y 0.0 v slope out [[0 0]]]
    (if (or (>= i 150) (> (abs y) 7)) out
      (let [a (fn [j z] (- (Math/sinh z) (* k j 0.02))) half (+ v (* 0.01 (a i y)))
            z (+ y (* 0.02 half)) j (inc i)]
        (recur j z (+ half (* 0.01 (a j z))) (conj out [(* 0.02 j) z]))))))
(defn- bracket [k n]
  (nth (iterate (fn [[a b]]
                  (let [m (* 0.5 (+ a b)) y (second (peek (path k m)))]
                    (if (> y (target k 3)) [a m] [m b]))) [0.0 (double k)]) n))
(defn- trial [seed n]
  (let [r (rng seed)]
    (vec (repeatedly n #(if (< (r) 0.5) 1 0)))))
(def models
  [(lab 8 "同心圆上的方向场" "沿同一圆周移动. 箭头斜率由位置的半径平方确定, 并不沿圆的切线."
     [["半径" 0.2 1.6 0.1 1] ["角度" 0 360 5 45 "°"]]
     (fn [[r d]]
       (let [t (Math/toRadians d) x (* r (Math/cos t)) y (* r (Math/sin t))
             line (fn [a b l color] (let [m (+ (sq a) (sq b)) w (/ l (sqrt (inc (sq m))))]
                                      (str "<path d='M" (- a w) " " (- b (* m w)) "l" (* 2 w) " " (* 2 m w) "' stroke='" color "' stroke-width='.027'/>")))]
         {:metrics [["x" x] ["y" y] ["斜率" (+ (sq x) (sq y))]]
          :steps [["定位" (str "x=r cos θ, y=r sin θ. 当前点 (" (fmt x) ", " (fmt y) ").")]
                  ["代回" (str "y′=x²+y²=r²=" (fmt (sq r)) ".")]]
          :legend ["等斜线" "当前位置"] :svg (str "<g transform='translate(350 139) scale(71 -71)'>"
             (apply str (for [a (range -10 11) b (range -5 6)] (line (* a 0.33) (* b 0.33) 0.12 "#7893af")))
             "<circle r='" r "' fill='none' stroke='#69e3ca' stroke-width='.022'/>" (line x y 0.24 "#ffb878")
             "<circle cx='" x "' cy='" y "' r='.052' fill='#ffb878'/></g>")})))
   (lab 14 "先发散再收缩的误差管" "对 y′=−2xy, 两条解的距离也满足同一方程. 改变扰动发生的横坐标."
     [["起点" -2.5 0.5 0.1 -1.5] ["初始偏差" 0.01 0.1 0.01 0.03]]
     (fn [[a e]]
       (let [x (linspace a 2.5 140) u #(exp (- (sq %))) g #(* e (/ (u %) (u a)))]
         {:metrics [["最大偏差" (g (max 0 a))] ["终点偏差" (g 2.5)]]
          :steps [["分离变量" "误差 δ(x)=δ(a) exp(a²−x²)."]
                  ["传播" (str "x=2.5 时放大倍率为 " (fmt (/ (g 2.5) e)) ".")]]
          :lines [["参考" (points x u)] ["上界" (points x #(+ (u %) (g %)))] ["下界" (points x #(- (u %) (g %)))]]})))
   (lab 17 "把两端斜率平均" "从 x=0, y=1 沿 y′=−2xy 走到 x=1. Euler 只看左端, 校正再看预测端."
     [["步数" 2 32 1 4]]
     (fn [[n]]
       (let [h (/ 1.0 n) calc (fn [fix?] (reductions (fn [y i] (let [a (* -2 i h y) pred (+ y (* h a)) b (* -2 (inc i) h pred)]
                                                            (if fix? (+ y (* 0.5 h (+ a b))) pred))) 1.0 (range n)))
             x (map #(* % h) (range (inc n))) a (calc false) b (calc true)]
         {:metrics [["Euler 末值" (last a)] ["校正末值" (last b)] ["精确" (exp -1)]]
          :steps [["预测" (str "首步左端斜率 0, 预测 y(" (fmt h) ")=1.")]
                  ["校正" (str "首步平均斜率为 −h, 校正值 " (fmt (second b)) ".")]]
          :lines [["切线" (mapv vector x a)] ["校正" (mapv vector x b)] ["精确" (points (linspace 0 1 81) #(exp (- (sq %))))]]})))
   (lab 19 "多分量是否一起接受这一步" "示例用 y′=−y 和 z′=−4z. 每个分量初值为 1, 用预测校正差作局部指标."
     [["步长" 0.01 0.25 0.01 0.1] ["容差" 0.01 0.25 0.01 0.05]]
     (fn [[h d]]
       (let [a (* 0.5 h h) b (* 16 a)]
         {:metrics [["慢分量" a] ["快分量" b] ["整步" (if (<= b d) "接受" "重算")]]
          :steps [["先分量比较" "对线性衰减率 λ, 两估计相差 (λh)²/2."]
                  ["共同推进" (str "最大差 " (fmt b) " 与 " (fmt d) " 比, 拒绝时所有分量一起回退.")]]
          :bars [["慢" a d] ["快" b d]] :legend ["预测校正差" "容差"]})))
   (lab 24 "位置相近, 加速度却不同" "仿照训练器的验收分歧, 给平滑路径叠加小幅周期误差. 分开比较位置与加速度的误差尺度."
     [["位置波纹" 0.001 0.01 0.001 0.002] ["每秒周数" 1 12 1 6]]
     (fn [[e f]]
       (let [w (* 2 Math/PI f) q (* e w w) t (linspace 0 1 240)]
         {:metrics [["位置误差幅值" e] ["加速度误差幅值" q] ["倍率" (sq w)]]
          :steps [["路径差" (str "Δx=" (fmt e) " sin(ωt), ω=" (fmt w) ".")]
                  ["求两次导" "Δa=−ω²Δx. 即使位移难以分辨, 加速度也可能影响感受."]]
          :lines [["加速度差" (points t #(* (- q) (Math/sin (* w %))))] ["位置差" (points t #(* e (Math/sin (* w %))))]]})))
   (lab 27 "两个衰减过程连接后会怎样" "用抽象双变量递推解释为何单独测试会漏掉联动. 不使用原系统的工程参数."
     [["自保持 a" 0.5 0.95 0.05 0.8] ["互相影响 b" 0 0.5 0.05 0.25]]
     (fn [[a b]]
       (let [r (+ a b) t (range 21)]
         {:metrics [["同向倍率" r] ["反向倍率" (- a b)] ["同向趋势" (cond (> r 1) "增长" (< r 1) "衰减" :else "保持")]]
          :steps [["写对称递推" "x′=ax+by, y′=bx+ay. 单独观察时只剩 a."]
                  ["改看和与差" (str "x+y 每步乘 " (fmt r) ", x−y 每步乘 " (fmt (- a b)) ".")]]
          :lines [["分开" (points t #(pow a %))] ["同向" (points t #(pow r %))] ["反向" (points t #(pow (- a b) %))]]})))
   (lab 30 "粗糙表格的局部误差和整体误差" "以归一化表格作教学演示. 比较独立扰动与同号偏差经过等权平均后的量级."
     [["输入标准差" 1 20 1 10 "%"] ["取样点" 2 25 1 10]]
     (fn [[s n]]
       (let [t (range 1 26) g #(/ s (sqrt %))]
         {:metrics [["独立平均后的标准差" (g n) "%"] ["共模标准差" s "%"]]
          :steps [["局部不确定性" "设每个点的归一化读数有相同标准差, 平均时每项权重为 1/n."]
                  ["独立和共模" (str "独立时方差缩到 1/" n ", 若全部同向同量则无衰减. 取平均不保证抵消偏差.")]]
          :lines [["独立" (points t g)] ["完全相关" [[1 s] [25 s]]] ["当前" [[n (g n)]]]]})))
   (lab 34 "Black 负反馈把精度要求放在哪里" "开环倍率为 −A, 反馈系数 β 默认 0.1. 对比实际闭环增益与大倍率极限."
     [["log₁₀ A" 1 10 1 9] ["反馈比 β" 0.05 0.2 0.005 0.1]]
     (fn [[m b]]
       (let [a (pow 10 m) g #(/ (- %) (inc (* b %))) q (/ 1.0 (inc (* a b)))]
         {:metrics [["闭环倍率" (g a)] ["极限" (/ -1.0 b)] ["开环相对灵敏度" q]]
          :steps [["列方程" "y=−A(x+βy), 故 y/x=−A/(1+Aβ)."]
                  ["求相对灵敏度" (str "对 A 为 " (fmt q) ", 对 β 为 " (fmt (- q 1)) ".")]]
          :axes ["log₁₀ A" "闭环倍率"] :lines [["实际" (points (linspace 0 10 100) #(g (pow 10 %)))] ["极限" [[0 (/ -1.0 b)] [10 (/ -1.0 b)]]] ["本次" [[m (g a)]]]]})))
   (lab 41 "双曲正弦方程的平衡曲线" "令 y″=0 得局部平衡曲线. 它只提示远端边界, 一般不是微分方程的完整解."
     [["k" 0.2 5 0.2 1] ["偏移量" -0.3 0.3 0.05 0.1]]
     (fn [[k e]]
       (let [t (linspace 0.1 5 120) g #(- (Math/sinh (+ e (target k %))) (* k %))]
         {:metrics [["x=5 的平衡值" (target k 5)] ["偏移后 y″" (g 5)]]
          :steps [["反函数" "y₀=asinh(kx)=ln(kx+√(1+k²x²)), 远处近似 ln(2kx)."]
                  ["扰动" (str "偏移 " (fmt e) ", 一阶斜率因子 cosh(y₀) 在 x=5 处为 " (fmt (Math/cosh (target k 5))) ".")]]
          :lines [["平衡曲线" (points t #(target k %))] ["扰动后的曲率项" (points t g)]]})))
   (lab 44 "沿沙脊寻找初始斜率" "把无穷远边界替换为 y(3)=asinh(3k), 以步长 0.02 做有限区间演示. 发散过快时提前停止."
     [["k" 0.2 3 0.2 1] ["二分次数" 1 22 1 7]]
     (fn [[k n]]
       (let [[a b] (bracket k n) m (/ (+ a b) 2) p (path k m)]
         {:metrics [["下界" a] ["上界" b] ["斜率区间宽" (- b a)] ["中值轨迹到达 x" (first (peek p))]]
          :steps [["构造区间" "初始斜率取 0 到 k. 下界向下脱离, 上界从直线 kx 向上脱离."]
                  ["按偏向缩小" (str "高于目标就下调上界, 低于目标就上调下界. " n " 次后宽度 k/2ⁿ.")]
                  ["谨慎解释" "二分缩小的是离散有限边值问题的区间, 另需检查步长和远端截断."]]
          :lines [["低斜率" (path k a)] ["高斜率" (path k b)] ["中值" p] ["平衡参照" (points (linspace 0 3 75) #(target k %))]]})))
   (lab 47 "从十二个开关里挑出最像规律的一个" "按书中随机灯装置生成独立开关位与灯色. 只用训练组挑选, 再用独立组核验."
     [["每组试验数" 10 120 5 30] ["随机种子" 1 60 1 7]]
     (fn [[n z]]
       (let [acc (fn [seed] (let [v (trial seed (* 13 n)) y (take n v)]
                              (mapv (fn [i] (/ (sum (map #(if (= %1 %2) 1 0) y (drop (* i n) v))) n)) (range 1 13))))
             a (acc z) b (acc (+ z 2121)) i (apply max-key a (range 12))]
         {:metrics [["最像规律的开关" (inc i)] ["训练" (pct (a i))] ["独立核验" (pct (b i))]]
          :steps [["立假设" "逐个比较某一位与灯色相同的比例, 挑最高者."] ["新数据" (str "固定第 " (inc i) " 位, 不准在核验组重选. 随机机制的理论命中率为 1/2.")]]
          :bars (mapv (fn [j] [(str (inc j)) (a j) (b j)]) (range 12)) :legend ["训练" "核验"]})))
   (scenario 52 "怎样避免把模拟当作墨迹测验" "模型反复调整后恰好复现目标. 选择下一轮检验程序." "谁先看到结论"
     [["继续调整" "看完检验结果再改变初始假设." "观察者的偏好与模型的证据难以分开." "如果数据也指导了调参, 就不再是独立检验."]
      ["留出并盲评" "事先冻结规则, 隐去方案身份, 由独立人员对未用过的结果评分." "评价者较难偏袒自己偏好的模型." "仍需检查数据代表性和假设, 盲评不能消除共同的建模错误."]])])
