^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.02")

;; # 16.2 Kaiser 设计的两个指标

(l/overview "L16.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.02"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b015 "L16-015" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 2) @!b015))

(l/graph "L16-015" r015)

(l/calculation "L16-015" 2 r015)

(l/note "L16.02")

(l/nav "L16.02")
