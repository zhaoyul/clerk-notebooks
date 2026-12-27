(ns emmy.catalog
  "展项与参数. 滑块规范依次为键, 名称, 最小值, 最大值, 步长, 初值.")

(def axes [[:a "长半轴 a" 1.45 3.2 0.05 2.6] [:b "半轴 b" 1.1 2.8 0.05 1.85]
           [:c "半轴 c" 0.8 2.3 0.05 1.48]])
(def shell (into [[:speed "切向初速" 0.2 4 0.05 2.25] [:gravity "重力 g" 0 9.8 0.1 1.8]
                  [:mass "质量 m" 0.5 3 0.1 1]] axes))
(def bob [[:gravity "重力 g" 0.5 16 0.1 9.8] [:length "杆长 ℓ" 0.55 2.4 0.05 1]])
(def knot [[:p "绕轴次数 p" 1 9 1 3] [:q "绕管次数 q" 1 9 1 2]])
(def shape [[:width "形状参数" 0.45 1.25 0.01 0.9]
            [:density "网格细分" 16 48 2 32]
            [:opacity "曲面强度" 0.25 1 0.01 0.87]])
(def particle [[:x0 "初始位置" -1.7 1.7 0.05 -1.15] [:v0 "初始速度" -2.8 2.8 0.05 1.35]])

