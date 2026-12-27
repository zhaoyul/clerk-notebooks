^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.02")

;; # 24.2 从黑体曲线到光电效应

(l/overview "L24.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b005 "L24-005" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 1) @!b005))

(l/graph "L24-005" r005)

(l/calculation "L24-005" 1 r005)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b006 "L24-006" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 2) @!b006))

(l/graph "L24-006" r006)

(l/calculation "L24-006" 2 r006)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b007 "L24-007" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 3) @!b007))

(l/graph "L24-007" r007)

(l/calculation "L24-007" 3 r007)

(l/note "L24.02")

(l/nav "L24.02")
