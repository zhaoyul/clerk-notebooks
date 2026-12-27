(ns emmy.space
  "三维展台. 网格, 粒子, 标架共用同一个正交投影."
  (:require [emmy.geometry :as g]
            [emmy.mesh :as mesh]
            [emmy.paint :as p]))

(defn prepare [id params]
  (cond
    (= id :frenet)
    (let [{:keys [p q]} params]
      {:radius 3.3
       :curve (mapv #(first (g/frame p q (* g/tau (/ % 480)))) (range 481))})
    (= id :oscillator) {:radius 2.75}
    (and (= id :algebra) (= 1 (:mode params))) nil
    :else (when-let [surface (g/surface id params)]
            (mesh/sample surface id))))

(defn- reference! [ctx project radius]
  (let [r (* radius 1.16)]
    (doseq [a (range -5 6)
            :let [d (* r 0.2 a)
                  z (* -0.72 radius)
                  color (if (zero? a) "#77c7df3a" "#77c7df13")]]
      (p/line! ctx (project [(- r) d z]) (project [r d z]) color 0.75)
      (p/line! ctx (project [d (- r) z]) (project [d r z]) color 0.75))))

(defn- axes! [ctx w h yaw tilt]
  (let [x 47 y (- h 43) proj (g/project x y 23 yaw tilt)]
    (doseq [[v color s] [[[1 0 0] p/rose "x"] [[0 1 0] p/mint "y"] [[0 0 1] p/ice "z"]]
            :let [[a b :as to] (proj v) [u t] (proj (g/scale v 1.43))]]
      (p/line! ctx [x y] to color 1.5)
      (p/circle! ctx [a b] 2 color)
      (p/text! ctx s u t color 11 "center" p/mono))
    (p/text! ctx "3D" (- w 22) (- h 24) p/muted 11 "right" p/mono)))

(defn- spring! [ctx [x y] [u v]]
  (let [delta [(- u x) (- v y) 0] dist (g/norm delta)
        normal (g/unit [(second delta) (- (first delta)) 0])
        points (for [i (range 97)
                     :let [t (/ i 96)
                           width (* (min 4 (* 0.035 dist)) (g/sin (* g/tau 12 t)))]]
                 (g/add (g/add [x y 0] (g/scale delta t)) (g/scale normal width)))]
    (p/path! ctx points "#091728" 3)
    (p/path! ctx points "#ffe9c6d0" 1.25)))

(defn- particles! [ctx project {:keys [state history points]} params w]
  (let [now (mapv project (points state))
        colors [p/mint p/gold]]
    (when (and (= 2 (count now)) (pos? (:stiffness params)))
      (spring! ctx (first now) (second now)))
    (doseq [[i pos] (map-indexed vector now)
            :let [trail (conj (mapv #(project (nth % i)) history) pos)
                  color (colors i)]]
      (p/trail! ctx trail color 2.7 js/Infinity)
      (p/ball! ctx pos (g/clamp (* 0.013 w) 6 11) color))))

(defn- frenet! [ctx proj {:keys [p q offset]} t curve]
  (let [theta (+ offset (* 0.26 t))
        [point T N B singular?] (g/frame p q theta)
        pos (proj point)]
    (p/path! ctx (map proj curve) "#3e6284" 1.8)
    (p/trail! ctx (mapv #(proj (first (g/frame p q (- theta (* 0.005 %)))))
                        (range 140 -1 -1)) p/mint 2.6 js/Infinity)
    (doseq [[axis color label] [[T p/mint "T"] [N p/gold "N"] [B p/violet "B"]]]
      (p/arrow! ctx pos (proj (g/add point (g/scale axis 1.12))) color label))
    (p/ball! ctx pos 6 p/paper)
    (when singular?
      (p/label! ctx "曲率为零, 采用辅助法向量" 24 48 p/gold))))

(defn- tracer! [ctx proj id {:keys [p q width]} t]
  (let [u (/ t 10)
        pos (case id
              :mobius (g/mobius width u 1)
              :bagel (g/bagel width (mod u 1) (mod (* 2 u) 1))
              :klein (g/klein width (mod u 1) 0.25)
              :conoid (g/conoid width (mod u 2) 0.9)
              :knot (let [[r _ n] (g/frame p q (* g/tau u))]
                      (g/add r (g/scale n width)))
              nil)]
    (when pos (p/ball! ctx (proj pos) 5 p/gold))))

(defn draw! [ctx gpu {:keys [id params shape sim time yaw tilt zoom]} w h dpr]
  (let [radius (:radius shape)
        flat? (#{:coupled :ellipsoid :torus :knot} id)
        spread (if flat? (+ 0.44 (* 0.09 (g/sq (g/cos tilt)))) 0.43)
        size (* zoom (/ (min (* w 0.446) (* h spread)) radius))
        project (g/project (* w 0.5) (* h 0.5) size yaw tilt)
        camera {:w w :h h :yaw yaw :tilt tilt :size size :project project
                :dpr dpr :opacity (or (:opacity params) 1)}]
    (reference! ctx project radius)
    (when (:samples shape) (mesh/draw! ctx gpu shape camera))
    (cond
      sim (particles! ctx project sim params w)
      (= id :frenet) (frenet! ctx project params time (:curve shape))
      :else (tracer! ctx project id params time))
    (axes! ctx w h yaw tilt)))
