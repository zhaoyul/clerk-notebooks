(ns emmy.readout
  "即时读数和配套公式."
  (:require [emmy.dynamics :as d]
            [emmy.formulas :as f]
            [emmy.geometry :as g]
            [emmy.paint :as p]))

(defn- energy [{:keys [origin energy state]}]
  (let [now (energy state)]
    [["总能量 E" (p/fmt now 4)]
     ["能量差 ΔE" (.toExponential (- now origin) 2)]]))

(defn- physics [{:keys [id sim params]}]
  (let [{:keys [state]} sim [a b] (when (vector? state) state)
        [e de] (energy sim)]
    (case id
      :double [["末端间距" (p/fmt (* (:length params)
                                      (g/norm (g/sub (second (d/bob a)) (second (d/bob b))))) 4)] e de]
      :ellipsoid [["切向速率" (p/fmt (g/norm (first b)) 3)] e de]
      :coupled [["两点距离" (p/fmt (g/norm (g/sub (first a) (second a))) 3)] e de]
      :torus [["轴向角动量" (p/fmt (* (g/sq (+ (:R params) (* (:r params) (g/cos b)))) (nth state 2)) 4)] e de]
      :pendulum [["角速度 ω" (p/fmt b 3)] e de]
      :oscillator [["位移 |q|" (p/fmt (g/norm (first ((:points sim) state))) 3)] e de]
      (:well :playground) [["位置 x" (p/fmt a 3)] e de])))

(defn metrics [{:keys [id sim time params rows] :as scene}]
  (let [{:keys [x p q offset phase choice order rule depth width]} params]
    (if sim (physics scene)
        (case id
          :dual (let [[v dv] (f/derivative choice x)]
                  [["自变量 x" (p/fmt x)] ["函数值" (p/fmt v 4)] ["ε 系数" (p/fmt dv 4)]])
          :taylor (let [v (f/true-value choice x) estimate (f/poly (f/coefficients choice order) x)]
                    [["真实值" (p/fmt v 4)] ["近似值" (p/fmt estimate 4)] ["绝对误差" (.toExponential (g/abs (- v estimate)) 2)]])
          :algebra (if (= 1 (:mode params))
                     [["平移 φ" (p/fmt phase)] ["曲线在 φ 处" (p/fmt (g/third 0))]
                      ["cos φ" (p/fmt (g/cos phase) 3)]]
                     [["相位 φ" (p/fmt phase)] ["D³ tanh(0)" (p/fmt (g/third 0))]
                      ["曲面 z(0,0)" (p/fmt (- (g/third 0) (g/sin phase)) 3)]])
          :compiler (let [a ((g/kernel :slope) x)
                          b (* 2 x (- (g/cos (* x x)) (g/sin (* x x))))]
                      [["编译 Df" (p/fmt a 4)] ["手算 Df" (p/fmt b 4)] ["绝对误差" (.toExponential (g/abs (- a b)) 1)]])
          :views (if (= choice 1)
                   [["第一项 x + 1" (p/fmt (inc x))] ["第二项 x + 2" (p/fmt (+ 2 x))]
                    ["总和 2x + 3" (p/fmt (+ 3 (* 2 x)))]]
                   [["sin² x" (p/fmt (g/sq (g/sin x)) 4)]
                    ["cos² x" (p/fmt (g/sq (g/cos x)) 4)] ["总和" "1"]])
          :rule (let [i (mod (int (* time 9)) depth)]
                  [["规则" rule] ["当前行" (inc i)] ["活跃格数" (reduce + (rows i))]])
          :frenet (let [t (+ offset (* 0.26 time)) [_ T N B] (g/frame p q t)]
                    [["参数 t" (p/fmt t)] ["T · N" (p/fmt (g/dot T N) 4)] ["|B|" (p/fmt (g/norm B) 4)]])
          :knot [["绕轴 p" p] ["绕管 q" q] ["半径 ρ" (p/fmt width)]]
          [["形状参数" (p/fmt width)] ["网格单元" (* (get-in scene [:shape :nu]) (get-in scene [:shape :nv]))]
           ["曲面强度" (str (js/Math.round (* 100 (:opacity params))) "%")]]))))

(defn method [{:keys [id sim]}]
  (case id
    (:ellipsoid :coupled) "RATTLE · 4 阶  /  240 Hz"
    :oscillator "解析解"
    :frenet "Emmy  /  D²"
    :knot "Emmy  /  Frenet–Serret"
    :dual "ε² = 0"
    :compiler "Emmy  /  CSE"
    :rule "1D  /  8 bit"
    (if sim "RK4  /  240 Hz" "ClojureScript")))

(defn formula [{:keys [id params item]}]
  (let [{:keys [order view choice mode x phase]} params]
    (case id
      :taylor (str "P" (f/subscript order)
                   "(x) = " (f/polynomial choice order))
      :views (aget js/globalThis.emmyViews choice view)
      :algebra (if (= mode 1) (str "D³ tanh(x − (" (p/fmt phase) ")) < cos x") (:formula item))
      :compiler "Df(t) = 2t [cos(t²) − sin(t²)]"
      :dual (let [[v dv] (f/derivative choice x)]
              (str "f(" (p/fmt x) " + ε) ≈ " (p/fmt v 4)
                   (if (neg? dv) " − " " + ") (p/fmt (g/abs dv) 4) " ε"))
      (:formula item))))

(defn source [{:keys [id params]}]
  (case id
    :views (when (even? (:view params))
             (str "TeX   " (aget js/globalThis.emmyViews (:choice params) (if (zero? (:view params)) 4 5))))
    :compiler (case (:view params) 0 (.toString (g/kernel :slope)) 1 js/globalThis.slopeSource nil)
    :playground (:expression params)
    nil))
