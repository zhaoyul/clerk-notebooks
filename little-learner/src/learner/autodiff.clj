(ns learner.autodiff
  "Reverse-mode differentiation over scalar trees (A) and tensor-valued nodes (B).
  Reverse edges are local pullbacks. The tape belongs to one call, never a global graph."
  (:refer-clojure :exclude [extend]))

(defn shape [t]
  (if (sequential? t)
    (let [s (if (seq t) (shape (first t)) [])]
      (when-not (every? #(= s (shape %)) (rest t))
        (throw (ex-info "Ragged tensor" {:row-shape s})))
      (into [(count t)] s))
    []))
(defn rank [t] (count (shape t)))
(defn map* [f t]
  (cond (vector? t) (mapv #(map* f %) t)
        (sequential? t) (apply list (map #(map* f %) t))
        :else (f t)))
(defn plus [x y]
  (if (sequential? x)
    (do (assert (= (count x) (count y))) (mapv plus x y)) (+ x y)))
(defn like [v x] (map* (constantly v) x))
(defn leaves [t] (if (sequential? t) (mapcat leaves t) [t]))
(defn total [x] (reduce + 0.0 (leaves x)))
(defrecord Dual [value id tape])
(defn dual? [x] (instance? Dual x))
(defn rho [x] (if (dual? x) (:value x) x))
(defn scalar? [x] (number? (rho x)))
(defn- append! [tape label v parents backward]
  (let [d (->Dual v (count @tape) tape)]
    (vswap! tape conj {:op label :value v :parents (mapv :id parents) :back backward})
    d))
(defn- primitive [label f back args]
  (let [inputs (mapv rho args) v (apply f inputs)
        active (filterv dual? args)]
    (if (empty? active) v
      (let [tape (:tape (first active))]
        (assert (every? #(identical? (:tape %) tape) active) "Do not mix independent tapes")
        (append! tape label v args (fn [z] (apply back (conj inputs z))))))))
(defn prim1 [label f back]
  (fn [a] (primitive label f (fn [x z] [(back x z)]) [a])))
(defn prim2 [label f back] (fn [a b] (primitive label f back [a b])))
(def add (prim2 :+ + (fn [_ _ z] [z z])))
(def sub (prim2 :- - (fn [_ _ z] [z (- z)])))
(def mul (prim2 :* * (fn [x y z] [(* y z) (* x z)])))
(def div (prim2 :div / (fn [x y z] [(/ z y) (- (/ (* x z) (* y y)))])))
(def square (prim1 :square #(* % %) (fn [x z] (* 2 x z))))
(def exp (prim1 :exp #(Math/exp %) (fn [x z] (* z (Math/exp x)))))
(def ln (prim1 :log #(Math/log %) (fn [x z] (/ z x))))
(def sqrt (prim1 :sqrt #(Math/sqrt %) (fn [x z] (/ z (* 2 (Math/sqrt x))))))
(def power (prim2 :pow #(Math/pow %1 %2)
                  (fn [x y z] [(* z y (Math/pow x (dec y))) (* z (Math/pow x y) (Math/log x))])))
(def rectify (prim1 :relu #(max 0 %) (fn [x z] (if (neg? x) 0.0 z))))
(defn- push-gradient [state id z]
  (if (some? id) (update state id #(if (nil? %) z (plus % z))) state))
(defn- reverse-pass [tape outputs seeds]
  (let [ys (vec (leaves outputs))
        zs (if seeds (vec seeds) (mapv #(like 1.0 (rho %)) ys))
        _ (assert (= (count ys) (count zs)) "One seed per output leaf")
        init (reduce (fn [s [y z]]
                       (when (dual? y) (assert (= (shape z) (shape (rho y))) "Check cotangent shape"))
                       (push-gradient s (:id y) z)) {} (map vector ys zs))]
    (reduce (fn [s i]
              (let [{:keys [parents back]} (nth tape i)]
                (if-let [z (and back (get s i))]
                  (reduce (fn [s [id contribution]] (push-gradient s id contribution))
                          s (map vector parents (back z))) s)))
            init (range (dec (count tape)) -1 -1))))
(defn trace
  "f takes one parameter structure. :a differentiates its leaves. :b takes a
  vector of tensors and records a single input node for each tensor.
  By default seed every output with ones, so tensor results are summed."
  ([f theta] (trace :a f theta nil))
  ([mode f theta seeds]
   (let [tape (volatile! [])
         input #(append! tape :input (rho %) [] nil)
         wrt (case mode :a (map* input theta) :b (mapv input theta))
         y (f wrt)
         g (reverse-pass @tape y seeds)
         deriv #(get g (:id %) (like 0.0 (:value %)))]
     {:value (map* rho y) :gradient (map* deriv wrt)
      :nodes (mapv (fn [i node] (-> node (dissoc :back)
                                      (assoc :id i :adjoint (get g i (like 0.0 (:value node))))))
                   (range) @tape)})))
(defn gradient [f theta] (:gradient (trace f theta)))
(def ∇ gradient)
(defn tensor-gradient [f tensors] (:gradient (trace :b f tensors nil)))
(defn finite-difference [f x h] (/ (- (f (+ x h)) (f (- x h))) (* 2.0 h)))

;; System B primitives expose their forward map, pullback and shape map.
;; An extension descends arguments above their required ranks. Broadcasting
;; a value replicates it forward and sums its cotangents on the return path.
(defn unary [name f b out]
  {:name name :f f :b b :out out :call (prim1 name f b)})
(defn binary [name f b out]
  {:name name :f f :b b :out out :call (prim2 name f b)})
(defn ext1 [{:keys [name f b out]} n]
  (letfn [(go [x r] (if (zero? r) (f x) (mapv #(go % (dec r)) x)))
          (pull [x z r] (if (zero? r) (b x z) (mapv #(pull %1 %2 (dec r)) x z)))]
    (unary name (fn [x] (let [r (- (rank x) n)] (assert (nat-int? r)) (go x r)))
           (fn [x z] (pull x z (- (rank x) n)))
           (fn [s] (let [i (- (count s) n)] (into (subvec s 0 i) (out (subvec s i))))))))
(defn descent [s t n m]
  (let [a (- (count s) n) b (- (count t) m)]
    (cond (neg? (min a b)) (throw (ex-info "Below base rank" {:left s :right t}))
          (zero? (max a b)) :base
          (zero? a) :right
          (zero? b) :left
          (= (first s) (first t)) :both
          (> (count s) (count t)) :left
          (< (count s) (count t)) :right
          :else (throw (ex-info "Incompatible ranks or leading dimensions" {:left s :right t})))))
(defn ext2 [{:keys [name f b out]} n m]
  (letfn [(go [x y s t z rev?]
            (let [branch (descent s t n m)]
              (if (= :base branch)
                (if rev? (b x y z) (f x y))
                (let [dx (not= branch :right) dy (not= branch :left)
                      k (if dx (first s) (first t))
                      pairs (mapv (fn [i]
                                    (go (if dx (nth x i) x) (if dy (nth y i) y)
                                        (if dx (subvec s 1) s) (if dy (subvec t 1) t)
                                        (when rev? (nth z i)) rev?)) (range k))]
                  (if-not rev? pairs
                    [(if dx (mapv first pairs) (reduce plus (like 0.0 x) (map first pairs)))
                     (if dy (mapv second pairs) (reduce plus (like 0.0 y) (map second pairs)))])))))
          (infer [s t]
            (let [branch (descent s t n m)]
              (if (= branch :base) (out s t)
                  (into [(if (= branch :right) (first t) (first s))]
                        (infer (if (= branch :right) s (subvec s 1))
                               (if (= branch :left) t (subvec t 1)))))))]
    (binary name (fn [x y] (go x y (shape x) (shape y) nil false))
            (fn [x y z] (go x y (shape x) (shape y) z true)) infer)))
(def multiply-0 (binary :mul * (fn [x y z] [(* z y) (* z x)]) (fn [_ _] [])))
(def add-0 (binary :plus + (fn [_ _ z] [z z]) (fn [_ _] [])))
(def squared-0 (unary :sqr #(* % %) (fn [x z] (* 2 x z)) (constantly [])))
(def sum-1 (unary :sum #(reduce + 0.0 %) (fn [x z] (mapv (constantly z) x)) (constantly [])))
(def tensor* (:call (ext2 multiply-0 0 0)))
(def tensor+ (:call (ext2 add-0 0 0)))
(def tensor-square (:call (ext1 squared-0 0)))
(def sum-last (:call (ext1 sum-1 1)))

;; Flat, row-major views. Taking a slice shares the same primitive array.
(defrecord Flat [dims store offset])
(defn size [s] (reduce * 1 s))
(defn strides [s] (mapv #(size (drop % s)) (range 1 (inc (count s)))))
(defn flat [s xs]
  (assert (and (every? pos-int? s) (= (size s) (count xs))) "Inconsistent store and dimensions")
  (->Flat (vec s) (double-array xs) 0))
(defn slice [{:keys [dims store offset]} i]
  (when-not (and (seq dims) (integer? i) (<= 0 i) (< i (first dims)))
    (throw (IndexOutOfBoundsException. (str i " in " dims))))
  (let [tail (subvec dims 1)] (->Flat tail store (+ offset (* i (size tail))))))
(defn values [{:keys [dims store offset]}]
  (mapv #(aget ^doubles store (+ offset %)) (range (size dims))))
(defn nested [a]
  (if (empty? (:dims a)) (first (values a))
      (mapv #(nested (slice a %)) (range (first (:dims a))))))
(defn flat-map [f n a]
  (let [s (:dims a) k (- (count s) n)
        _ (assert (nat-int? k))
        inner (subvec s k) stride (size inner) outs ((:out f) inner)
        shape (into (subvec s 0 k) outs) buf (double-array (size shape))]
    (dotimes [i (size (subvec s 0 k))]
      (let [val (nested (->Flat inner (:store a) (+ (:offset a) (* i stride))))
            row (leaves ((:f f) val))]
        (doseq [[j x] (map-indexed vector row)] (aset-double buf (+ j (* i (size outs))) (double x)))))
    (->Flat shape buf 0)))
