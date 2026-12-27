^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.02")

;; # 18.2 专门知识和可重复计算

(l/overview "L18.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.02"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b014 "L18-014" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 2) @!b014))

(l/graph "L18-014" r014)

(l/calculation "L18-014" 2 r014)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b015 "L18-015" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 3) @!b015))

(l/graph "L18-015" r015)

(l/calculation "L18-015" 3 r015)

(l/note "L18.02")

(l/nav "L18.02")
