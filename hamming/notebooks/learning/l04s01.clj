^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.01")

;; # 4.1 接线板, 磁鼓与自举

(l/overview "L04.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b005 "L04-005" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 0) @!b005))

(l/graph "L04-005" r005)

(l/calculation "L04-005" 0 r005)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b006 "L04-006" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 1) @!b006))

(l/graph "L04-006" r006)

(l/calculation "L04-006" 1 r006)

(l/note "L04.01")

(l/nav "L04.01")
