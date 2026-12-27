(ns hamming.prob.math
  "数值工具. 概率取 0 到 1, 只在显示时换算百分比.")

(defn fmt [x]
  (if (number? x)
    (let [d (double x)]
      (cond (zero? d) "0"
            (and (== d (Math/rint d)) (< (abs d) 1.0e8)) (str (long d))
            :else (-> (String/format java.util.Locale/ROOT "%.6g" (object-array [d]))
                      (.replaceFirst "(\\.\\d*?)0+(?=e|$)" "$1")
                      (.replaceFirst "\\.(?=e|$)" ""))))
    (str x)))
(defn pct [p] (str (fmt (* 100.0 p)) "%"))
(defn pow [x n] (Math/pow (double x) (double n)))
(defn sq [x] (* (double x) (double x)))
(defn ln [x] (Math/log (double x)))
(defn log2 [x] (/ (ln x) (ln 2)))
(defn exp [x] (Math/exp (double x)))
(defn sqrt [x] (Math/sqrt (double x)))
(defn sum [xs] (reduce + 0.0 xs))
(defn fac [n] (reduce * 1.0 (range 2 (inc (long n)))))
(defn choose [n k]
  (if (<= 0 k n)
    (reduce (fn [c i] (* c (/ (double (- n (dec i))) i)))
            1.0 (range 1 (inc (long (min k (- n k)))))) 0.0))
(defn binom [n p k]
  (if (<= 0 k n)
    (* (choose n k) (pow p k) (pow (- 1.0 p) (- n k))) 0.0))
(defn pois [lambda k]
  (cond (neg? k) 0.0 (zero? lambda) (if (zero? k) 1.0 0.0)
        :else (exp (- (* k (ln lambda)) lambda (sum (map ln (range 2 (inc k))))))))
(defn normal [x] (/ (exp (* -0.5 (sq x))) (sqrt (* 2 Math/PI))))
(defn cdf [x]
  ;; Abramowitz & Stegun 26.2.17, absolute error < 7.5e-8.
  (let [z (abs (double x)) t (/ 1.0 (+ 1 (* 0.2316419 z)))
        tail (* (normal z) t (reduce (fn [a b] (+ b (* t a)))
                                    [1.330274429 -1.821255978 1.781477937 -0.356563782 0.319381530]))]
    (cond (zero? z) 0.5 (neg? x) tail :else (- 1.0 tail))))
(defn entropy [ps] (- (sum (for [p ps :when (pos? p)] (* p (log2 p))))))
(defn points [xs f] (mapv (fn [x] [x (f x)]) xs))
(defn linspace [a b n]
  (mapv #(cond (zero? %) a (== n %) b :else (+ a (* (- b a) (/ (double %) n))))
        (range (inc (long n)))))
(defn rng [seed] (let [r (java.util.Random. (long seed))] (fn [] (.nextDouble r))))
