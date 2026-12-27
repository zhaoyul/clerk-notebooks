^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.01")

;; # 25.1 未曾做过, 就有价值吗

(l/overview "L25.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b003 "L25-003" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 0) @!b003))

(l/graph "L25-003" r003)

(l/calculation "L25-003" 0 r003)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b005 "L25-005" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 1) @!b005))

(l/graph "L25-005" r005)

(l/calculation "L25-005" 1 r005)

(p/prose material 5)

(l/note "L25.01")

(l/nav "L25.01")
