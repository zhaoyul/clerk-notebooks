(ns hamming.tests
  "Run with clojure -M:test from the project root. Only evaluate trusted local notebook code."
  (:require [clojure.test :refer [deftest is run-tests testing]]
            [clojure.string :as str]
            [hamming.book :as book]
            [hamming.client :as client]
            [hamming.prob-test]
            [hamming.learning-book-test]
            [hamming.learn-test]
            [hamming.sim :as sim]))

(defn forms [path]
  (let [text (slurp path :encoding "UTF-8")]
    (binding [*read-eval* false]
      (read-string (str "[" (str/replace text "::clerk/" ":nextjournal.clerk/") "]")))))

(defn compute [id]
  (let [expr (first (filter #(and (seq? %) (= 'let (first %))) (forms (book/path id))))]
    (assert expr id)
    (binding [*ns* (the-ns 'hamming.tests)]
      (eval (list 'fn '[!inputs] expr)))))

(defn numeric? [x]
  (cond (number? x) (Double/isFinite (double x))
        (map? x) (every? numeric? (vals x))
        (sequential? x) (every? numeric? x)
        :else (boolean? x)))

(deftest notebooks
  (is (= 40 (count book/by-id)))
  (is (seq (forms book/index)))
  (doseq [{:keys [id params compare pair]} book/chapters]
    (testing id
      (let [f (compute id)
            init (mapv #(nth % 4) params)
            source (slurp (book/path id))]
        (is (contains? book/by-id pair))
        (is (str/includes? source "::clerk/sync true"))
        (is (not (str/includes? source "iframe")))
        (is (str/includes? client/script (str "register(\"" id "\"")))
        (is (= (count params) (count compare)))
        (doseq [args [init compare (mapv second params) (mapv #(nth % 2) params)]]
          (let [out (f (atom args))]
            (is (and (map? out) (numeric? out))))
          (is (numeric? (f (atom (mapv double args))))))))))

(defn near? [x y] (< (abs (- (double x) (double y))) 1e-9))

(deftest reference-cases
  (is (near? (/ 1 9) (:p ((compute "P01") (atom [8 1])))))
  (is (near? (/ 2 9) (:distinct ((compute "P03") (atom [3 3])))))
  (is (near? 0.5 (:finished ((compute "P04") (atom [50 4])))))
  (is (every? true? (map near? [0.5 (/ 1 3) 0.25]
                          (:probabilities ((compute "P05") (atom [(/ (Math/sqrt 3) 2) 0.4]))))))
  (is (= 5 (:used ((compute "P06") (atom [100 1])))))
  (is (near? 4.5 (:mean ((compute "P07") (atom [4.5 6])))))
  (is (near? 0.8 (:estimate ((compute "P08") (atom [8 2])))))
  (let [f (compute "P09")]
    (is (near? (:max-error (f (atom [30 10]))) (:max-error (f (atom [30 90]))))))
  (is (near? 0.22798169259221673 (:estimate ((compute "P10") (atom [1000 17]))))))

(defn -main [& args]
  (let [{:keys [fail error]} (run-tests 'hamming.tests 'hamming.prob-test 'hamming.learning-book-test 'hamming.learn-test)]
    (when (pos? (+ fail error)) (System/exit 1))
    (when-not (some #{"--math-only"} args)
      (require 'nextjournal.clerk)
      (doseq [path book/paths]
        (println "Load" path)
        (load-file path)))
    (shutdown-agents)))
