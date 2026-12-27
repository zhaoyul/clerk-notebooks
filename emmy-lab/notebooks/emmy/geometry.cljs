(ns emmy.geometry
  "曲线, 曲面与三维向量. 参数 u, v 在单位方形内取值."
  (:refer-clojure :exclude [abs]))

(def pi js/Math.PI)
(def tau (* 2 pi))
(def sin js/Math.sin)
(def cos js/Math.cos)
(def sqrt js/Math.sqrt)
(def abs js/Math.abs)
(defn sq [x] (* x x))
(defn clamp [x low high] (max low (min high x)))
(defn kernel [id] (aget js/globalThis.emmyKernels (name id)))
(defn add [[x y z] [a b c]] [(+ x a) (+ y b) (+ z c)])
(defn scale [[x y z] r] [(* r x) (* r y) (* r z)])
(defn sub [a b] (add a (scale b -1)))
(defn mul [[x y z] [a b c]] [(* x a) (* y b) (* z c)])
(defn dot [[x y z] [a b c]] (+ (* x a) (* y b) (* z c)))
(defn cross [[x y z] [a b c]]
  [(- (* y c) (* z b)) (- (* z a) (* x c)) (- (* x b) (* y a))])
(defn norm [a] (sqrt (dot a a)))
(defn unit [a] (scale a (/ 1 (max 1e-12 (norm a)))))
(defn mix [a b t] (add (scale a (- 1 t)) (scale b t)))
(defn reject [v axis] (sub v (scale axis (/ (dot v axis) (dot axis axis)))))

(defn torus [R r u v]
  (let [rho (+ R (* r (cos v)))]
    [(* rho (cos u)) (* rho (sin u)) (* r (sin v))]))

(defn ellipsoid [axes u v]
  (mul axes [(* (cos u) (cos v)) (* (sin u) (cos v)) (sin v)]))

(defn frame
  "Emmy 的一阶导数给出切线. 去掉二阶导数的切向分量, 再归一化."
  [p q t]
  (let [[point d1 d2] ((kernel :frame) p q t)
        tangent (unit d1)
        n (reject d2 tangent)
        inflection? (< (norm n) 1e-7)
        normal (unit (if inflection?
                       (cross tangent (if (< (abs (nth tangent 2)) 0.9) [0 0 1] [0 1 0]))
                       n))]
    [(vec point) tangent normal (cross tangent normal) inflection?]))

(defn path->tube
  "同一个截面只计算一次标架."
  [p q radius]
  (let [cached (volatile! nil)]
    (fn [u v]
      (when (not= u (first @cached))
        (vreset! cached [u (frame p q (* tau u))]))
      (let [[point _ n b] (second @cached) phi (* tau v)]
        (add point (scale (add (scale n (cos phi)) (scale b (sin phi))) radius))))))

(defn mobius [width u v]
  (let [a (* tau u) w (* width (- (* 2 v) 1)) r (+ 1.8 (* w (cos (/ a 2))))]
    [(* r (cos a)) (* r (sin a)) (* w (sin (/ a 2)))]))

(defn bagel [width u v]
  (let [a (* tau u) b (* tau v) c (cos (/ a 2)) s (sin (/ a 2))
        r (+ 1.9 (* width (- (* c (sin b)) (* s (sin (* 2 b))))))]
    [(* r (cos a)) (* r (sin a))
     (* width (+ (* s (sin b)) (* c (sin (* 2 b)))))]))

(defn klein [width u v]
  (let [a (* tau u) b (* tau v) c (cos a) s (sin a)
        r (* width (- 2 c))
        x (* 3 c (inc s))
        z (* 8 s)]
    (scale [(+ x (if (< a pi) (* r c (cos b)) (- (* r (cos b)))))
            (* r (sin b))
            (+ z (if (< a pi) (* r s (cos b)) 0))] 0.32)))

(defn conoid [height u v]
  (let [a (* pi u) r (* 2.5 (- (* 2 v) 1))]
    [(* r (cos a)) (* r (sin a)) (* height (sin (* 2 a)))]))

(defn third [x] ((kernel :third) x))

(defn algebra [phase u v]
  (let [x (- (* 6 u) 3) y (- (* 6 v) 3)]
    [x y (+ (third x) (sin (- y phase)))]))

(defn surface
  "返回参数化函数, 网格分段和相机取景半径."
  [id {:keys [a b c R r p q width phase density]}]
  (let [n (or density 32)]
    (case id
      (:ellipsoid :coupled)
      [(fn [u v] (ellipsoid [a b c] (* tau u) (* pi (- v 0.5)))) 48 28 (max a b c)]
      :torus [(fn [u v] (torus R r (* tau u) (* tau v))) 64 28 (+ R r)]
      :knot [(path->tube p q width) (* 56 (max p q)) 16 (+ 2.8 width)]
      :mobius [(partial mobius width) (* 2 n) (quot n 2) (+ 1.8 width)]
      :bagel [(partial bagel width) (* 2 n) n (+ 1.9 width)]
      :klein [(partial klein width) (* 3 n) n 3.1]
      :conoid [(partial conoid width) n n 2.7]
      :algebra [(partial algebra phase) 64 40 4]
      nil)))

(defn project
  "正交相机, 世界 z 轴朝上, 投影深度朝向观察者."
  [cx cy size yaw tilt]
  (let [c (cos yaw) s (sin yaw) ct (cos tilt) st (sin tilt)]
    (fn [[x y z]]
      (let [u (- (* x c) (* y s)) v (+ (* x s) (* y c))]
        [(+ cx (* size u)) (- cy (* size (+ (* v st) (* z ct))))
         (- (* z st) (* v ct))]))))
