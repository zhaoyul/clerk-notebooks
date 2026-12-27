(ns learner.signal
  "Signal operations and datasets for chapters 13–15. All random streams are local and seeded."
  (:require [clojure.java.io :as io]
            [clojure.string :as str]))

(def species ["Setosa" "Versicolor" "Virginica"])
(def features ["萼片长" "萼片宽" "花瓣长" "花瓣宽"])
(defn one-hot [k i]
  {:pre [(<= 0 i (dec k))]}
  (assoc (vec (repeat k 0.0)) i 1.0))
(defn argmax [scores]
  "Descending strict comparison retains the largest index on ties."
  {:pre [(seq scores)]}
  (reduce (fn [best i] (if (> (scores i) (scores best)) i best))
          (dec (count scores)) (reverse (range (count scores)))))
(defn class= [predicted actual] (if (= (argmax predicted) (argmax actual)) 1 0))
(defn accuracy [predictions labels]
  {:pre [(seq predictions) (= (count predictions) (count labels))]}
  (/ (double (reduce + (map class= predictions labels))) (count labels)))
(defn confusion [predictions labels]
  (let [k (count (first labels))]
    (reduce (fn [a [p y]] (update-in a [(argmax y) (argmax p)] inc))
            (vec (repeat k (vec (repeat k 0)))) (map vector predictions labels))))
(defn grid-search [good? settings run]
  (some (fn [s] (let [result (run s)] (when (good? result) {:settings s :result result}))) settings))

;; Four measurements in the canonical Fisher dataset order, centimetres.
(def iris
  (mapv (fn [line id]
          (let [fields (str/split line #",") label (parse-long (last fields))]
            {:id id :x (mapv parse-double (take 4 fields)) :class label :y (one-hot 3 label)}))
        (rest (str/split-lines (slurp (io/resource "learner/iris.csv")))) (range)))
(defn split-iris
  "Hold out test examples first, then validation examples. Both counts are per species."
  ([seed] (split-iris seed 5 0))
  ([seed test-n validation-n]
   {:pre [(<= 0 test-n) (<= 0 validation-n) (< (+ test-n validation-n) 50)]}
   (let [rng (java.util.Random. seed)
         ordered (mapv (fn [group] (vec (doto (java.util.ArrayList. ^java.util.Collection group)
                                         (java.util.Collections/shuffle rng))))
                       (partition-by :class iris))
         start (+ test-n validation-n)
         select (fn [a b] (vec (mapcat #(subvec % a b) ordered)))]
     {:test (select 0 test-n) :validation (select test-n start) :train (select start 50)})))

(def alphabet (mapv str "abcdefghijklmnopqrstuvwxyz"))
(def codes [".-" "-..." "-.-." "-.." "." "..-." "--." "...." ".." ".---" "-.-" ".-.." "--"
            "-." "---" ".--." "--.-" ".-." "..." "-" "..-" "...-" ".--" "-..-" "-.--" "--.."])
(defn pulse [label]
  (vec (mapcat identity (interpose [0.0] (map #(if (= % \.) [1.0] [1.0 1.0 1.0]) (codes label))))))
(defn shift
  "Shift right in time, zero outside the original window; never wrap."
  [s offset] (mapv #(get s (- % offset) 0.0) (range (count s))))
(defn signal
  ([label] (signal label 1))
  ([label offset]
   (let [wave (pulse label)]
     (mapv #(get wave (- % offset) 0.0) (range 16)))))
(defn sample-midpoints [s n]
  (mapv #(s (int (* (count s) (/ (+ % 0.5) n)))) (range n)))
(defn noisy [^java.util.Random rng s sigma]
  (mapv #(+ % (* sigma (.nextGaussian rng))) s))
(defn preprocess [s] (mapv #(vector (- % 0.5)) s))
(defn morse-set [seed per-class sigma]
  (let [rng (java.util.Random. seed)]
    (vec (for [label (range 26) i (range per-class)]
           (let [offset (.nextInt rng (- 17 (count (pulse label))))
                 s (noisy rng (signal label offset) sigma)]
             {:x (preprocess s) :class label :y (one-hot 26 label) :offset offset :raw s})))))
(defn zip-signals [& xs]
  {:pre [(seq xs) (apply = (map count xs))]}
  (apply mapv vector xs))

(defn dot [x w]
  {:pre [(= (count x) (count w))]}
  (reduce + 0.0 (map * x w)))
(defn valid [s w]
  {:pre [(<= 1 (count w) (count s))]}
  (mapv #(dot (subvec s % (+ % (count w))) w) (range (inc (- (count s) (count w))))))
(defn window [s m t]
  (let [zero (if (number? (first s)) 0.0 (vec (repeat (count (first s)) 0.0)))]
    (mapv #(get s (+ t (- % (quot m 2))) zero) (range m))))
(defn correlate-1 [s w]
  {:pre [(odd? (count w))]}
  (mapv #(dot (window s (count w) %) w) (range (count s))))
(defn correlate
  "s [time depth], bank [filters odd-width depth] -> [time filters]. No filter reversal."
  [s bank]
  {:pre [(seq s) (seq bank) (odd? (count (first bank))) (apply = (map count bank))]}
  (mapv (fn [t] (let [x (window s (count (first bank)) t)]
                  (mapv #(reduce + 0.0 (map dot x %)) bank)))
        (range (count s))))
(defn recu [s bank bias]
  {:pre [(= (count bank) (count bias))]}
  (mapv (fn [row] (mapv #(max 0.0 (+ %1 %2)) row bias)) (correlate s bank)))
(defn sum-cols [rows] (apply mapv + rows))
(defn signal-avg [rows] (mapv #(/ % (double (count rows))) (sum-cols rows)))
(defn residual [s path projection]
  (let [bypass (correlate s projection)]
    (assert (and (= (count path) (count bypass)) (= (count (first path)) (count (first bypass)))))
    (mapv (partial mapv +) path bypass)))
(defn he-var [shape]
  (case (count shape) 1 0.0 (2 3) (/ 2.0 (reduce * (rest shape)))))
(defn random-tensor [^java.util.Random rng c variance shape]
  (if (empty? shape)
    (if (zero? variance) (double c) (+ c (* (Math/sqrt variance) (.nextGaussian rng))))
    (mapv (fn [_] (random-tensor rng c variance (next shape))) (range (first shape)))))
(defn init-theta [seed shapes]
  (let [rng (java.util.Random. seed)]
    (mapv #(random-tensor rng 0.0 (he-var %) %) shapes)))