(def exhibits
  [{:id :coupled :group "力学" :title "椭球上的双质点" :en "Coupled ellipsoid"
    :formula "U = mg(z₁ + z₂) + ½ k (d − ℓ₀)²"
    :note "两颗珠子被弹簧牵引, 同时只能沿椭球面滑动. 把劲度调到零, 看它们如何分道扬镳."
    :controls (into [[:stiffness "弹簧劲度 k" 0 12 0.1 3.2] [:rest "自然长度 ℓ₀" 0.45 3.5 0.05 1.85]] shell)}
   {:id :ellipsoid :group "力学" :title "三轴椭球" :en "Geodesic under gravity"
    :formula "x²/a² + y²/b² + z²/c² = 1"
    :note "将重力调到零, 再让三根半轴相等. 此时自由质点沿球面大圆运动."
    :controls shell}
   {:id :torus :group "力学" :title "环面测地线" :en "Toroidal geodesics"
    :formula "2L = (R + r cos v)² u̇² + r² v̇²"
    :note "增大纬向初速, 观察珠子能否跨过环面内缘. 总能量与绕轴角动量都应保持不变."
    :controls [[:latitude "起始纬角 v" -3.14 3.14 0.01 1.1]
               [:longitude-speed "经向角速度" 0.1 2 0.01 0.63] [:latitude-speed "纬向角速度" -3 3 0.05 1.85]
               [:R "主半径 R" 1.5 2.6 0.05 1.85] [:r "管半径 r" 0.4 1.1 0.05 0.82]]}
   {:id :double :group "力学" :title "混沌双摆" :en "Sensitivity to initial conditions"
    :formula "L = ½ℓ²(2α̇² + β̇² + 2α̇β̇ cos(α−β)) + gℓ(2 cos α + cos β)"
    :note "两组双摆只差一个很小的初始角. 等待末端轨迹分离, 再比较能量漂移和位置差."
    :controls (into [[:theta "上杆初始角" -3.1 3.1 0.01 2.28] [:beta "下杆初始角" -3.1 3.1 0.01 1.38]
                     [:delta "初始角差" 0 0.08 0.001 0.012]] bob)}
   {:id :pendulum :group "力学" :title "单摆相图" :en "Phase portrait"
    :formula "θ̈ = −(g / ℓ) sin θ"
    :note "橙线标出振荡与连续旋转的边界. 增大角速度, 让相点跨过它. 横轴在 ±π 处折回."
    :controls (into [[:theta "初始角 θ" -3.14 3.14 0.01 1.83] [:omega "初始角速度" -9 9 0.1 1.2]] bob)}
   {:id :well :group "力学" :title "四次方势阱" :en "Quartic well"
    :formula "V(x) = αx⁴ + βx² + γx"
    :note "把 β 从负调到正, 让两个势阱合并. 质点高度表示势能, 右侧相图显示同一时刻的速度."
    :controls (into [[:alpha "四次项 α" 0.15 1.25 0.05 0.5] [:beta "二次项 β" -2 2 0.05 -1.25]
                     [:gamma "倾斜量 γ" -1 1 0.05 0.15]] particle)}
   {:id :oscillator :group "力学" :title "三维谐振子" :en "Lissajous in space"
    :formula "qᵢ(t) = Aᵢ cos(ωᵢ t + φᵢ)"
    :note "三个正交方向独立振动. 选择小整数的频率比, 再轻微改变其中一项, 比较轨道闭合的时间."
    :controls [[:wx "角频率 ωₓ" 1 7 0.05 2] [:wy "角频率 ωᵧ" 1 7 0.05 3] [:wz "角频率 ω_z" 1 7 0.05 5]]}
   {:id :knot :group "几何" :title "环面纽结管" :en "Torus knot"
    :formula "P(t, φ) = f(t) + ρ (N cos φ + B sin φ)"
    :note "试试 (3, 2) 三叶结和 (5, 2) 五叶结. 若 p 与 q 不互素, 这条参数曲线会重复描绘同一路径."
    :controls (conj knot [:width "管半径 ρ" 0.04 0.32 0.01 0.18])}
   {:id :frenet :group "几何" :title "沿曲线旅行" :en "Frenet–Serret frame"
    :formula "T = f′ / |f′|      N = T′ / |T′|      B = T × N"
    :note "青色切向量指向前进方向, 橙色法向量指向弯曲内侧, 紫色副法向量垂直于前两者."
    :controls (conj knot [:offset "起点 t" 0 6.28 0.01 0.12])}
   {:id :mobius :group "几何" :title "莫比乌斯带" :en "Möbius strip"
    :formula "r = R + v cos(u/2)    z = v sin(u/2)"
    :note "沿边缘走一圈抵达另一侧, 两圈才回到起点. 追随亮点验证这条带子只有一条边." :controls shape}
   {:id :bagel :group "几何" :title "克莱因环" :en "Klein bagel"
    :formula "r + iz = R + w exp(iu/2) (sin v + i sin 2v)"
    :note "让一个 8 字形截面沿圆周前进, 同时扭转半圈. 旋转视角寻找自交曲线." :controls shape}
   {:id :klein :group "几何" :title "克莱因瓶" :en "Klein bottle"
    :formula "r(u) = w (2 − cos u)"
    :note "瓶颈穿过瓶身后从内部接回底部. 自交是这个曲面浸入三维空间的结果." :controls shape}
   {:id :conoid :group "几何" :title "普吕克锥面" :en "Plücker’s conoid"
    :formula "x = v cos u    y = v sin u    z = h sin 2u"
    :note "一条水平直线绕竖轴旋转, 高度按二倍角起伏. 旋转到侧面, 看网格如何穿过中心轴." :controls shape}
   {:id :dual :group "微积分" :title "对偶数与切线" :en "Forward differentiation"
    :formula "ε² = 0    f(x + ε) = f(x) + f′(x) ε"
    :note "拖动粉色采样点, 橙色切线跟着改变. ε 的系数由运算规则逐层传递."
    :controls [[:choice "函数" ["sin(x²)" "x cos x" "exp(sin x)" "(sin x + x)²"] 0]
               [:x "采样位置 x" -2.8 2.8 0.01 0.94]]}
   {:id :taylor :group "微积分" :title "泰勒逼近" :en "Taylor series"
    :formula "Pₙ(x) = ∑ f⁽ᵏ⁾(0) xᵏ / k!"
    :note "青线为原函数, 橙线为多项式. 对 log(1+x) 试试 x > 1, 观察增加阶数是否仍有帮助."
    :controls [[:choice "函数" ["sin x" "exp x" "log(1+x)"] 0] [:order "最高次数 n" 0 12 1 5]
               [:x "比较位置 x" -3 3 0.01 2.4]]}
   {:id :algebra :group "微积分" :title "三阶导数的山谷" :en "Function algebra"
    :formula "z = D³ tanh(x) + sin(y − φ)"
    :note "拖动平面上的粉色点平移三阶导数曲线. 阴影标出它低于 cos x 的区间. 切到曲面观察相位 φ."
    :controls [[:mode "表示" ["三维曲面" "二维不等式"] 0] [:phase "相位 φ" -3.14 3.14 0.01 0.7]]}
   {:id :views :group "微积分" :title "一个式子, 四种读法" :en "Symbolic expressions"
    :formula "sin² x + cos² x = 1"
    :note "拖动 x, 观察两项相加得到的紫线. 将三角恒等式换成乘积求导, 比较化简前后的公式和结构."
    :controls [[:choice "示例" ["三角恒等式" "乘积求导"] 0]
               [:view "视图" ["化简公式" "化简结构" "原始公式" "原始结构"] 2] [:x "角度 x" -3.14 3.14 0.01 0.84]]}
   {:id :compiler :group "微积分" :title "从符号到程序" :en "Common subexpressions"
    :formula "f(t) = sin(t²) + cos(t²)"
    :note "Emmy 对信号求导并提取重复的平方项. 切换编译目标查看实际生成的代码."
    :controls [[:view "编译目标" ["JavaScript" "Clojure" "导数公式"] 0] [:x "输入 t" -3 3 0.01 1.25]]}
   {:id :rule :group "实验" :title "元胞自动机" :en "Elementary cellular automata"
    :formula "i = 4L + 2C + R      next = (rule >> i) & 1"
    :note "点击顶行修改种子, 或点击下方任意一条邻域规则反转输出. 试试 30, 90 和 110."
    :controls [[:rule "规则编号" 0 255 1 30] [:depth "演化代数" 12 80 1 48]]}
   {:id :playground :group "实验" :title "改写势能" :en "Editable potential"
    :formula "F(x) = − D V(x)      ẍ = F(x)"
    :note "直接编辑 Clojure 算术表达式. 使用 x, +, -, *, sin, cos, square, fourth. 也可输入 (fn [x] (square x)). 按运行或 ⌘/Ctrl + Enter 重新求导."
    :controls particle}])

(defn find-item [id] (first (filter #(= id (:id %)) exhibits)))
(defn defaults [item] (into {} (map (juxt first last) (:controls item))))
(defn space? [id p]
  (or (#{:coupled :ellipsoid :torus :oscillator :knot :frenet :mobius :bagel :klein :conoid} id)
      (and (= id :algebra) (zero? (:mode p)))))
