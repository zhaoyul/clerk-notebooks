^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.02")

;; # 7.2 一个没有辅助线的几何证明

(l/overview "L07.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.02"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b007 "L07-007" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 1) @!b007))

(l/graph "L07-007" r007)

(l/calculation "L07-007" 1 r007)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b009 "L07-009" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 2) @!b009))

(l/graph "L07-009" r009)

(l/calculation "L07-009" 2 r009)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(l/note "L07.02")

(l/nav "L07.02")
