(ns learner.lab
  "Lightweight, pure helpers shared by JVM experiments."
  (:require [clojure.java.io :as io]))
(defn fmt [x]
  (cond (not (number? x)) (str x)
        (zero? x) "0"
        (integer? x) (str x)
        :else (let [a (abs (double x))]
                (if (or (< a 1.0e-5) (>= a 1.0e7))
                  (format "%.5e" (double x))
                  (.toPlainString (.stripTrailingZeros (bigdec (format "%.6g" (double x)))))))))
(defn pct [x] (str (fmt (* 100.0 x)) "%"))
(defn sq [x] (* x x))
(defn sum [xs] (reduce + 0 xs))
(defn avg [xs] (/ (sum xs) (double (count xs))))
(defn linspace [a b n]
  (let [n (long n)]
    (mapv #(+ a (/ (* (- b a) %) (double (max 1 (dec n))))) (range n))))
(defn points [xs f] (mapv (fn [x] [x (f x)]) xs))
(defn args [params vs]
  (mapv (fn [[_ lo hi step v] x]
          (let [x (max lo (min hi x))]
            (if (every? integer? [lo hi step v]) (Math/round (double x)) (double x))))
        params vs))
(defn initial [model] (mapv #(nth % 4) (:params model)))
(defn make-lab [file line code after title hint params f]
  {:file file :line line :source code :after after :title title :hint hint :params params
   :run (fn [vs] (f (args params vs)))})

(defmacro lab [after title hint params f]
  ;; Capture the exact source of the experiment while compiling, including comments.
  (let [{:keys [line column]} (meta &form)
        code (try
               (let [lines (clojure.string/split-lines (slurp (io/resource *file*)))
                     text (apply str (interpose "\n" (take 120 (drop (dec line) lines))))
                     rdr (clojure.lang.LineNumberingPushbackReader.
                          (java.io.StringReader. (subs text (dec column))))]
                 (binding [*read-eval* false] (second (read+string rdr))))
               (catch Exception _ (pr-str &form)))]
    (list 'learner.lab/make-lab *file* line code after title hint params f)))
