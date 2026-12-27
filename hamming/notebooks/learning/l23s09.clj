^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.09")

;; # 23.9 离散符号的适用边界

(l/overview "L23.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.09"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b057 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b057 "L23-057" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r057 (p/solve (nth m/models 13) @!b057))

(l/graph "L23-057" r057)

(l/calculation "L23-057" 13 r057)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b059 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b059 "L23-059" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r059 (p/solve (nth m/models 14) @!b059))

(l/graph "L23-059" r059)

(l/calculation "L23-059" 14 r059)

(l/note "L23.09")

(l/nav "L23.09")
