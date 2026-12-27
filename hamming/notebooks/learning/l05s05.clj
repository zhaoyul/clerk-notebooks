^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.05")

;; # 5.5 把计算放进实验过程

(l/overview "L05.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b020 "L05-020" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 6) @!b020))

(l/graph "L05-020" r020)

(l/calculation "L05-020" 6 r020)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b021 "L05-021" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 7) @!b021))

(l/graph "L05-021" r021)

(l/calculation "L05-021" 7 r021)

(l/note "L05.05")

(l/nav "L05.05")
