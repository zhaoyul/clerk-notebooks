^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.01")

;; # 7.1 组件与整体行为

(l/overview "L07.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b005 "L07-005" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 0) @!b005))

(l/graph "L07-005" r005)

(l/calculation "L07-005" 0 r005)

(l/note "L07.01")

(l/nav "L07.01")
