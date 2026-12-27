(ns learner.neurons
  "Interlude 5 and chapters 10-12. Tensors are numbers or nonempty rectangular
   vectors. Layer and network functions use the curried convention ((f t) theta).
   The extension functions follow the descent order of interlude 5, including its
   equal-outer-length rule. Dense layers check their input width explicitly.")

(defn shape [t]
  (if (number? t) []
      (do (when-not (and (sequential? t) (seq t))
            (throw (ex-info "Expected non-empty tensor" {:input t})))
          (let [d (shape (first t))]
            (when-not (every? #(= d (shape %)) (rest t))
              (throw (ex-info "Ragged tensor" {:input t})))
            (into [(count t)] d)))))
(defn rank [t] (if (number? t) 0 (inc (rank (first t)))))
(defn of-rank? [n t]
  (cond (zero? n) (number? t)
        (or (neg? n) (number? t)) false
        :else (recur (dec n) (first t))))
(defn rank> [t u]
  (cond (number? t) false
        (number? u) true
        :else (recur (first t) (first u))))
(defn of-ranks? [n t m u] (and (of-rank? n t) (of-rank? m u)))
(defn tmap
  ([f t] (mapv f t))
  ([f t u]
   (when-not (= (count t) (count u))
     (throw (ex-info "Pairwise tmap requires equal lengths" {:t t :u u})))
   (mapv f t u)))
(defn ext1 [f n]
  (fn g [t]
    (cond (of-rank? n t) (f t)
          (number? t) (throw (ex-info "Input below base rank" {:n n :t t}))
          :else (tmap g t))))
(defn desc-t [g t u] (tmap #(g % u) t))
(defn desc-u [g t u] (tmap #(g t %) u))
(defn descent [n t m u]
  (cond (or (and (number? t) (pos? n)) (and (number? u) (pos? m)))
        (throw (ex-info "Input below base rank" {:n n :m m :t t :u u}))
        (of-ranks? n t m u) :base
        (of-rank? n t) :right
        (of-rank? m u) :left
        (= (count t) (count u)) :both
        (rank> t u) :left
        :else :right))
(defn desc [g n t m u]
  (case (descent n t m u)
    :left (desc-t g t u)
    :right (desc-u g t u)
    :both (tmap g t u)
    :base (g t u)))
(defn ext2 [f n m]
  (fn g [t u]
    (if (of-ranks? n t m u) (f t u) (desc g n t m u))))
(def sqrt (ext1 #(Math/sqrt (double %)) 0))
(def zeroes (ext1 (constantly 0.0) 0))
(def sum (ext1 #(reduce + 0.0 %) 1))
(defn flatten2 [mat] (into [] cat mat))
(def flatten-inner (ext1 flatten2 2))
(def add (ext2 + 0 0))
(def mul (ext2 * 0 0))
(defn sqr [x] (mul x x))
(def mul21 (ext2 mul 2 1))
(defn dot [v w] (reduce + 0.0 (tmap * v w)))
(defn dot21
  "Return one inner product per weight row. Applying mul21 followed by sum
   assumes unequal outer dimensions in the book. A square matrix needs
   explicit row-wise pairing to avoid matching the row index with a column."
  [w t]
  (if (of-rank? 1 t)
    (mapv #(dot % t) w)
    (mapv #(dot21 w %) t)))
(defn rectify0 [s] (if (neg? s) 0.0 s))
(def rectify (ext1 rectify0 0))
(defn linear11 [t] (fn [[w b]] (add ((ext2 dot 1 1) w t) b)))
(defn relu11 [t] (fn [theta] (rectify ((linear11 t) theta))))
(defn half-strip [x [w b1 b2]]
  (- ((relu11 [x]) [w b1]) ((relu11 [x]) [w b2])))
(defn full-strip [x theta] (- (half-strip x theta) (half-strip x (drop 3 theta))))
(defn linear [t]
  (fn [[w b]]
    (if (of-rank? 1 t)
      (tmap + (dot21 w t) b)
      (mapv #((linear %) [w b]) t))))
(defn relu [t] (fn [theta] (rectify ((linear t) theta))))
(defn suffix [xs i] (subvec (vec xs) i))
(defn k-relu [k]
  (assert (nat-int? k))
  (fn [t]
    (fn [theta]
      (loop [left k x t p (vec theta)]
        (if (zero? left)
          x
          (recur (dec left) ((relu x) p) (suffix p 2)))))))
(def one-relu (k-relu 1))
(def two-relu (k-relu 2))
(def three-relu (k-relu 3))
(defn dense-shapes [n m] [[m n] [m]])
(defn network-shapes [widths]
  (into [] (mapcat (fn [[n m]] (dense-shapes n m))) (partition 2 1 widths)))
(defn parameter-count [shapes] (reduce + (map #(reduce * %) shapes)))
(defn block [f shapes] [f (vec shapes)])
(def block-fn first)
(def block-ls second)
(defn block-compose [f g j]
  (fn [t] (fn [theta] ((g ((f t) theta)) (suffix theta j)))))
(defn stack2 [ba bb]
  (block (block-compose (block-fn ba) (block-fn bb) (count (block-ls ba)))
         (into (block-ls ba) (block-ls bb))))
(defn stacked-blocks [rbls ba] (reduce stack2 ba rbls))
(defn stack-blocks [bls]
  (when-not (seq bls) (throw (ex-info "Expected at least one block" {})))
  (stacked-blocks (rest bls) (first bls)))
(defn dense-block [n m] (block relu (dense-shapes n m)))
(defn dense-network [widths]
  (stack-blocks (map #(apply dense-block %) (partition 2 1 widths))))
(defn make-tensor [dims f]
  (letfn [(fill [dims path]
            (if (seq dims)
              (mapv #(fill (next dims) (conj path %)) (range (first dims)))
              (f path)))]
    (fill dims [])))
(defn demo-params
  "Deterministic, small, non-symmetric examples for forward-pass experiments."
  [shapes seed]
  (let [rng (java.util.Random. (long seed))]
    (mapv (fn [dims]
            (let [weight? (= 2 (count dims))
                  scale (if weight? (Math/sqrt (/ 6.0 (last dims))) 0.2)]
              (make-tensor dims (fn [_] (* scale (- (* 2.0 (.nextDouble rng)) 1.0))))))
          shapes)))
(defn layer-trace
  "Evaluate the first k layers. Include the input as row 0."
  [t theta k]
  (vec (reductions (fn [x pair] ((relu x) pair)) t (take k (partition 2 theta)))))
