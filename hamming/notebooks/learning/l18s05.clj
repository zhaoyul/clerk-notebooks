^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.05")

;; # 18.5 行波管和局部线性化

(l/overview "L18.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b028 "L18-028" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 8) @!b028))

(l/graph "L18-028" r028)

(l/calculation "L18-028" 8 r028)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b029 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b029 "L18-029" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r029 (p/solve (nth m/models 9) @!b029))

(l/graph "L18-029" r029)

(l/calculation "L18-029" 9 r029)

(p/prose material 2)

(l/note "L18.05")

(l/nav "L18.05")
