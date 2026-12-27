^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.02")

;; # 13.2 惊奇程度和平均信息量

(l/overview "L13.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.02"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b018 "L13-018" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 2) @!b018))

(l/graph "L13-018" r018)

(l/calculation "L13-018" 2 r018)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b021 "L13-021" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 3) @!b021))

(l/graph "L13-021" r021)

(l/calculation "L13-021" 3 r021)

(l/note "L13.02")

(l/nav "L13.02")
