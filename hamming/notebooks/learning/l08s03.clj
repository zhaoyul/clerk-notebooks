^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l08s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l08 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L08.03")

;; # 8.3 专家的边界与人机合作

(l/overview "L08.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L08.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b007 "L08-007" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 4) @!b007))

(l/graph "L08-007" r007)

(l/calculation "L08-007" 4 r007)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b009 "L08-009" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 5) @!b009))

(l/graph "L08-009" r009)

(l/calculation "L08-009" 5 r009)

(l/note "L08.03")

(l/nav "L08.03")
