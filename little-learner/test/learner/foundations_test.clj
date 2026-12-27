(ns learner.foundations-test
  (:require [learner.foundations :as f]
            [learner.lab :as lab]
            [clojure.test :refer [deftest is testing]]))

(defn- near? [x y]
  (if (sequential? x)
    (and (sequential? y) (= (count x) (count y)) (every? true? (map near? x y)))
    (< (abs (- x y)) 1.0e-8)))

(deftest introductory-functions
  (is (near? 221.5584 (f/area-of-circle 8.4)))
  (is (= [3 9 30] (mapv (f/area-of-rectangle 3) [1 3 10])))
  (is (= 14 ((f/double-result-of-f f/add3) 4)))
  (is (= [9 0 9] (mapv f/silly-abs [-9 0 9])))
  (is (= 9 (f/add 7 2)))
  (is (= 50001 (f/add 1 50000)))
  (is (= 1 (f/remainder 13 4)))
  (is (= 0 (f/remainder 4 4)))
  (is (thrown? AssertionError (f/remainder 2 0))))

(deftest tensor-structure
  (is (= [] (f/shape 9)))
  (is (= [1 3] (f/shape [[5 7 8]])))
  (is (= [3 1] (f/shape [[5] [7] [8]])))
  (is (= [2 3 1] (f/shape [[[5] [6] [8]] [[7] [9] [5]]])))
  (is (not (f/tensor? [[0] [0 1]])))
  (is (not (f/tensor? [[0 0] 0])))
  (is (not (f/tensor? [])))
  (is (thrown? clojure.lang.ExceptionInfo (f/shape [1 [2]])))
  (is (= 3 (f/rank [[[8] [9]] [[4] [7]]])))
  (is (= 15000 (f/rank (nth (iterate vector 8) 15000))))
  (is (= [2 4] (f/tref [[1 3] [2 4]] 1))))

(deftest extension-and-reduction
  (is (= [9] (f/plus [2] [7])))
  (is (= [[10 12 9] [13 13 8]] (f/plus [6 9 1] [[4 3 8] [7 4 7]])))
  (is (= [7 10 9] (f/plus 4 [3 6 5])))
  (is (= [[12 18 15] [18 27 21]] (f/times [[4 6 5] [6 9 7]] 3)))
  (is (= [[7.0 9.0 4.0] [8.0 5.0 6.0]] (f/sqrt [[49 81 16] [64 25 36]])))
  (is (= 36 (f/sum-last [10 12 14])))
  (is (= [[3 7] [11 15]] (f/sum-last [[[1 2] [3 4]] [[5 6] [7 8]]])))
  (is (= 41 (f/dot [2 1 7] [8 4 3])))
  (is (= [8 18] (f/dot [2 3] [[1 2] [3 4]])))
  (is (thrown? clojure.lang.ExceptionInfo (f/plus [1 2] [1])))
  (is (thrown? clojure.lang.ExceptionInfo (f/sum-last 3))))

(deftest models-and-ad
  (is (= 38 ((f/line 8) [4 6])))
  (is (= [14 34 26 50] ((f/line [2 7 5 11]) [4 6])))
  (is (near? 54.6 ((f/quad 3) [4.5 2.1 7.8])))
  (is (near? 21.7164 ((f/plane [2.0 3.91]) [[3.98 2.04] 5.78])))
  (is (near? 33.21 (f/line-loss [0 0])))
  (is (near? 0.135 (f/line-loss [1.05 0])))
  (is (= 54 (f/gradient f/sqr 27)))
  (is (near? (/ 1.0 6) (f/gradient f/sqrt 9.0)))
  (is (= [54] (f/gradient (comp f/sqr first) [27])))
  (is (= [6 4] (f/gradient (fn [[a b]] (f/plus (f/times a b) (f/times b a))) [2 3])))
  (is (near? [-63 -21] (f/gradient f/line-loss [0 0])))
  (is (near? [-423.9 -153.9 -74.9] (f/gradient f/quad-loss [0 0 0])))
  (is (near? [[-706.28 -1384.5882] -277.04] (f/gradient f/plane-loss [[0 0] 0]))))

