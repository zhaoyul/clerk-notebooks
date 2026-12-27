(ns emmy-lab-test
  "运行 clojure -M:test -m emmy-lab-test."
  (:require [clojure.test :refer [deftest is run-tests testing]]
            [emmy.env :as e]
            [emmy.models :as m]
            [emmy.multiviewer :as mv]
            [emmy.mechanics.lagrange :as l]
            [nextjournal.clerk.viewer :as v]))

(defn close? [a b] (< (Math/abs (double (- a b))) 1e-9))

(deftest four-views
  (let [[circle product] (m/expression-views)]
    (is (= ["1" "1"] (subvec circle 0 2)))
    (is (re-find #"sin" (nth circle 5)))
    (is (= "(+ (* 2 x) 3)" (nth product 1)))
    (is (= "(+ x 1 x 2)" (nth product 3))))
  (let [circle (e/+ (e/square (e/sin 'x)) (e/square (e/cos 'x)))
        views (mv/representations circle)]
    (is (= [:simplified_TeX :simplified :TeX :original] (vec (keys views))))
    (is (= "1" (v/->value (:simplified views))))
    (is (= "1" (v/->value (:simplified_TeX views))))
    (is (re-find #"sin" (v/->value (:TeX views))))
    (is (re-find #"expt" (v/->value (:original views))))))

(deftest automatic-differentiation
  (let [slope (m/compile-kernel "slope" :native)
        third (m/compile-kernel "third" :native)]
    (doseq [i (range -50 51)
            :let [t (/ i 10.0) z (Math/tanh t) phase (* t t)]]
      (is (close? (slope t) (* 2 t (- (Math/cos phase) (Math/sin phase)))))
      (is (close? (third t) (* -2 (- 1 (* z z)) (- 1 (* 3 z z)))))))
  (is (= 5 (count (take 5 (seq (((e/exp e/D) (e/literal-function 'f)) 'x)))))))

(deftest geometry
  (let [frame (m/->TNB (m/knot 3 2))]
    (doseq [t [0.0 0.6 1.2 3.4 4.5]
            :let [[a b c] (frame t)]]
      (is (every? #(close? (e/magnitude %) 1) [a b c]))
      (is (close? (e/dot-product a b) 0))
      (is (close? (e/dot-product (e/cross-product a b) c) 1))))
  (testing "球面退化与动能"
    (let [r 1.8 u 0.6 v 0.3 du 0.8 dv -1.5
          state (e/up 0.0 (e/up u v) (e/up du dv))
          energy ((m/L-ellipsoid 1 0 r r r) state)]
      (is (close? energy (* 0.5 r r (+ (* dv dv) (Math/pow (* du (Math/cos v)) 2)))))
      (is (close? (e/magnitude ((m/ellipsoid r r r) state)) r)))))

(deftest dynamics
  (testing "静态平衡与守恒量"
    (let [spring (m/compile-kernel "spring" :native)
          pend (m/compile-kernel "pendulum" :native)
          well (m/compile-kernel "well" :native)]
      (is (close? (spring 4.0 1.0 1.0) 0))
      (is (close? (spring 4.0 1.0 1.5) 2))
      (is (close? (first (pend 9.8 1.0 0.0 0.0)) 0))
      (is (close? (first (well 0.5 -1.0 0.0 1.0 0.0)) 0))))
  (testing "双摆的编译结果与直接求值"
    (let [s (e/up 0.0 (e/up 1.25 -0.4) (e/up 0.75 -1.0))
          L (m/L-double 9.8 1.0)
          [acc energy] ((m/compile-kernel "double" :native) 9.8 1.0 1.25 -0.4 0.75 -1.0)]
      (is (every? true? (map close? acc ((l/Lagrangian->acceleration L) s))))
      (is (close? energy ((l/Lagrangian->energy L) s)))))
  (let [[acc energy] ((m/compile-kernel "torus" :native) 2.0 0.8 1.0 0.0 0.5 0.0)]
    (is (every? #(close? % 0) acc))
    (is (close? energy (* 0.5 2.8 2.8 0.5 0.5)))))

(defn -main
  "单独执行测试时返回失败状态. 被测试发现器加载时不启动或关闭线程池."
  []
  (try
    (let [{:keys [fail error]} (run-tests 'emmy-lab-test)]
      (when (pos? (+ fail error))
        (throw (ex-info "Emmy 测试失败" {:fail fail :error error}))))
    (finally (shutdown-agents))))
