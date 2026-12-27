^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.01")

;; # 26.1 专长的边界与行话

(l/overview "L26.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.01"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b001 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b001 "L26-001" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r001 (p/solve (nth m/models 0) @!b001))

(l/graph "L26-001" r001)

(l/calculation "L26-001" 0 r001)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b003 "L26-003" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 1) @!b003))

(l/graph "L26-003" r003)

(l/calculation "L26-003" 1 r003)

(l/note "L26.01")

(l/nav "L26.01")
