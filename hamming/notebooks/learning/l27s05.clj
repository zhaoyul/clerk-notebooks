^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.05")

;; # 27.5 模型误差与销售预测

(l/overview "L27.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b020 "L27-020" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 9) @!b020))

(l/graph "L27-020" r020)

(l/calculation "L27-020" 9 r020)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b021 "L27-021" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 10) @!b021))

(l/graph "L27-021" r021)

(l/calculation "L27-021" 10 r021)

(l/note "L27.05")

(l/nav "L27.05")
