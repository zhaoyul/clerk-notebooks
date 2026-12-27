^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.01")

;; # 9.1 相遇、距离与维数

(l/overview "L09.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b003 "L09-003" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 0) @!b003))

(l/graph "L09-003" r003)

(l/calculation "L09-003" 0 r003)

(l/source material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b007 "L09-007" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 1) @!b007))

(l/graph "L09-007" r007)

(l/calculation "L09-007" 1 r007)

(p/prose material 7)

(l/note "L09.01")

(l/nav "L09.01")
