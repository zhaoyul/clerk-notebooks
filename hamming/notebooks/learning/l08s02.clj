^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l08s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l08 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L08.02")

;; # 8.2 生活中的机器依赖

(l/overview "L08.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L08.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b005 "L08-005" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 2) @!b005))

(l/graph "L08-005" r005)

(l/calculation "L08-005" 2 r005)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b006 "L08-006" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 3) @!b006))

(l/graph "L08-006" r006)

(l/calculation "L08-006" 3 r006)

(l/note "L08.02")

(l/nav "L08.02")
