(ns emmy.dynamics
  "固定时间步长的物理演化. 显示帧率与物理时间相互独立."
  (:require [emmy.geometry :as g]))

(def dt (/ 1 240))

(defn- shift [y v h] (mapv #(+ %1 (* h %2)) y v))

(defn rk4 [f y h]
  (let [a (f y)
        b (f (shift y a (* h 0.5)))
        c (f (shift y b (* h 0.5)))
        d (f (shift y c h))]
    (mapv (fn [x i j k l] (+ x (* (/ h 6) (+ i (* 2 j) (* 2 k) l)))) y a b c d)))

(defn- simple [init kernel]
  {:initial init
   :step (partial rk4 (fn [[x v]] [v (aget (kernel x v) 0)]))
   :energy (fn [[x v]] (aget (kernel x v) 1))})

(defn- pair [init kernel]
  {:initial init
   :step (partial rk4 (fn [[a b u v]]
                         (let [[du dv] (aget (kernel a b u v) 0)]
                           [u v du dv])))
   :energy (fn [[a b u v]] (aget (kernel a b u v) 1))})

(defn- forces [positions {:keys [mass gravity stiffness rest]}]
  (let [down [0 0 (- gravity)]]
    (if (= 1 (count positions))
      [down]
      (let [[a b] positions
            delta (g/sub b a) distance (g/norm delta)
            extension ((g/kernel :spring) stiffness rest distance)
            pull (g/scale (g/unit delta) (/ extension mass))]
        [(g/add down pull) (g/sub down pull)]))))

(defn- constrain
  "RATTLE 的位置约束. 沿旧法向量解二次方程, 取靠近零的根."
  [inertia x velocity h]
  (let [raw (g/add x (g/scale velocity h))
        n (g/mul inertia x)
        a (g/dot n (g/mul inertia n))
        b (g/dot raw (g/mul inertia n))
        c (- (g/dot raw (g/mul inertia raw)) 1)
        disc (- (* b b) (* a c))]
    (when (neg? disc) (throw (js/Error. "曲率过高, 请降低初速度.")))
    (g/sub raw (g/scale n (/ c (+ b (g/sqrt disc)))))))

(defn rattle [inertia params [positions velocities] h]
  (let [kick (fn [v a] (g/add v (g/scale a (* 0.5 h))))
        half (mapv kick velocities (forces positions params))
        q (mapv #(constrain inertia %1 %2 h) positions half)
        v (mapv #(g/scale (g/sub %1 %2) (/ 1 h)) q positions)
        end (mapv kick v (forces q params))]
    [q (mapv #(g/reject %1 (g/mul inertia %2)) end q)]))

(def ^:private weight (/ 1 (- 2 (js/Math.cbrt 2))))

(defn- shell-step
  "四阶对称组合. 两个质点接近时缩短子步, 解析快速变化的弹簧方向."
  [integrator state dt]
  (let [[p q] (first state)
        n (if (and q (< (g/norm (g/sub p q)) 0.18)) 8 1)
        h (/ dt n) a (* h weight) b (- h (* 2 a))]
    (loop [s state i n]
      (if (zero? i) s
          (recur (-> s (integrator a) (integrator b) (integrator a)) (dec i))))))

(defn- shell-energy [{:keys [mass gravity stiffness rest]} [positions velocities]]
  (let [[a b] positions]
    (+ (* mass (reduce + (map #(+ (* 0.5 (g/dot %2 %2)) (* gravity (nth %1 2)))
                               positions velocities)))
       (if b (* 0.5 stiffness (g/sq (- (g/norm (g/sub b a)) rest))) 0))))

(defn- shell [coupled? {:keys [a b c speed] :as params}]
  (let [axes [a b c]
        inertia (mapv #(/ 1 (g/sq %)) axes)
        p (g/ellipsoid axes -0.94 0.42)
        q (g/ellipsoid axes 2.8 -0.24)
        tangent (fn [x v] (g/scale (g/unit (g/reject v (g/mul inertia x))) speed))
        u (tangent p [1 0.4 0.8]) v (tangent q [0.3 1 -0.72])]
    {:initial (if coupled? [[p q] [u v]] [[p] [u]])
     :step (partial shell-step (partial rattle inertia params))
     :energy (partial shell-energy params)
     :points first}))

(defn bob [[a b]]
  (let [rod (fn [t] [(g/sin t) (- (g/cos t)) 0])
        hinge (rod a)]
    [hinge (g/add hinge (rod b))]))

(defn- double-system [{:keys [gravity length theta beta delta]}]
  (let [{:keys [step energy]} (pair nil (partial (g/kernel :double) gravity length))]
    {:initial [[theta beta 0 0] [(+ theta delta) beta 0 0]]
     :step (fn [[s1 s2] h] [(step s1 h) (step s2 h)])
     :energy (comp energy first)
     :points (fn [states] (mapv (comp second bob) states))}))

(defn- oscillator [{:keys [wx wy wz]}]
  (let [frequencies [wx wy wz]
        amplitudes [1.84 1.55 1.25]
        phases [0 0.83 1.41]]
    {:initial 0
     :step +
     :energy (fn [t]
               (reduce + (map (fn [a w p]
                                (let [u (+ (* w t) p)]
                                  (* 0.5 (g/sq (* a w)) (+ (g/sq (g/cos u)) (g/sq (g/sin u))))))
                              amplitudes frequencies phases)))
     :points (fn [t] [(mapv #(* %1 (g/cos (+ (* %2 t) %3))) amplitudes frequencies phases)])}))

(defn system [id {:keys [gravity length theta omega alpha beta gamma x0 v0 R r latitude
                         longitude-speed latitude-speed potential] :as p}]
  (case id
    (:ellipsoid :coupled) (shell (= id :coupled) p)
    :double (double-system p)
    :pendulum (update (simple [theta omega] (partial (g/kernel :pendulum) gravity length))
                      :energy #(comp (partial + (* length gravity)) %))
    :torus (assoc (pair [0 latitude longitude-speed latitude-speed] (partial (g/kernel :torus) R r))
                  :points (fn [[u v]] [(g/torus R r u v)]))
    :well (simple [x0 v0] (partial (g/kernel :well) alpha beta gamma))
    :oscillator (oscillator p)
    :playground (simple [x0 v0] (fn [x v]
                                 (let [[u du] (potential x)]
                                   #js [(- du) (+ u (* 0.5 v v))])))
    nil))

(defn seed
  "从初始状态反向取样, 让开场轨迹与实际方程一致. τ=0 仍为设定的初值."
  [id p]
  (when-let [{:keys [initial energy points step] :as m} (system id p)]
    (let [trace (or points (fn [[x v]] [[x v]]))
          length (if (:preview p) 0
                     (case id :double 100 :oscillator 330 :torus 376 :playground 0
                           :coupled 360 :ellipsoid 340 180))
          warm (take (inc length)
                     (iterate (fn [s] (nth (iterate #(step % (- dt)) s) 5)) initial))]
      (assoc m :state initial :origin (energy initial) :points trace
             :ticks 0 :history (into [] (map trace) (reverse warm))))))

(defn advance-one
  "无副作用的单步更新. 每 5 个物理步取一个轨迹样本."
  [{:keys [step state points ticks history] :as sim}]
  (let [next-state (step state dt)
        tick (inc ticks)]
    (when-not (every? js/Number.isFinite (flatten (points next-state)))
      (throw (js/Error. "计算超出范围, 请复位或修改表达式.")))
    (assoc sim :state next-state :ticks tick
           :history (if (zero? (mod tick 5))
                      (conj (if (< (count history) 400) history (vec (drop 1 history))) (points next-state))
                      history))))

(defn advance [sim n]
  (loop [s sim remaining n]
    (if (pos? remaining) (recur (advance-one s) (dec remaining)) s)))
