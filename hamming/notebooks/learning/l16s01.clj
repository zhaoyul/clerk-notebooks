^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.01")

;; # 16.1 理想响应, 截断与加窗

(l/overview "L16.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.01"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(l/source material 3)

(l/source material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b005 "L16-005" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 0) @!b005))

(l/graph "L16-005" r005)

(l/calculation "L16-005" 0 r005)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b009 "L16-009" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 1) @!b009))

(l/graph "L16-009" r009)

(l/calculation "L16-009" 1 r009)

(l/note "L16.01")

(l/nav "L16.01")
