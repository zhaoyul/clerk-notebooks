(ns learner.optimizers-test
  (:require [clojure.test :refer [deftest is testing]]
            [learner.neurons :as nn]
            [learner.optengine :as opt]
            [learner.optimizers :as book]))

(defn- near [x y] (< (abs (- x y)) 1.0e-8))

(deftest sampling-with-replacement
  (let [draw (opt/samples 20 30 42)]
    (is (= draw (opt/samples 20 30 42)))
    (is (= 30 (count draw)))
    (is (< (count (distinct draw)) 30))
    (is (every? #(<= 0 % 19) draw)))
  (is (= [5 2 5] (opt/trefs [2 5 9] [1 0 1])))
  (let [capture (fn [x y] (fn [_] (mapv vector x y)))
        draw (opt/sampling-obj capture [1 2 3] [2 4 6] 9 170)
        batches (repeatedly 4 #(draw nil))]
    (is (every? #(= 9 (count %)) batches))
    (is (apply distinct? batches))
    (is (every? (fn [[x y]] (= (* 2 x) y)) (apply concat batches)))))

(deftest analytic-gradient
  (let [loss #(opt/l2 opt/plane opt/plane-xs opt/plane-ys %)
        theta [[3.9 2.1] 6.1]
        grad ((opt/plane-gradient opt/plane-xs opt/plane-ys) theta)
        h 1e-5]
    (doseq [path [[0 0] [0 1] [1]]]
      (let [diff (/ (- (loss (update-in theta path + h)) (loss (update-in theta path - h))) (* 2 h))]
        (is (near (get-in grad path) diff))))))

(deftest state-protocol
  (let [p [[1.0 2.0] 3.0] g [[3.0 5.0] 4.0] expected [[0.7 1.5] 2.6]]
    (is (= expected (opt/adjust 0.1 p g)))
    (doseq [kind [:naked :lonely :momentum :rms :adam]]
      (let [[i d] (opt/rules kind {})]
        (is (= p (d (i p))))))
    (doseq [trainer [(opt/lonely-gradient-descent 0.1)
                     (opt/naked-gradient-descent 0.1)
                     (opt/velocity-gradient-descent 0.1 0.9)]]
      (is (= p (trainer (constantly g) p 0)))
      (is (= expected (trainer (constantly g) p 1)))))
  (is (near 5.03 (opt/smooth 0.9 0.0 50.3)))
  (is (every? true? (map near [0.82 2.9 2.28] (opt/smooth 0.9 [0.8 3.1 2.2] [1.0 1.1 3.0]))))
  (let [[p v] (opt/velocity-u 0.1 0.9 [2.0 0.5] 3.0)]
    (is (near v 0.15))
    (is (near p 2.15)))
  (is (= [2.0 0.0] (opt/rms-u 0.01 0.9 [2.0 0.0] 0.0)))
  (let [[p v r] (opt/adam-u 0.001 0.85 0.9 (opt/adam-i 2.0) 3.0)]
    (is (near v 0.45))
    (is (near r 0.9))
    (is (near p (- 2.0 (/ 0.00045 (+ opt/epsilon (Math/sqrt 0.9))))))))

(deftest plane-reproduction
  (let [run #(opt/try-plane (opt/adam-gradient-descent % 0.85 0.9) 1500 4 42)
        narrow (run 0.001)
        wide (run 0.01)
        bound (* 1500 (book/adam-max-change 0.001 0.85 0.9))
        l #(opt/l2 opt/plane opt/plane-xs opt/plane-ys %)]
    (is (< bound 3.98))
    (is (every? #(<= (abs %) bound) (flatten narrow)))
    (is (< (l wide) (l narrow)))
    (is (every? true? (map near (flatten wide)
                           [3.9447344672729168 1.9852680787270847 6.15730470984908])))))

(deftest extension-descent
  (is (nn/of-rank? 3 [[[8] [9]] [[4] [7]]]))
  (is (not (nn/of-ranks? 3 [[[8] [9]] [[2] [1]]] 2 [5])))
  (is (nn/rank> [[1]] [1]))
  (is (= [4 7 11 6] (nn/tmap + [3 4 6 1] [1 3 5 5])))
  (is (= [[1.0 2.0] [3.0 4.0]] (nn/sqrt [[1 4] [9 16]])))
  (is (= [[1 2 3 4] [5 6 7 8]] (nn/flatten-inner [[[1 2] [3 4]] [[5 6] [7 8]]])))
  (is (= [[6 16 15] [14 32 27]] (nn/mul21 [[3 4 5] [7 8 9]] [2 4 3])))
  (let [q [[8 1] [7 3] [5 4]] r [[6 2] [4 9] [3 8]]]
    (is (= [[48 2] [28 27] [15 32]] (nn/mul q r)))
    (is (= [3 3 2] (nn/shape (nn/mul21 q r))))
    (is (= [[32 9] [28 27] [20 36]] (second (nn/mul21 q r)))))
  (is (thrown? clojure.lang.ExceptionInfo (nn/shape [[1] [2 3]])))
  (is (thrown? clojure.lang.ExceptionInfo (nn/tmap + [1] [2 3]))))

(deftest neurons-and-strips
  (let [p [[7.1 4.3 -6.4] 0.6] t [2.0 1.0 3.0]]
    (is (near -0.1 ((nn/linear11 t) p)))
    (is (zero? ((nn/relu11 t) p))))
  (let [theta [[1.0] -1.0 -1.5 [1.0] -3.0 -3.5]]
    (is (= [0.0 0.25 0.5 0.5 0.25 0.0] (mapv #(nn/full-strip % theta) [1 1.25 1.5 3 3.25 4]))))
  (is (every? true? (map near [13.23 26.54] (nn/dot21 [[2.0 1.0 3.1] [3.7 4.0 6.1]] [1.3 0.4 3.3]))))
  (is (= [5.0 11.0] (nn/dot21 [[1 2] [3 4]] [1 2]))))

(deftest stack-composition
  (is (= [6 3 7] (nn/suffix [2 4 8 9 6 3 7] 4)))
  (is (= [1 2 3] (((nn/k-relu 0) [1 2 3]) [])))
  (let [dims [32 64 45 26] a (nn/dense-block 32 64) b (nn/dense-block 64 45) c (nn/dense-block 45 26)
        net (nn/dense-network dims) right (nn/stack2 a (nn/stack2 b c)) shapes (nn/block-ls net)
        params (nn/demo-params shapes 42) x (mapv #(/ % 32.0) (range 32))
        y (((nn/block-fn net) x) params)]
    (is (= [[64 32] [64] [45 64] [45] [26 45] [26]] shapes (nn/block-ls right)))
    (is (= shapes (mapv nn/shape params)))
    (is (= 26 (count y)))
    (is (= y ((nn/three-relu x) params)
           (((nn/block-fn right) x) params)
           (peek (nn/layer-trace x params 3))))
    (is (= [y y] ((nn/three-relu [x x]) params)))))

(deftest ordered-and-covered
  (is (= #{"c06" "c07" "c08" "i04" "c09" "i05" "c10" "c11" "c12"} (set (keys book/units))))
  (doseq [[id {:keys [sections models]}] book/units]
    (testing id
      (is (apply < (map :after models)))
      (is (apply < (map first sections)))
      (doseq [[lo hi] (partition 2 1 (concat (map first sections) [999]))]
        (is (some #(<= lo (:after %) (dec hi)) models))))))

