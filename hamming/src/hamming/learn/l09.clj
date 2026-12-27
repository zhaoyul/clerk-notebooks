(ns hamming.learn.l09
  (:require [hamming.prob.math :refer :all] [hamming.learn.core :refer :all]))

(def sections [[1 "相遇、距离与维数"] [9 "从梯形求积到 Stirling 公式"] [28 "渐近等价与绝对误差"]
               [34 "把阶乘延伸到半整数"] [50 "从高斯积分求球体积"] [68 "外壳占了多少体积"]
               [72 "对角线与随机方向"] [89 "中心球何时穿出立方体"] [102 "度量改变了圆的形状"]])

(defn- g [x] (cond (== x 1) 1.0 (== x 0.5) (sqrt Math/PI) :else (* (dec x) (g (dec x)))))
(defn- volume [n r] (/ (pow (* Math/PI r r) (/ n 2.0)) (g (inc (/ n 2.0)))))
(defn- angle [c] (Math/toDegrees (Math/acos (max -1.0 (min 1.0 (double c))))))
(defn- logfac [n] (sum (map ln (range 1 (inc n)))))
(defn- stir [n] (* (sqrt (* 2 Math/PI n)) (pow (/ n Math/E) n)))
(defn- walk [d n]
  ;; Count the first return exactly via renewal. Use two equal independent 1-D walks
  ;; for the planar probability and condition on how many steps use the third axis.
  (let [u (fn [i] (binom (* 2 i) 0.5 i))
        p (mapv (fn [k] (case d 1 (u k) 2 (sq (u k))
                          3 (sum (for [j (range (inc k))]
                                   (* (binom (* 2 k) (/ 1.0 3) (* 2 j)) (u j) (sq (u (- k j))))))))
                (range (inc n)))
        firsts (reduce (fn [fs k] (conj fs (- (p k) (sum (for [j (range 1 k)] (* (fs j) (p (- k j))))))))
                       [0] (range 1 (inc n)))]
    (mapv vector (range 0 (inc (* 2 n)) 2) (reductions + firsts))))

