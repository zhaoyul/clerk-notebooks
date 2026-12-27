^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.01")

;; # 13.1 为什么信息量取对数

(l/overview "L13.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b009 "L13-009" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 0) @!b009))

(l/graph "L13-009" r009)

(l/calculation "L13-009" 0 r009)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/prose material 14)

(p/equation material 15)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b016 "L13-016" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 1) @!b016))

(l/graph "L13-016" r016)

(l/calculation "L13-016" 1 r016)

(l/note "L13.01")

(l/nav "L13.01")
