^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l21s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l21 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L21.07")

;; # 21.7 技术预测的边界

(l/overview "L21.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L21.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b033 "L21-033" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 13) @!b033))

(l/graph "L21-033" r033)

(l/calculation "L21-033" 13 r033)

(l/note "L21.07")

(l/nav "L21.07")
