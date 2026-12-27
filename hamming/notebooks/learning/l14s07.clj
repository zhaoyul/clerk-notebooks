^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.07")

;; # 14.7 二次拟合的负权重

(l/overview "L14.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.07"))

(l/source material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/equation material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b065 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b065 "L14-065" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r065 (p/solve (nth m/models 12) @!b065))

(l/graph "L14-065" r065)

(l/calculation "L14-065" 12 r065)

(p/prose material 12)

(p/prose material 13)

(p/equation material 14)

(l/note "L14.07")

(l/nav "L14.07")
