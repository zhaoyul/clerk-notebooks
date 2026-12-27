(ns learner.optengine
  "The Little Learner, chapters 6-9. All state, including hyperparameters, is explicit.
  Optimizers accept a function theta -> gradients. The loss uses sums of squares.
  Supply analytic derivatives or a reverse-mode gradient function as appropriate."
  (:require [learner.lab :refer [sum sq]]))

(def line-xs [2.0 1.0 4.0 3.0])
(def line-ys [1.8 1.2 4.2 3.3])
(def plane-xs [[1.0 2.05] [1.0 3.0] [2.0 2.0] [2.0 3.91] [3.0 6.13] [4.0 8.09]])
(def plane-ys [13.99 15.99 18.0 22.4 30.2 37.94])
(defn samples
  "Draw with replacement. Passing a long seed makes a single draw reproducible.
  Passing the same mutable Random object to successive calls produces fresh batches."
  [n size seed-or-rng]
  (assert (and (pos-int? n) (pos-int? size)))
  (let [^java.util.Random rng (if (number? seed-or-rng)
                                (java.util.Random. (long seed-or-rng)) seed-or-rng)]
    (loop [left size acc ()]
      (if (zero? left) (vec acc)
          (recur (dec left) (conj acc (.nextInt rng (int n))))))))
(defn trefs [t indices] (mapv #(nth t %) indices))
(defn sampling-obj [expectant xs ys size seed]
  (assert (= (count xs) (count ys)))
  (let [rng (java.util.Random. (long seed))]
    (fn [theta]
      (let [b (samples (count xs) size rng)]
        ((expectant (trefs xs b) (trefs ys b)) theta)))))
(defn zeroes [p] (if (number? p) 0.0 (mapv zeroes p)))
(defn- zip [f p g]
  (if (number? p)
    (do (assert (number? g)) (f p g))
    (do (assert (= (count p) (count g))) (mapv #(zip f %1 %2) p g))))
(defn smooth [d a g]
  (zip #(+ (* d %1) (* (- 1.0 d) %2)) a g))
(defn adjust [a p g] (zip #(- %1 (* a %2)) p g))
(def lonely-i vector)
(def lonely-d first)
(defn lonely-u [a [p] g] [(adjust a p g)])
(def naked-i identity)
(def naked-d identity)
(def naked-u adjust)
(defn velocity-i [p] [p (zeroes p)])
(def velocity-d first)
(defn velocity-u [a mu [p v] g]
  (let [dv (zip #(- (* mu %1) (* a %2)) v g)]
    [(zip + p dv) dv]))
(def epsilon 1.0e-8)
(def rms-i velocity-i)
(def rms-d first)
(defn- rms [beta r g] (zip #(+ (* beta %1) (* (- 1.0 beta) %2 %2)) r g))
(defn normalized [a v r] (zip #(/ (* a %1) (+ epsilon (Math/sqrt %2))) v r))
(defn rms-u [a beta [p r] g]
  (let [r1 (rms beta r g)] [(zip - p (normalized a g r1)) r1]))
(defn adam-i [p] (let [z (zeroes p)] [p z z]))
(def adam-d first)
(defn adam-u
  "The uncorrected variant in chapter 9. The stabilizer is outside the root."
  [a mu beta [p v r] g]
  (let [v1 (smooth mu v g) r1 (rms beta r g)]
    [(zip - p (normalized a v1 r1)) v1 r1]))
(defn revise [f n start]
  (assert (nat-int? n))
  (loop [i n a start] (if (zero? i) a (recur (dec i) (f a)))))
(defn gradient-descent
  "Construct a trainer from single-parameter inflate, deflate and update functions."
  [inflate deflate update-fn]
  (fn [gradient theta revs]
    (let [advance (fn [state]
                    (let [gs (gradient (mapv deflate state))]
                      (assert (= (count gs) (count state)))
                      (mapv update-fn state gs)))]
      (mapv deflate (revise advance revs (mapv inflate theta))))))
(defn rules [kind {:keys [alpha mu beta] :or {alpha 0.001 mu 0.85 beta 0.9}}]
  (case kind
    :naked [naked-i naked-d (partial naked-u alpha)]
    :lonely [lonely-i lonely-d (partial lonely-u alpha)]
    :momentum [velocity-i velocity-d (partial velocity-u alpha mu)]
    :rms [rms-i rms-d (partial rms-u alpha beta)]
    :adam [adam-i adam-d (partial adam-u alpha mu beta)]))
(defn optimizer [kind options] (apply gradient-descent (rules kind options)))
(defn lonely-gradient-descent [alpha] (optimizer :lonely {:alpha alpha}))
(defn naked-gradient-descent [alpha] (optimizer :naked {:alpha alpha}))
(defn velocity-gradient-descent [alpha mu] (optimizer :momentum {:alpha alpha :mu mu}))
(defn rms-gradient-descent [alpha beta] (optimizer :rms {:alpha alpha :beta beta}))
(defn adam-gradient-descent [alpha mu beta] (optimizer :adam {:alpha alpha :mu mu :beta beta}))
(defn line [x [w b]] (+ (* w x) b))
(defn plane [[x y] [[u v] b]] (+ (* u x) (* v y) b))
(defn l2 [target xs ys theta]
  (assert (= (count xs) (count ys)))
  (sum (map #(sq (- (target %1 theta) %2)) xs ys)))
(defn line-gradient [xs ys]
  (fn [theta]
    (reduce (fn [[dw db] [x y]]
              (let [d (* 2.0 (- (line x theta) y))] [(+ dw (* d x)) (+ db d)]))
            [0.0 0.0] (map vector xs ys))))
(defn plane-gradient [xs ys]
  (fn [theta]
    (reduce (fn [[[du dv] db] [[x y :as pt] target]]
              (let [d (* 2.0 (- (plane pt theta) target))]
                [[(+ du (* d x)) (+ dv (* d y))] (+ db d)]))
            [[0.0 0.0] 0.0] (map vector xs ys))))
(defn try-plane
  "Keep the parameter structure [weights bias] of the book. Use the same seed when comparing."
  [trainer revs batch-size seed]
  (trainer (sampling-obj plane-gradient plane-xs plane-ys batch-size seed)
           [[0.0 0.0] 0.0] revs))
(defn trajectory
  "A lazy stream of [revision parameters] snapshots, retaining the internal optimizer state."
  [kind options theta gradient]
  (let [[inf defl step] (rules kind options)
        values #(mapv defl %)
        advance #(mapv step % (gradient (values %)))]
    (map-indexed #(vector %1 (values %2)) (iterate advance (mapv inf theta)))))
(defn scalar-trace [kind opts x steps df]
  (mapv (fn [[_ [v]]] v)
        (take (inc steps) (trajectory kind opts [x] (fn [[r]] [(df r)])))))
