^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.02")

;; # 12.2 矩形、三角形和立方体

(l/overview "L12.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.02"))

(l/source material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b007 "L12-007" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 1) @!b007))

(l/graph "L12-007" r007)

(l/calculation "L12-007" 1 r007)

(p/equation material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b008 "L12-008" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 2) @!b008))

(l/graph "L12-008" r008)

(l/calculation "L12-008" 2 r008)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b009 "L12-009" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 3) @!b009))

(l/graph "L12-009" r009)

(l/calculation "L12-009" 3 r009)

(p/prose material 4)

(l/source material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b012 "L12-012" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 4) @!b012))

(l/graph "L12-012" r012)

(l/calculation "L12-012" 4 r012)

(l/note "L12.02")

(l/nav "L12.02")
