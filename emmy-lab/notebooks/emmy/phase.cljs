(ns emmy.phase
  "实空间和相空间共用同一时刻的物理状态."
  (:require [emmy.charts :as chart]
            [emmy.dynamics :as d]
            [emmy.geometry :as g]
            [emmy.paint :as p]))

(defn- rod! [ctx a b color]
  (p/line! ctx a b "#06101c" 6)
  (p/line! ctx a b color 2.5))

(defn doubles! [ctx {:keys [sim]} w h]
  (let [r (min (* 0.217 w) (* 0.208 h))
        x0 (/ w 2) y0 (/ h 2)
        proj (fn [[x y]] [(+ x0 (* r x)) (- y0 (* r y))])]
    (doseq [radius [r (* 2 r)]]
      (.beginPath ctx)
      (.arc ctx x0 y0 radius 0 g/tau)
      (set! (.-lineWidth ctx) 1)
      (set! (.-strokeStyle ctx) p/grid)
      (.stroke ctx))
    (doseq [[idx color] [[0 p/mint] [1 p/gold]]
            :let [[mid tip] (mapv proj (d/bob (nth (:state sim) idx)))]]
      (p/trail! ctx (conj (mapv #(proj (nth % idx)) (:history sim)) tip) color 2.2 js/Infinity)
      (rod! ctx [x0 y0] mid color)
      (rod! ctx mid tip color)
      (p/ball! ctx mid 7 color)
      (p/ball! ctx tip 10 color))
    (p/ball! ctx [x0 y0] 5 p/paper)
    (p/label! ctx "●  参考轨迹" 20 24 p/mint)
    (p/label! ctx "●  微扰轨迹" 130 24 p/gold)
    (let [[a b] (:state sim) ea ((:energy sim) (:state sim)) eb ((:energy sim) [b a])]
      (p/text! ctx (str "E₁ " (p/fmt ea 5)) 18 (- h 22) p/mint)
      (p/text! ctx (str "E₂ " (p/fmt eb 5)) (- w 18) (- h 22) p/gold 12 "right" p/mono))))

(defn- energy! [ctx w h ke pe]
  (let [bar (/ (- w 56) 2)
        base (max 0.001 (+ ke (g/abs pe)))]
    (doseq [[x val color title] [[20 ke p/mint "动能"] [(+ 36 bar) pe p/gold "势能"]]]
      (p/label! ctx (str title "   " (p/fmt val 3)) x (- h 35) color)
      (p/rect! ctx x (- h 19) bar 3 "#34495d")
      (p/rect! ctx x (- h 19) (* bar (/ (g/abs val) base)) 3 color))))

(defn- split-plots [w h]
  (if (< w 550)
    (let [height (/ (- h 205) 2)]
      [[48 29 (- w 77) height] [48 (+ 99 height) (- w 77) height]])
    (let [width (- (/ w 2) 67)]
      [[44 40 width (- h 153)] [(+ 44 (/ w 2)) 40 width (- h 153)]])))

(defn- trajectory! [ctx {:keys [frame xy]} sim wrap]
  (let [transform (fn [[x v]] (xy [(wrap x) v]))
        point (transform (:state sim))]
    (p/clip! ctx frame
             (fn []
               (p/trail! ctx (conj (mapv #(transform (first %)) (:history sim)) point)
                         p/mint 2.5 (* 0.6 (nth frame 2)))
               (p/ball! ctx point 6 p/rose)))))

(defn pendulum! [ctx {:keys [sim params]} w h]
  (let [{:keys [gravity length]} params
        [theta v] (:state sim)
        [[x y width height] right] (split-plots w h)
        center [(+ x (/ width 2)) (+ y (/ height 2))]
        r (* (min width height) 0.42)
        bob [(+ (first center) (* r (g/sin theta))) (+ (second center) (* r (g/cos theta)))]
        factor (/ gravity length)
        peak-speed (g/sqrt (max 0 (* 2 (/ (:origin sim) (g/sq length)))))
        max-v (max 1.5 (* 2.24 (g/sqrt factor)) (* 1.12 peak-speed))
        phase (chart/plot right [(- g/pi) g/pi] [(- max-v) max-v])]
    (p/label! ctx "摆的位置" x (- y 12) p/paper)
    (p/path! ctx (for [i (range 121) :let [t (* g/tau (/ i 120))]]
                   [(+ (first center) (* r (g/sin t))) (+ (second center) (* r (g/cos t)))])
             p/grid 1.3)
    (p/line! ctx center [(first center) (+ (second center) r)] p/muted 1)
    (rod! ctx center bob p/ice)
    (p/ball! ctx center 4 p/paper)
    (p/ball! ctx bob 10 p/rose)
    (chart/axes! ctx phase "θ" "ω")
    (doseq [sign [-1 1] e [0.22 0.6 1 1.3 2]
            :let [speed (fn [u] (* sign (g/sqrt (max 0 (* 2 factor (+ (- (* 2 e) 1) (g/cos u)))))))
                  limit (js/Math.acos (max -1 (- 1 (* 2 e))))]]
      (chart/curve! ctx (assoc phase :a (- limit) :b limit) speed
                    (if (= e 1) p/gold "#719bbb58") (if (= e 1) 1.6 1)))
    (trajectory! ctx phase sim #(- (mod (+ % g/pi) g/tau) g/pi))
    (energy! ctx w h (* 0.5 (g/sq (* length v))) (* gravity length (- 1 (g/cos theta))))))

(defn potential [{:keys [id params]} x]
  (if (= id :playground)
    (first ((:potential params) x))
    (let [{:keys [alpha beta gamma]} params]
      (+ (* alpha (g/sq (g/sq x))) (* beta (g/sq x)) (* gamma x)))))

(defn- level-arcs [samples energy]
  (let [points (mapv (fn [[x v]] [x (- energy v)]) samples)
        root (fn [[x u] [z w]] [(+ x (* (- z x) (/ u (- u w)))) 0])]
    (for [part (partition-by #(>= (second (second %)) 0) (map-indexed vector points))
          :when (>= (second (second (first part))) 0)
          :let [[start a] (first part) [end b] (last part)
                before (get points (dec start)) after (get points (inc end))]]
      (vec (concat (when before [(root before a)])
                   (map (fn [[_ [x u]]] [x (g/sqrt (* 2 u))]) part)
                   (when after [(root b after)]))))))

(defn phase-curves [V dx E gap]
  (let [samples (mapv (fn [i] (let [x (* dx (- (/ i 180) 1))] [x (V x)])) (range 361))]
    (vec (for [ratio [0.5 1 1.5]
               arc (level-arcs samples (+ E (* gap (- ratio 1))))
               sign [-1 1]]
           [(if (= ratio 1) "#7de5ff9a" "#6885a258")
            (mapv (fn [[q speed]] [q (* sign speed)]) arc)]))))

(defn well! [ctx {:keys [sim] :as scene} w h]
  (let [[x v] (:state sim)
        [left right] (split-plots w h)
        V (partial potential scene)
        E (:origin sim)
        dx (max 2.25 (* 1.15 (g/abs x)))
        base (min E (reduce min (map #(V (* dx (/ % 40))) (range -40 41))))
        gap (max 0.75 (- E base))
        height (* 1.3 (g/sqrt (* 2 gap)))
        chart (chart/plot left [(- dx) dx] [(- base (* gap 0.22)) (+ E (* gap 0.45))])
        phase (chart/plot right [(- dx) dx] [(- height) height])
        [px py :as pos] ((:xy chart) [x (V x)])]
    (chart/axes! ctx chart "x" "V(x)")
    (chart/axes! ctx phase "x" "v")
    (chart/curve! ctx chart V p/gold 2.7)
    (chart/curve! ctx chart (constantly E) "#9ff5e09a" 1.3)
    (p/line! ctx pos [px ((:yp chart) E)] p/mint 2.4)
    (p/ball! ctx [px py] 7 p/rose)
    (p/clip! ctx right
             (fn []
               (doseq [[color arc] (phase-curves V dx E gap)]
                 (p/path! ctx (map (:xy phase) arc) color 1.2))))
    (trajectory! ctx phase sim identity)
    (energy! ctx w h (* 0.5 v v) (V x))))
