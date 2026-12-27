^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.01")

;; # 27.1 寿命测试也要测试仪器

(l/overview "L27.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.01"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b002 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b002 "L27-002" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r002 (p/solve (nth m/models 0) @!b002))

(l/graph "L27-002" r002)

(l/calculation "L27-002" 0 r002)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b003 "L27-003" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 1) @!b003))

(l/graph "L27-003" r003)

(l/calculation "L27-003" 1 r003)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b007 "L27-007" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 2) @!b007))

(l/graph "L27-007" r007)

(l/calculation "L27-007" 2 r007)

(l/note "L27.01")

(l/nav "L27.01")
