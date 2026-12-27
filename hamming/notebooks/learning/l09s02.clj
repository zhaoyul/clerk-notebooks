^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.02")

;; # 9.2 从梯形求积到 Stirling 公式

(l/overview "L09.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.02"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(l/source material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b020 "L09-020" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 2) @!b020))

(l/graph "L09-020" r020)

(l/calculation "L09-020" 2 r020)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b024 "L09-024" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 3) @!b024))

(l/graph "L09-024" r024)

(l/calculation "L09-024" 3 r024)

(p/prose material 16)

(l/source material 17)

(p/prose material 18)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b027 "L09-027" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 4) @!b027))

(l/graph "L09-027" r027)

(l/calculation "L09-027" 4 r027)

(l/note "L09.02")

(l/nav "L09.02")
