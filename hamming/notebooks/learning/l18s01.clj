^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.01")

;; # 18.1 仿真究竟节省了什么

(l/overview "L18.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b007 "L18-007" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 0) @!b007))

(l/graph "L18-007" r007)

(l/calculation "L18-007" 0 r007)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b009 "L18-009" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 1) @!b009))

(l/graph "L18-009" r009)

(l/calculation "L18-009" 1 r009)

(p/prose material 9)

(l/note "L18.01")

(l/nav "L18.01")