(def models
 [(lab 3 "鱼在水面与海中游走" "用等概率格点步行模拟书中的相遇比喻. 计算有限步内至少一次回到原点的概率, 不代替真实动物行为."
       [["最多几对步" 1 34 1 15]]
       (fn [[n]]
         (let [[a b c] (map #(walk % (long n)) [1 2 3])]
           {:lines [["直线" a] ["平面" b] ["空间" c]] :axes ["最多步数" "首次返回累计概率"]
            :metrics [["一维" (last (last a))] ["二维" (last (last b))] ["三维" (last (last c))]]
            :steps [["偶数步" (str "奇数步不能回到原点. 检查 2 至 " (* 2 n) " 步.")]
                    ["计算返回" "一维 u₂ₖ=C(2k,k)/4ᵏ. 平面旋转坐标后两轴独立, 概率为 u₂ₖ². 三维按竖直步数作加权平均."]
                    ["剔除重复" (str "fₜ=uₜ−Σⱼ<ₜ fⱼuₜ₋ⱼ, 只计首次返回. 本次平面比空间高 " (pct (- (last (last b)) (last (last c)))) " (概率差).")]]})))
  (lab 7 "长方体对角线的逐维累积" "先取 3 与 4 两条边, 从第三个坐标起加入长度相同的新边."
       [["维数 n" 3 40 1 3] ["新增边长" 1 8 1 2]]
       (fn [[n x]]
         (let [d #(sqrt (+ 25 (* (- % 2) (sq x))))]
           {:metrics [["对角线" (d n)] ["平方和" (sq (d n))]]
            :lines [["D" (points (range 2 (inc n)) d)]] :axes ["坐标数" "对角线长"]
            :steps [["正交" "前两维有 3²+4²=25. 新坐标垂直于旧平面."]
                    ["递推" (str "D²=25+" (- n 2) "×" x "², 开方得 " (fmt (d n)) ".")]]})))
  (lab 20 "积分如何补回两个端点" "图 9.2 的单位宽梯形. 改变右端点, 比较梯形面积、积分和对数和."
       [["右端 n" 2 30 1 6]]
       (fn [[n]]
         (let [s (logfac n) t (- s (* 0.5 (ln n))) i (+ 1 (* n (dec (ln n))))]
           {:metrics [["∫ ln x dx" i] ["梯形面积" t] ["ln(n!)" s]]
            :lines [["ln x" (points (linspace 1 n 120) ln)] ["梯形顶边" (points (range 1 (inc n)) ln)]]
            :axes ["x" "高度"]
            :steps [["分部积分" (str "[x ln x−x]₁ⁿ = " (fmt i))]
                    ["加半个端点" (str "T + ln(n)/2 = " (fmt t) " + " (fmt (* 0.5 (ln n))) " = " (fmt s) ".")]
                    ["检查凹性" (str "弦在曲线下方. 积分比梯形和多 " (fmt (- i t)) ".")]]})))
  (lab 24 "恢复指数和未知常数" "反算 Cₙ=n!/(nⁿe⁻ⁿ√n). 与直接积分留下的 e 和渐近常数对照."
       [["阶数 n" 2 100 1 10]]
       (fn [[n]]
         (let [c #(exp (- (logfac %) (* (+ % 0.5) (ln %)) (- %))) a (sqrt (* 2 Math/PI))]
           {:metrics [["Cₙ" (c n)] ["√(2π)" a] ["相对偏差" (pct (dec (/ (c n) a)))]]
            :lines [["实算" (points (range 1 (inc n)) c)] ["极限" [[1 a] [n a]]] ["粗估" [[1 Math/E] [n Math/E]]]]
            :steps [["去掉主项" (str "ln Cₙ = ln(n!)−(n+1/2)ln n+n = " (fmt (ln (c n))))]
                    ["指数还原" (str "Cₙ = " (fmt (c n)) ". 有限项结果可以支持猜测, 不能单凭这张图证明极限.")]]})))
  (lab 27 "重算 Stirling 表" "沿表格从 1 移向更大的阶数. 观察绝对误差和比值的相反趋势."
       [["n" 1 50 1 5]]
       (fn [[n]]
         (let [r #(/ (stir %) (fac %))]
           {:metrics [["近似" (stir n)] ["n!" (fac n)] ["近似 / 真值" (r n)] ["相差" (- (fac n) (stir n))]]
            :lines [["比值" (points (range 1 (inc n)) r)] ["目标" [[1 1] [(max n 2) 1]]]]
            :steps [["代入" (str "√(2πn)(n/e)ⁿ = " (fmt (stir n)))]
                    ["比较" (str "相对误差 " (pct (- 1 (r n))) ", 绝对误差是该比例乘 " (fmt (fac n)) ".")]]})))
  (lab 33 "相差越来越大也可以渐近等价" "原书 f=n+√n, g=n. 幂指数滑到 1 时, 比值还趋近 1 吗?"
       [["n" 1 500 1 100] ["余项指数 α" 0 1 0.05 0.5]]
       (fn [[n a]]
         (let [diff #(pow % a) rel #(pow % (dec a)) xs (linspace 1 n 80)]
           {:metrics [["差 f−g" (diff n)] ["比 f/g" (inc (rel n))]]
            :lines [["差的常用对数" (points xs #(Math/log10 (diff %)))] ["相对差的常用对数" (points xs #(Math/log10 (rel %)))]]
            :steps [["相减" (str "余项 n^α = " (fmt (diff n)))]
                    ["相除" (str "相对差 n^(α−1) = " (fmt (rel n)) (if (< a 1) ", 最终趋于 0." ", 恒为 1."))]]})))
  (lab 39 "Γ 递推中的边界项" "以 1 或 1/2 为起点, 每次向上递推一阶, 同时查看被积函数."
       [["自变量的两倍 2s" 3 20 1 8]]
       (fn [[k]]
         (let [s (/ k 2.0)]
           {:metrics [["s" s] ["Γ(s−1)" (g (dec s))] ["Γ(s)" (g s)]]
            :lines [["x^(s−1) exp(−x)" (points (linspace 0 (+ 5 (* 2 s)) 160) #(* (pow % (dec s)) (exp (- %))))]]
            :steps [["分部积分" "s>1 时, −x^(s−1)e⁻ˣ 在 0 和无穷远均为 0."]
                    ["降一阶" (str "Γ(s)=(s−1)Γ(s−1)=" (fmt (dec s)) "×" (fmt (g (dec s))) " = " (fmt (g s)))]]})))
  (lab 49 "把高斯积分平方再换极坐标" "用同一半径分别截取圆盘和外接正方形. 两个积分怎样逼近 π?"
       [["截断半径 R" 0.2 4 0.1 2]]
       (fn [[r]]
         (let [disk #(* Math/PI (- 1 (exp (- (sq %))))) box #(* Math/PI (sq (dec (* 2 (cdf (* (sqrt 2) %)))))) xs (linspace 0 r 70)]
           {:metrics [["圆盘积分" (disk r)] ["方形积分 (近似)" (box r)] ["圆盘截断后开方" (sqrt (disk r))]]
            :lines [["圆盘" (points xs disk)] ["正方形" (points xs box)] ["极限 π" [[0 Math/PI] [r Math/PI]]]]
            :steps [["去奇点" "设 x=t², Γ(1/2)=2∫₀^∞e^(−t²)dt. 平方后成为平面上独立的两个积分."]
                    ["圆环求积" (str "角度积分为 2π. 再积 r exp(−r²), 得 π(1−exp(−R²))=" (fmt (disk r)) ".")]
                    ["夹逼" (str "圆外余量 " (fmt (- Math/PI (disk r))) ". 令 R→∞ 再取正平方根, 得 √π.")]]})))
  (lab 56 "由球体积微分求表面积" "比较外加厚度 h 后的精确体积增量和一阶近似."
       [["维数" 1 14 1 3] ["半径 r" 0.5 3 0.1 1] ["厚度 h" 0.01 0.2 0.01 0.05]]
       (fn [[n r h]]
         (let [v (volume n r) a (/ (* n v) r) dv #(- (volume n (+ r %)) v) xs (linspace 0 h 50)]
           {:metrics [["V" v] ["dV/dr" a] ["ΔV" (dv h)] ["线性估计" (* h a)]]
            :lines [["实际增量" (points xs dv)] ["切线" (points xs #(* a %))]] :axes ["厚度" "体积差"]
            :steps [["幂次法则" (str "V=Cₙrⁿ, 所以 A=nV/r=" (fmt a))]
                    ["忽略高阶项" (str "ΔV−Ah=" (fmt (- (dv h) (* a h))) ". 把 h 减半再比较.")]]})))
  (lab 64 "高斯积分决定单位球的体积" "原表的峰值在第几维? 同时核对 Γ 公式和跨两维的递推."
       [["维度 n" 2 32 1 5]]
       (fn [[n]]
         (let [a (volume n 1) prev (volume (- n 2) 1)]
           {:metrics [["Cₙ₋₂" prev] ["Cₙ" a] ["Cₙ₊₁" (volume (inc n) 1)]]
            :lines [["单位球" (points (range 1 34) #(volume % 1))] ["选中" [[n a]]]]
            :steps [["按坐标分离" (str "n 个高斯积分相乘等于 π^(n/2)=" (fmt (pow Math/PI (/ n 2.0))))]
                    ["按半径分层" (str "令 t=r², 同一积分为 CₙΓ(n/2+1), Γ 项为 " (fmt (g (inc (/ n 2.0)))) ".")]
                    ["递推核对" (str "2πCₙ₋₂/n=" (fmt (/ (* 2 Math/PI prev) n)) ". 相同奇偶性的维度可以隔一阶比较.")]]})))
  (lab 67 "固定半径后增加偶数维度" "偶数维下只要比较 πr² 与 k+1, 就知道下一个体积更大还是更小."
       [["半径" 0.5 3 0.1 1] ["半维数 k" 1 60 1 8]]
       (fn [[r k]]
         (let [v #(volume (* 2 %) r) a (* Math/PI r r)]
           {:metrics [["V₂ₖ" (v k)] ["下一项 / 本项" (/ a (inc k))]]
            :lines [["log₁₀ V" (points (range 1 61) #(Math/log10 (v %)))] ["所选 k" [[k (Math/log10 (v k))]]]] :axes ["k" "常用对数"]
            :steps [["约掉阶乘" (str "V₂ₖ=(πr²)ᵏ/k!, 其中 πr²=" (fmt a))]
                    ["判断趋势" (str "下一项倍率 " (fmt (/ a (inc k))) ", k 越大, 该倍率越接近 0.")]]})))
  (lab 70 "越靠近球面, 体积越集中" "从三维、外半径的一半开始, 复现 7/8. 再让外壳只占半径的 1%."
       [["维度" 1 500 1 3] ["外壳相对厚度" 1 99 1 50 "%"]]
       (fn [[n e]]
         (let [r (- 1 (/ e 100.0)) inner (pow r n)]
           {:metrics [["内部" (pct inner)] ["外壳" (pct (- 1 inner))]]
            :bars [["内球" inner] ["外壳" (- 1 inner)]] :legend ["体积分数"]
            :steps [["缩放" (str "半径乘 " (fmt r) ", 体积乘其 " n " 次方.")]
                    ["取余" (str "1−(1−ε)ⁿ=" (fmt (- 1 inner)) ". 均匀体积分布的结论不保证任意目标函数都在边界最优.")]]})))
  (lab 74 "对角线几乎垂直于每条轴" "固定向量的所有分量为 1, 查看它与任意坐标轴的夹角."
       [["维数 n" 1 200 1 10]]
       (fn [[n]]
         (let [a #(angle (/ 1 (sqrt %)))]
           {:metrics [["对角线长" (sqrt n)] ["夹角" (a n) "°"]]
            :lines [["夹角" (points (range 1 201) a)] ["本次" [[n (a n)]]] ["直角" [[1 90] [200 90]]]]
            :steps [["投影" (str "沿任一轴投影长为 1, 除以向量长得 " (fmt (/ 1 (sqrt n))) ".")]
                    ["角度" (str "离 90° 还差 " (fmt (- 90 (a n))) "°.")]]})))
  (lab 82 "两次计算第三条边" "取 x=(3,4), y=(a,b). 由边长反推点积, 再逐坐标核对."
       [["a" -5 5 1 4] ["b" -5 -1 1 -3]]
       (fn [[a b]]
         (let [y (sqrt (+ (sq a) (sq b))) c2 (+ (sq (- a 3)) (sq (- b 4))) dot (+ (* 3 a) (* 4 b))]
           {:metrics [["点积" dot] ["第三边" (sqrt c2)] ["夹角" (angle (/ dot 5.0 y)) "°"]]
            :lines [["x" [[0 0] [3 4]]] ["y" [[0 0] [a b]]] ["差向量" [[a b] [3 4]]]]
            :steps [["余弦定理" (str "(X²+Y²−C²)/2=(25+" (fmt (sq y)) "−" (fmt c2) ")/2=" dot)]
                    ["按坐标展开" (str "3×(" a ")+4×(" b ")=" dot ". 数字为准, 图中两轴比例可不同.")]]})))
  (lab 87 "随机对角线夹角的精确分布" "两条独立 ±1 方向有 k 个分量相反. 看概率如何向直角聚集."
       [["维数" 2 120 1 16] ["与直角的容差" 1 45 1 10 "°"]]
       (fn [[n t]]
         (let [a #(angle (- 1 (/ (* 2.0 %) n))) p #(binom n 0.5 %) xs (range (inc n)) ok #(<= (abs (- 90 (a %))) (+ t 1e-10))]
           {:metrics [["余弦标准差" (/ 1 (sqrt n))] ["落入容差" (pct (sum (map p (filter ok xs))))]]
            :lines [["二项质量" (mapv #(vector (a %) (p %)) xs)] ["容差内" (mapv #(vector (a %) (if (ok %) (p %) 0)) xs)]]
            :axes ["夹角 (度)" "概率质量"]
            :steps [["计数" (str "K~Bin(" n ",1/2), 同号贡献 +1, 异号贡献 −1.")]
                    ["归一化" (str "cos θ=(n−2K)/n. 当前容差覆盖 " (count (filter ok xs)) " 个可能的 K.")]]})))
  (lab 100 "中心球能否超出外框" "正方形、立方体和十维超立方体都取边长 4. 沿轴检查中心球半径."
       [["维数" 2 20 1 10]]
       (fn [[n]]
         (let [r #(dec (sqrt %))]
           {:metrics [["角球数" (pow 2 n)] ["中心半径" (r n)] ["超出量" (max 0 (- (r n) 2))]]
            :lines [["相切半径" (points (range 2 21) r)] ["轴向边界" [[2 2] [20 2]]] ["选定维度" [[n (r n)]]]]
            :steps [["中心距" (str "角球球心坐标为 ±1, 距原点 √n=" (fmt (sqrt n)) ".")]
                    ["外切" (str "减去角球半径 1, 得 " (fmt (r n)) ". 在 n=9 时恰触面, n≥10 时伸出.")]]})))
  (lab 106 "同一方向上的三种单位圆" "从横轴转动射线, 比较 L₁ 菱形、L₂ 圆和 L∞ 正方形与射线的交点."
       [["方向" 0 90 1 30 "°"]]
       (fn [[a]]
         (let [t (Math/toRadians a) c (Math/cos t) s (Math/sin t) r (/ 1 (max c s))
               pt (fn [x y] (str (+ 340 (* 115 x)) "," (- 140 (* 115 y))))]
           {:metrics [["L₁ 半径" (/ 1 (+ c s))] ["L₂ 半径" 1] ["L∞ 半径" r]]
            :svg (str "<g fill='none' stroke-width='2.6'><path stroke='#69e3ca' d='M225 140L340 25L455 140L340 255Z'/><circle stroke='#ffb878' cx='340' cy='140' r='115'/><rect stroke='#91bbff' x='225' y='25' width='230' height='230'/><path stroke='white' d='M340 140L" (pt (* c r) (* s r)) "'/></g>")
            :legend ["绝对值和" "平方和开方" "最大绝对值"]
            :steps [["方向" (str "单位方向为 (" (fmt c) ", " (fmt s) ").")]
                    ["缩放" (str "将方向的范数除到 1, 所需长度为范数倒数. L∞ 取较大分量 " (fmt (max c s)) " 的倒数.")]]})))
  (lab 109 "同一段绕行在三种度量下" "从原点经 (x,y) 到 (4,3), 检查三角不等式何时取等号."
       [["途中 x" -2 6 1 4] ["途中 y" -2 6 1 0]]
       (fn [[x y]]
         (let [row (fn [k f] [k (f 4 3) (+ (f (abs x) (abs y)) (f (abs (- 4 x)) (abs (- 3 y))))])
               data [(row "L₁" +) (row "L₂" #(sqrt (+ (sq %1) (sq %2)))) (row "L∞" max)]]
           {:metrics (mapv (fn [[k d a]] [(str k " 绕行增量") (- a d)]) data)
            :bars data :legend ["直达" "经中途点"]
            :steps [["直达" "三种度量分别得到 4+3=7, √(16+9)=5, max(4,3)=4."]
                    ["比较" (str "经 (" x "," y ") 时 L₁ 走 " (last (first data)) ". 只要横纵坐标都不折返, 这种度量就允许等长绕行.")]]})))])
