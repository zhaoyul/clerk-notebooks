^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.02")

;; # 15.2 让一个频率通过, 另一个消失

(l/overview "L15.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.02"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b018 "L15-018" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 1) @!b018))

(l/graph "L15-018" r018)

(l/calculation "L15-018" 1 r018)

(p/prose material 12)

(l/source material 13)

(p/prose material 14)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b021 "L15-021" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 2) @!b021))

(l/graph "L15-021" r021)

(l/calculation "L15-021" 2 r021)

(p/prose material 15)

(l/note "L15.02")

(l/nav "L15.02")
