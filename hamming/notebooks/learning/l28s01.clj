^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.01")

;; # 28.1 从石块到教堂

(l/overview "L28.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.01"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b001 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b001 "L28-001" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r001 (p/solve (nth m/models 0) @!b001))

(l/graph "L28-001" r001)

(l/calculation "L28-001" 0 r001)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b005 "L28-005" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 1) @!b005))

(l/graph "L28-005" r005)

(l/calculation "L28-005" 1 r005)

(p/prose material 5)

(l/note "L28.01")

(l/nav "L28.01")
