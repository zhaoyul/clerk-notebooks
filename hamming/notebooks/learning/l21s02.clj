^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l21s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l21 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L21.02")

;; # 21.2 从曼哈顿管道看迁移成本

(l/overview "L21.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L21.02"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b005 "L21-005" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 2) @!b005))

(l/graph "L21-005" r005)

(l/calculation "L21-005" 2 r005)

(p/prose material 2)

(l/note "L21.02")

(l/nav "L21.02")
