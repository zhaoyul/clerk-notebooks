^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.02")

;; # 30.2 从 Pfann 的难题看见潜力

(l/overview "L30.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b011 "L30-011" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 2) @!b011))

(l/graph "L30-011" r011)

(l/calculation "L30-011" 2 r011)

(l/note "L30.02")

(l/nav "L30.02")
