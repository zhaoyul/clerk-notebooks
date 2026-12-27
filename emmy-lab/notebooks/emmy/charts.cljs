(ns emmy.charts
  "二维曲线, 切线和元胞自动机."
  (:require [emmy.formulas :as f]
            [emmy.geometry :as g]
            [emmy.paint :as p]))

(defn plot [[x y w h :as frame] [a b] [c d]]
  (let [xp (fn [v] (+ x (* w (/ (- v a) (- b a)))))
        yp (fn [v] (+ y (* h (/ (- d v) (- d c)))))]
    {:frame frame :a a :b b :c c :d d :xp xp :yp yp
     :xy (fn [[u v]] [(xp u) (yp v)])
     :read-x (fn [px] (+ a (* (- b a) (g/clamp (/ (- px x) w) 0 1))))}))

(defn- ticks [lo hi total]
  (let [raw (/ (- hi lo) total)
        unit (js/Math.pow 10 (js/Math.floor (js/Math.log10 raw)))
        step (* unit (first (filter #(>= (* % unit) raw) [1 2 2.5 5 10])))]
    (range (* step (js/Math.ceil (/ lo step))) (+ hi 0.000001) step)))

(defn axes! [ctx {:keys [xp yp a b c d frame]} xlabel ylabel]
  (let [[x y w h] frame]
    (doseq [i (ticks a b (/ w 48))]
      (p/line! ctx [(xp i) y] [(xp i) (+ y h)] (if (zero? i) "#527184" p/grid) 1)
      (p/text! ctx (str (js/Number (p/fmt i 2))) (xp i) (+ y h 14) p/muted 10 "center" p/mono))
    (doseq [i (ticks c d (/ h 38))]
      (p/line! ctx [x (yp i)] [(+ x w) (yp i)] (if (zero? i) "#527184" p/grid) 1)
      (p/text! ctx (str (js/Number (p/fmt i 2))) (- x 7) (yp i) p/muted 10 "right" p/mono))
    (p/text! ctx xlabel (+ x w 4) (+ y h 32) p/paper 11 "right" p/mono)
    (p/text! ctx ylabel x (- y 14) p/paper 12 "left" p/mono)))

(defn curve! [ctx {:keys [xy a b frame]} f color width]
  (p/clip! ctx frame
           #(p/path! ctx
                     (for [i (range 401)
                           :let [x (+ a (* (- b a) (/ i 400)))]]
                       (xy [x (g/clamp (f x) -1e5 1e5)]))
                     color width)))

(defn- fields [id {:keys [x choice phase order]}]
  (case id
    :dual {:f #(first (f/derivative choice %)) :df #(second (f/derivative choice %))
           :marker x :domain [-3 3] :bounds (case choice 0 [-2 2] 3 [-2 13] [-3.5 3.5])}
    :taylor (let [cs (f/coefficients choice order)]
              {:f #(f/true-value choice %) :other #(f/poly cs %)
               :marker x :domain (if (= 2 choice) [-0.92 1.8] [-3.4 3.4])
               :bounds (case choice 0 [-2.2 2.2] 1 [-1 21] 2 [-3 2])})
    :algebra {:f #(g/third (- % phase)) :other g/cos :marker phase
              :domain [-4 4] :bounds [-2.5 1.6]}
    :views (if (= 1 choice)
             {:f inc :other #(+ 2 %) :marker x :domain [-3.5 3.5] :bounds [-4.5 10.5]}
             {:f #(g/sq (g/sin %)) :other #(g/sq (g/cos %)) :marker x
              :domain [-3.5 3.5] :bounds [-0.15 1.3]})
    :compiler {:f #(+ (g/sin (* % %)) (g/cos (* % %))) :other (g/kernel :slope)
               :marker x :domain [-3.2 3.2] :bounds [-9 9]}))

(defn function-plot [id params w h]
  (let [{:keys [domain bounds]} (fields id params)]
    (plot [44 70 (- w 73) (- h 122)] domain bounds)))

(defn- shade! [ctx {:keys [a b xp yp]} f other]
  (doseq [i (range 480)
          :let [x (+ a (* (- b a) (/ i 480))) y (f x) upper (other x)]
          :when (< y upper)]
    (p/rect! ctx (xp x) (yp upper) (+ 0.5 (/ (- (xp b) (xp a)) 480))
             (- (yp y) (yp upper)) "#58dfd32c")))

(defn function! [ctx {:keys [id params time]} w h]
  (let [{:keys [f df other marker domain]} (fields id params)
        {:keys [xy frame] :as chart} (function-plot id params w h)
        y (f marker)
        [px py :as point] (xy [marker y])
        [l1 l2] (case id
                  :dual ["f(x)" "切线"]
                  :taylor ["f(x)" (str "P" (f/subscript (:order params)) "(x)")]
                  :views (if (= 1 (:choice params)) ["x + 1" "x + 2"] ["sin² x" "cos² x"])
                  :algebra ["D³ tanh(x−φ)" "cos x"]
                  :compiler ["f(t)" "Df(t)"])]
    (axes! ctx chart (if (= id :compiler) "t" "x") "y")
    (p/label! ctx (str "●  " l1) 24 24 p/mint)
    (p/label! ctx (str "●  " l2) 162 24 p/gold)
    (when (= id :algebra) (shade! ctx chart f other))
    (when (= id :views)
      (curve! ctx chart #(+ (f %) (other %)) p/violet 1.8)
      (p/ball! ctx (xy [marker (+ y (other marker))]) 4 p/violet))
    (curve! ctx chart f p/mint 2.6)
    (if df
      (curve! ctx chart #(+ y (* (df marker) (- % marker))) p/gold 1.9)
      (curve! ctx chart other p/gold 2.2))
    (p/clip! ctx frame
             (fn []
               (.setLineDash ctx #js [4 5])
               (p/line! ctx [px (second frame)] [px (+ (second frame) (last frame))] p/muted 1)
               (.setLineDash ctx #js [])
               (when other (p/ball! ctx (xy [marker (other marker)]) 4.5 p/gold))
               (p/ball! ctx point 7 p/rose)
               (let [s (+ (first domain) (* (- (second domain) (first domain)) (mod (/ time 8) 1)))]
                 (p/circle! ctx (xy [s (f s)]) 3 p/paper))))
    (let [x (g/clamp px 80 (- w 75))
          above? (and (> py 91) (or (nil? other) (<= (other marker) y)
                                    (> (- (other marker) y) (* 0.2 (- (:d chart) (:c chart))))))
          label-y (g/clamp (+ py (if (or above? (> py (- h 91))) -27 27)) 60 (- h 57))]
      (p/rect! ctx (- x 53) (- label-y 11) 106 22 "#071525ed")
      (p/rect! ctx (- x 53) (- label-y 11) 2 22 p/rose)
      (p/text! ctx (str (p/fmt marker) ", " (p/fmt y)) x label-y p/paper 12 "center" p/mono))))

(defn rule-shape [w h depth]
  (let [cols (inc (* 2 depth))
        size (min (/ (- w 36) cols) (/ (- h 124) depth))]
    {:cols cols :size size :x (/ (- w (* size cols)) 2) :y (+ 38 (* 0.5 (- h 124 (* depth size))))
     :stride (/ (- w 26) 8) :bottom (- h 68)}))

(defn rule! [ctx {:keys [params time rows]} w h]
  (let [{:keys [depth rule]} params
        {:keys [size x y stride bottom]} (rule-shape w h depth)
        active (mod (int (* time 9)) depth)]
    (p/label! ctx "点击第一行改变种子" 20 18 p/muted)
    (p/text! ctx (str "RULE " rule) (- w 18) 18 p/mint 12 "right" p/mono)
    (doseq [j (range depth) [i bit] (map-indexed vector (rows j))
            :when (or (= 1 bit) (zero? j))]
      (p/rect! ctx (+ x (* size i)) (+ y (* size j))
               (* size 0.91) (* size 0.91)
               (cond (zero? bit) "#324659" (= active j) p/gold
                     :else (str "hsl(" (+ 166 (* 61 (/ j depth))) ", 77%, 65%)"))))
    (doseq [i (range 8)
            :let [code (- 7 i) cx (+ 13 (* (+ i 0.5) stride))
                  r (min 9 (/ stride 4.5))
                  on? (bit-test rule code)]]
      (doseq [j (range 3)]
        (p/rect! ctx (+ cx (* (- j 1.5) r)) bottom (- r 1) (- r 1)
                 (if (bit-test code (- 2 j)) p/paper "#364961")))
      (p/rect! ctx (- cx (/ r 2)) (+ bottom r 3) (- r 1) (- r 1)
               (if on? p/mint "#364961"))
      (p/text! ctx (if on? "1" "0") cx (+ bottom 38)
               (if on? p/mint p/muted) 12 "center" p/mono))))