(deftest reusable-optimizer
  (is (= [-14 -13 -12] (f/revise #(mapv (fn [x] (- x 3)) %) 5 [1 2 3])))
  (is (= [2 3] (f/revise identity 0 [2 3])))
  (is (near? [0.63 0.21] (f/gradient-descent f/line-loss [0 0] 0.01 1)))
  (is (near? [1.04999936235 1.87477e-6] (f/gradient-descent f/line-loss [0 0] 0.01 1000)))
  (is (near? [1.478739443 0.992860652 2.054642315] (f/gradient-descent f/quad-loss [0 0 0] 0.001 1000)))
  (is (near? [[3.9775764461 2.0496557321] 5.7867584644]
             (f/gradient-descent f/plane-loss [[0 0] 0] 0.001 1000)))
  (is (near? 0.25 (f/gradient-descent f/sqr 1.0 0.25 2)))
  (is (near? [[0.5 1.0] 1.5] (f/gradient-descent
                               (fn [[w b]] (f/plus (f/dot w w) (f/sqr b)))
                               [[1 2] 3] 0.25 1)))
  (testing "Fast affine gradients match direct automatic differentiation away from the origin"
    (doseq [[objective theta] [[f/line-loss [1.2 -0.4]]
                               [f/quad-loss [1.3 -0.7 0.4]]
                               [f/plane-loss [[0.1 2.0] 3.8]]]]
      (is (near? (f/gradient-descent objective theta 0.001 21)
                 (f/gradient-descent #(objective %) theta 0.001 21))))))

(deftest dynamic-hyperparameters
  (is (= 2001 (f/with-hypers ((f/*smaller* 1) (f/*larger* 2000)) (+ f/*smaller* f/*larger*))))
  (is (f/with-hypers ((f/*smaller* 5)) (f/nonsense? 6)))
  (is (nil? f/*smaller*))
  (is (= [1 5 1] (f/with-hypers ((f/*smaller* 1))
                     [f/*smaller* (f/with-hypers ((f/*smaller* 5)) f/*smaller*) f/*smaller*])))
  (is (near? [0.63 0.21] (f/with-hypers ((f/*alpha* 0.01) (f/*revs* 1))
                           (f/gradient-descent f/line-loss [0 0])))))

(defn- view-valid? [{:keys [metrics steps axes lines bars grid legend cells table] :as out}]
  (and (<= 2 (count metrics) 4)
       (every? #(or (number? (second %)) (string? (second %))) metrics)
       (<= 2 (count steps))
       (every? #(and (= 2 (count %)) (every? string? %)) steps)
       (= 1 (count (filter some? [lines bars grid table])))
       (every? #(Double/isFinite (double %)) (filter number? (tree-seq coll? seq out)))
       (cond
         lines (and (= 2 (count axes)) (<= 1 (count lines) 4)
                    (every? (fn [[_ ps]] (and (seq ps) (every? #(and (= 2 (count %)) (every? number? %)) ps))) lines))
         bars (every? #(and (= (count legend) (dec (count %))) (every? number? (rest %))) bars)
         grid (and (= (map count grid) (map count cells)) (every? #(<= 0 % (dec (count legend))) (flatten grid)))
         table (and (< 1 (count table)) (apply = (map count table))
                    (every? #(or (string? %) (number? %)) (flatten table))))))

(deftest all-experiments
  (doseq [[id {:keys [sections models]}] f/units]
    (testing id
      (is (= 1 (ffirst sections)))
      (is (apply < (map first sections)))
      (is (apply < (map :after models)))
      (doseq [[lo hi] (partition 2 1 (concat (map first sections) [Long/MAX_VALUE]))]
        (is (some #(<= lo (:after %) (dec hi)) models)))
      (doseq [{:keys [params run title] :as m} models]
        (testing title
          (is (<= 1 (count params) 5))
          (doseq [[_ low high step initial] params]
            (is (<= low initial high))
            (let [k (/ (- initial low) (double step))]
              (is (near? k (Math/rint k)))))
          (doseq [xs [(lab/initial m) (mapv second params) (mapv #(nth % 2) params)
                      (mapv (fn [[_ lo hi step]] (+ lo (* step (long (* 0.63 (/ (- hi lo) step)))))) params)]]
            (is (view-valid? (run xs)) (str xs))))))))
