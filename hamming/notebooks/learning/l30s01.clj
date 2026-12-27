^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.01")

;; # 30.1 运气能解释反复出现的成果吗

(l/overview "L30.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b005 "L30-005" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 0) @!b005))

(l/graph "L30-005" r005)

(l/calculation "L30-005" 0 r005)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b007 "L30-007" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 1) @!b007))

(l/graph "L30-007" r007)

(l/calculation "L30-007" 1 r007)

(p/prose material 7)

(l/note "L30.01")

(l/nav "L30.01")
