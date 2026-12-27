(ns learner.networks-test
  (:require [clojure.test :refer [deftest is testing]]
            [learner.networks :as u]
            [learner.signal :as s]
            [learner.training :as n]
            [learner.lab :as lab]))

(deftest real-iris-and-classifier
  (is (= [50 50 50] (mapv count (partition-by :class s/iris))))
  (is (= 2 (s/argmax [0.8 0.2 0.8])))
  (is (= 1 (s/class= [0.2 0.5 0.3] [0 1 0])))
  (is (= 0.5 (s/accuracy [[0 1] [1 0]] [[1 0] [1 0]])))
  (is (= [[1 1] [0 0]] (s/confusion [[0 1] [1 0]] [[1 0] [1 0]])))
  (let [{:keys [train validation test]} (s/split-iris 13 5 5)]
    (is (= [120 15 15] (mapv count [train validation test])))
    (is (= (set (range 150)) (set (map :id (concat train validation test))))))
  (is (= [[6 4] [6] [3 6] [3]] (n/shapes (n/iris-network))))
  (is (= 51 (n/size (n/iris-network))))
  (is (= (/ 14.0 15) (:accuracy @u/iris-test)))
  (let [visited (atom []) result (s/grid-search #(> % 4) [1 2 3 4] #(do (swap! visited conj %) (* % %)))]
    (is (= {:settings 3 :result 9} result))
    (is (= [1 2 3] @visited))
    (is (nil? (s/grid-search neg? [1 2] identity)))))

(deftest encoding-and-scanning
  (is (= 26 (count (set s/codes))))
  (is (= [0 1 1 1 0 1 0 1 1 1 0 1 1 1 0 0] (mapv int (s/signal 24))))
  (is (= (s/signal 0 4) (s/shift (s/signal 0) 3)))
  (is (= (s/signal 0) (s/sample-midpoints (s/signal 0) 16)))
  (is (= (s/morse-set 9 2 0.08) (s/morse-set 9 2 0.08)))
  (is (= 14 (count (s/valid u/impulse u/detector))))
  (is (= 2 (s/argmax (s/valid u/impulse u/detector))))
  (is (every? zero? (s/valid u/endpoints u/detector)))
  (is (= u/endpoints (mapv int (s/correlate-1 u/endpoints u/detector))))
  (let [z (s/correlate u/st u/st-bank)]
    (is (= 16 (count z)))
    (is (= [1 0 0 0] (mapv int (z 0))))
    (is (= [0 0 1 0] (mapv int (z 1))))
    (is (= [0 0 0 1] (mapv int (z 2))))
    (is (= [0 1 1 1] (mapv int (z 3)))))
  (is (= [2.0 2.0] (s/signal-avg [[1 4] [3 0]])))
  (is (= (/ 2.0 12) (s/he-var [8 3 4])))
  (is (= 0.0 (s/he-var [8]))))

(defn- close? [x y] (< (abs (- x y)) (* 0.00001 (+ 1.0 (abs x)))))
(defn- numeric [f] (/ (- (f 1.0e-6) (f -1.0e-6)) 2.0e-6))
(defn- loss [m x y] (reduce + (map #(lab/sq (- %1 %2)) (n/classify m x) y)))

(deftest gradients-including-projected-shortcuts
  ;; Positive nonzero weights and inputs keep finite differences off ReLU kinks.
  (doseq [[net x] [[(n/iris-network 2) [0.2 0.7 0.6 0.3]]
                   [(n/morse-network false [2 3]) [[0.2] [0.7] [0.6] [0.3]]]
                   [(n/morse-network true [2 3]) [[0.2] [0.7] [0.6] [0.3]]]]]
    (let [p (mapv #(mapv (fn [x] (+ 0.1 (* 0.2 (abs x)))) %) (n/parameter-vectors (n/initialize net 17)))
          m (n/restore net p) y [0.0 1.0 0.0]
          {:keys [grads dx] :as result} (n/differentiate m {:x x :y y})]
      (is (= p (n/parameter-vectors m)))
      (is (close? (:loss result) (loss m x y)))
      (is (= (n/size net) (count (flatten grads))))
      (doseq [i (range (count p)) j (range (count (p i)))]
        (let [analytic (get-in grads [i j]) approx (numeric #(loss (n/restore net (update-in p [i j] + %)) x y))]
          (is (close? analytic approx) (str "branch " i ", parameter " j))))
      (doseq [i (range 4)]
        (let [path (if (number? (first x)) [i] [i 0])]
          (is (close? (dx i) (numeric #(loss m (update-in x path + %) y)))))))))

(deftest trained-morse-checkpoints
  (doseq [[ref expected] (map vector u/morse-models [396 408])]
    (let [{:keys [model skip? parameters options trace test]} @ref
          branch-count (if skip? 12 8)]
      (is (= 20000 (:revs options)))
      (is (= 41 (count trace)))
      (is (= 20000 (first (peek trace))))
      (is (= branch-count (count parameters)))
      (is (= (n/size (n/morse-network skip?)) (count (flatten parameters))))
      (is (= parameters (n/parameter-vectors model)))
      (is (= (/ (double expected) 416) (:accuracy test)))
      (let [x (s/preprocess (s/signal 16)) layers (n/layer-outputs model x)]
        (is (= [4 4 8 8 16 16 26 26] (mapv #(count (first %)) layers)))
        (is (every? true? (map close? (s/signal-avg (last layers)) (n/classify model x)))))
      (let [tiny (n/checkpoint skip? (assoc options :revs 1))]
        (is (= [0 1] (mapv first (:trace tiny))))
        (is (= (first trace) (first (:trace tiny))))))))

(deftest all-five-units
  (is (= (set (keys u/units)) #{"c13" "i06" "i07" "c14" "c15"}))
  (doseq [[k {:keys [sections models]}] u/units]
    (testing k
      (is (apply < (map first sections)))
      (is (apply < (map :after models)))
      (doseq [[a b] (partition 2 1 (concat (map first sections) [1000]))]
        (is (some #(<= a (:after %) (dec b)) models) (str k ", section at " a)))
      (doseq [m models]
        (testing (:title m)
          (let [r ((:run m) (lab/initial m))]
            (is (>= (count (:steps r)) 2))
            (is (>= (count (:metrics r)) 2))
            (is (= 1 (count (select-keys r [:table :bars :lines :grid]))))
            (is (every? #(Double/isFinite (double %)) (filter number? (tree-seq coll? seq r))))))))))

