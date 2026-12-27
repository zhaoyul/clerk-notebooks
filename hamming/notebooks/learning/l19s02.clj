^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.02")

;; # 19.2 训练是否能够迁移

(l/overview "L19.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b011 "L19-011" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 2) @!b011))

(l/graph "L19-011" r011)

(l/calculation "L19-011" 2 r011)

(p/prose material 3)

(p/prose material 4)

(l/note "L19.02")

(l/nav "L19.02")
