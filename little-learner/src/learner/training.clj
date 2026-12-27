(ns learner.training
  "CPU implementation, no native or ML dependencies. Channels are contiguous within each time
   step. Dense layers are the special case of width one and a single time step.
   Training uses per-run work buffers. Predictors allocate independent workspaces."
  (:require [learner.signal :as s]))
(set! *warn-on-reflection* true)
(set! *unchecked-math* true)

(defn layer [d b m] {:d d :b b :m m})
(defn iris-network
  ([] (iris-network 6))
  ([width] [(layer 4 width 1) (layer width 3 1)]))
(defn morse-network
  "Each block consists of two recu units. Optional bypass is a learned 1 × d projection, no ReLU."
  ([residual?] (morse-network residual? [4 8 16 26]))
  ([residual? widths]
   (vec (mapcat (fn [[d b]] [(layer d b 3)
                              (cond-> (layer b b 3) residual? (assoc :skip (layer d b 1)))])
                (partition 2 1 (cons 1 widths))))))
(defn shapes [network]
  (vec (mapcat (fn [{:keys [d b m skip]}]
                 (cond-> [(if (> m 1) [b m d] [b d]) [b]] skip (conj [b 1 (:d skip)])))
               network)))
(defn size [network] (reduce + (map #(reduce * %) (shapes network))))
(defn- allocate [^java.util.Random rng {:keys [b d m] :as spec} projection?]
  (let [fan (* d m) total (* b fan)
        n (+ total (if projection? 0 b))
        w (double-array n)
        std (Math/sqrt (/ 2.0 fan))]
    (dotimes [i total] (aset w i (* std (.nextGaussian rng))))
    (assoc (dissoc spec :skip) :projection? projection? :w w :g (double-array n)
           :v (double-array n) :r (double-array n))))
(defn initialize [network seed]
  (let [rng (java.util.Random. seed)]
    (mapv (fn [spec]
            (cond-> (allocate rng spec false)
              (:skip spec) (assoc :skip (allocate rng (:skip spec) true)))) network)))
(defn- branches [model] (mapcat #(if (:skip %) [% (:skip %)] [%]) model))
(defn- workspace [model n]
  (let [sizes (mapv #(* n %) (cons (:d (first model)) (map :b model)))]
    {:n n :ys (mapv double-array sizes) :dys (mapv double-array sizes)
     :gates (mapv boolean-array (rest sizes)) :scores (double-array (:b (peek model)))}))
(defn- propagate! [{:keys [^doubles w m d b projection?]} ^doubles x ^doubles y ^booleans gate n]
  ;; Clip the window to real input. Omitted padded coordinates have value and gradient zero.
  (let [m (long m) d (long d) b (long b) n (long n)
        stride (* m d) half (quot m 2) bias (* b stride)]
    (dotimes [t n]
      (let [start (- t half) lo (* d (max 0 start))
            len (- (* d (min n (+ start m))) lo) offset (- lo (* start d)) base (* t b)]
        (dotimes [f b]
          (let [o (+ base f) wt (+ offset (* f stride))
                z (double (loop [j 0 a (if projection? 0.0 (aget w (+ bias f)))]
                    (if (< j len)
                      (recur (inc j) (+ a (* (aget x (+ lo j)) (aget w (+ wt j))))) a)))]
            (if projection?
              (aset y o (+ (aget y o) z))
              (do (aset gate o (>= z 0.0)) (aset y o (max 0.0 z))))))))))
(defn- backprop! [{:keys [^doubles w ^doubles g m d b projection?]}
                   ^doubles x ^doubles dx ^doubles dy ^booleans gate n]
  (let [m (long m) d (long d) b (long b) n (long n)
        stride (* m d) half (quot m 2) bias (* b stride)]
    (dotimes [t n]
      (let [start (- t half) lo (* d (max 0 start))
            len (- (* d (min n (+ start m))) lo) offset (- lo (* start d)) base (* t b)]
        (dotimes [f b]
          (let [o (+ base f) wt (+ offset (* f stride)) v (aget dy o)]
            (when (and (or projection? (aget gate o)) (not (zero? v)))
              (when-not projection?
                (aset g (+ bias f) (+ (aget g (+ bias f)) v)))
              (dotimes [j len]
                (let [i (+ lo j) k (+ wt j)]
                  (aset g k (+ (aget g k) (* v (aget x i))))
                  (aset dx i (+ (aget dx i) (* v (aget w k)))))))))))))
(defn- forward! [model {:keys [ys gates ^doubles scores n]} ^doubles input]
  (let [n (long n) b (alength scores) ^doubles x (first ys)]
    (assert (= (alength input) (alength x)) "signal shape mismatch")
    (System/arraycopy input 0 x 0 (alength input))
    (dotimes [i (count model)]
      (let [branch (model i) output (ys (inc i))]
        (propagate! branch (ys i) output (gates i) n)
        (when-some [skip (:skip branch)]
          (propagate! skip (ys (dec i)) output nil n))))
    (let [^doubles y (peek ys)]
      (dotimes [f b]
        (aset scores f
              (/ (loop [t 0 a 0.0]
                   (if (< t n) (recur (inc t) (+ a (aget y (+ (* t b) f)))) a))
                 (double n)))))
    scores))
(defn- gradient! [model {:keys [ys dys gates n] :as space} [input ^doubles label]]
  (let [^doubles pred (forward! model space input)
        n (long n) b (alength pred) ^doubles dy (peek dys)]
    (doseq [^doubles a dys] (java.util.Arrays/fill a 0.0))
    (let [loss (loop [j 0 acc 0.0]
                 (if (< j b)
                   (let [e (- (aget pred j) (aget label j)) v (/ (* 2 e) (double n))]
                     (dotimes [t n] (aset dy (+ (* b t) j) v))
                     (recur (inc j) (+ acc (* e e)))) acc))]
      (dotimes [j (count model)]
        (let [i (- (count model) j 1) branch (model i) delta (dys (inc i))]
          (when-some [skip (:skip branch)]
            (backprop! skip (ys (dec i)) (dys (dec i)) delta nil n))
          (backprop! branch (ys i) (dys i) delta (gates i) n)))
      loss)))
(defn- flatten-signal [x] (double-array (if (number? (first x)) x (mapcat identity x))))
(defn- sample-size [x] (if (number? (first x)) 1 (count x)))
(defn classify [model x] (vec (forward! model (workspace model (sample-size x)) (flatten-signal x))))
(defn layer-outputs [model x]
  (let [ws (workspace model (sample-size x))]
    (forward! model ws (flatten-signal x))
    (mapv (fn [a l] (mapv vec (partition (:b l) a))) (rest (:ys ws)) model)))
(defn evaluate [model data]
  (let [ws (workspace model (sample-size (:x (first data))))
        preds (mapv #(vec (forward! model ws (flatten-signal (:x %)))) data)
        labels (mapv :y data)
        losses (mapv (fn [pred y] (reduce + (map #(let [e (- %1 %2)] (* e e)) pred y))) preds labels)]
    {:predictions preds :loss (/ (reduce + losses) (double (count data)))
     :accuracy (s/accuracy preds labels) :confusion (s/confusion preds labels)}))
(defn- advance! [{:keys [^doubles w ^doubles g ^doubles v ^doubles r]} adam? alpha mu beta]
  (let [alpha (double alpha) mu (double mu) beta (double beta)]
    (dotimes [i (alength w)]
      (let [a (aget g i)
            ;; Deliberately no bias correction, matching chapter 9.
            step (if adam?
                   (let [u (+ (* mu (aget v i)) (* (- 1.0 mu) a))
                         q (+ (* beta (aget r i)) (* (- 1.0 beta) a a))]
                     (aset v i u) (aset r i q)
                     (/ u (+ (Math/sqrt q) 1.0e-8)))
                   a)]
        (aset w i (- (aget w i) (* alpha step)))
        (aset g i 0.0)))))
(defn train
  "With-replacement minibatches. Sum of squared errors, summed over the batch.
   observe is called synchronously; copy out any desired statistics, not mutable arrays."
  [network train-data {:keys [seed batch-size alpha revs adam? mu beta report-every observe]
                       :or {seed 42 batch-size 8 alpha 0.0002 revs 2000 mu 0.9 beta 0.999 report-every 100}}]
  {:pre [(seq train-data) (pos? batch-size) (pos? report-every) (not (neg? revs))]}
  (let [model (initialize network seed) params (vec (branches model))
        ws (workspace model (sample-size (:x (first train-data))))
        examples (mapv (fn [{:keys [x y]}] [(flatten-signal x) (double-array y)]) train-data)
        rng (java.util.Random. (+ 239 seed))]
    (when observe (observe 0 model))
    (dotimes [j revs]
      (dotimes [_ batch-size] (gradient! model ws (examples (.nextInt rng (count examples)))))
      (doseq [p params] (advance! p adam? alpha mu beta))
      (when (and observe (or (= (inc j) revs) (zero? (mod (inc j) report-every))))
        (observe (inc j) model)))
    model))
(defn parameter-vectors [model] (mapv #(vec (:w %)) (branches model)))
(defn restore [network params]
  (let [model (initialize network 0) ps (branches model)]
    (assert (= (count params) (count ps)))
    (doseq [[values {:keys [^doubles w]}] (map vector params ps)]
      (assert (= (alength w) (count values)))
      (System/arraycopy (double-array values) 0 w 0 (count values)))
    model))
(defn differentiate
  "One sample, including the gradient with respect to the input. Does not mutate model."
  [model {:keys [x y]}]
  (let [copy (mapv (fn [layer]
                     (let [dup #(assoc % :g (double-array (alength ^doubles (:w %))))]
                       (cond-> (dup layer) (:skip layer) (update :skip dup)))) model)
        space (workspace copy (sample-size x))
        loss (gradient! copy space [(flatten-signal x) (double-array y)])]
    {:loss loss :dx (vec (first (:dys space))) :grads (mapv #(vec (:g %)) (branches copy))}))
(def iris-options {:seed 11 :revs 2000 :alpha 0.0002 :batch-size 8})
(def morse-options {:seed 42 :revs 20000 :alpha 0.0005 :batch-size 8 :adam? true :mu 0.9 :beta 0.999})
(defn train-iris [opts]
  (train (iris-network (get opts :width 6)) (:train (s/split-iris (get opts :split-seed 13)))
         (merge iris-options opts)))
(defn train-morse [skip? opts]
  (train (morse-network skip?) (s/morse-set 1510 32 0.08) (merge morse-options opts)))

(defn checkpoint
  "Reproduce a plain data checkpoint. Use {:seed 7} for FCN and {:seed 42} for residual.
   Trace columns are revision, train MSE (squared L2 per example), train accuracy,
   validation MSE, validation accuracy. No test examples are read here."
  [skip? opts]
  (let [training (s/morse-set 1510 32 0.08) validation (s/morse-set 1511 12 0.08)
        trace (atom []) options (merge morse-options (dissoc opts :observe :report-every))
        observe (fn [i m]
                  (let [a (evaluate m training) b (evaluate m validation)]
                    (swap! trace conj [i (:loss a) (:accuracy a) (:loss b) (:accuracy b)])))
        model (train (morse-network skip?) training
                     (assoc options :observe observe :report-every 500))]
    {:skip? skip? :options options :trace @trace :parameters (parameter-vectors model)}))
