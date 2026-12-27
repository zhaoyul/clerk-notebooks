(ns learner.tests
  (:require [clojure.test :as t :refer [deftest is testing]]
            [clojure.java.io :as io]
            [clojure.string :as str]
            [learner.lab :as lab] [learner.book :as b]
            [learner.autodiff :as a] [learner.appendix :as app]
            [learner.foundations :as f] [learner.optimizers :as o] [learner.networks :as n]
            [learner.foundations-test] [learner.optimizers-test] [learner.networks-test]))
(def units (merge f/units o/units n/units app/units))
(deftest reverse-mode
  (is (= [2 3] (a/shape [[1 2 3] [4 5 6]])))
  (is (every? true? (map == [5 7 9]
          (first (a/tensor-gradient (fn [[w]] (a/tensor* [[1 2 3] [4 5 6]] w)) [[2 4 6]])))))
  (is (== 12 (first (a/gradient (fn [[x]] (a/add (a/square x) (a/square x))) [3]))))
  (doseq [x (range -3 4)]
    (let [exact (first (a/gradient (fn [[z]] (a/exp (a/mul 2 z))) [x]))
          numeric (a/finite-difference #(Math/exp (* 2.0 %)) x 1e-6)]
      (is (< (abs (- exact numeric)) 1e-5))))
  (let [t (a/flat [2 3 4] (range 24))]
    (is (== 23 (get-in (a/nested t) [1 2 3])))
    (is (every? true? (map == (range 12 24) (a/values (a/slice t 1)))))))
(deftest stable-functions
  (doseq [offset [-1e4 0 1e4]]
    (let [p (app/softmax (mapv #(+ offset %) [1 2 3]))]
      (is (< (abs (- 1 (reduce + p))) 1e-12))
      (is (= p (app/softmax [1 2 3]))))))
(deftest all-notebooks
  (is (= 27 (count units)))
  (is (= 35 (count (distinct (map :unit b/sections)))))
  (is (apply distinct? b/paths))
  (is (every? #(.isFile (io/file %)) b/paths))
  (is (= [1208 645 1922 218]
         (mapv (fn [f] (reduce + (map f b/sections)))
               [(comp count :frames) :code :math :images])))
  (let [ids (map :id (mapcat :models b/sections))]
    (is (apply distinct? ids))
    (is (= (count ids) (reduce + (map #(count (:models %)) (vals units))))))
  (doseq [{:keys [slug models frames unit code math images]} b/sections]
    (testing slug
      (let [material (b/material slug)
            text (str/join (mapcat (juxt :left :right :html) material))
            actual (filter #(= "frame" (:type %)) material)
            page (slurp (b/section-path slug))]
        (when (.isDirectory (io/file "local-books"))
          (is (seq material))
          (is (= frames (mapv :number actual)))
          (is (every? #(and (string? (:left %)) (string? (:right %))) actual))
          (is (= code (count (re-seq #"data-code=" text))))
          (is (= math (count (re-seq #"<math " text))))
          (is (= images (count (re-seq #"data:image/" text))))
          (is (= (count material) (count (re-seq #"v/fragment " page)))))
        (is (= (count models) (count (re-seq #"::clerk/sync true" page))))
        (when (units unit) (is (seq models)))
        (doseq [{:keys [title after index]} models]
          (is (= [title after] ((juxt :title :after) (get-in units [unit :models index])))))))))
(deftest model-contract
  (doseq [[k unit] units m (:models unit)]
    (testing (str k " " (:title m))
      (is (string? (:source m)))
      (is (seq (:params m)))
      (is (every? (fn [[_ lo hi tick init]] (and (pos? tick) (<= lo init hi))) (:params m)))
      (doseq [xs (distinct [(lab/initial m) (mapv second (:params m)) (mapv #(nth % 2) (:params m))])]
        (let [r ((:run m) xs)]
          (is (seq (:metrics r)))
          (is (<= 2 (count (:steps r))))
          (is (= 1 (count (select-keys r [:lines :table :bars :grid]))))
          (is (every? #(Double/isFinite (double %)) (filter number? (tree-seq coll? seq r)))))))))
(defn -main [& _]
  (let [summary (t/run-tests 'learner.foundations-test 'learner.optimizers-test 'learner.networks-test 'learner.tests)]
    (shutdown-agents)
    (when-not (t/successful? summary) (System/exit 1))))

