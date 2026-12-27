^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.02")

;; # 29.2 初始分数改变冒险动机

(l/overview "L29.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b005 "L29-005" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 1) @!b005))

(l/graph "L29-005" r005)

(l/calculation "L29-005" 1 r005)

(p/prose material 3)

(l/note "L29.02")

(l/nav "L29.02")
