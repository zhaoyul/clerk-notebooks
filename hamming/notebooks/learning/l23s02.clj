^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.02")

;; # 23.2 同一概念的不同记号

(l/overview "L23.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b011 "L23-011" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 1) @!b011))

(l/graph "L23-011" r011)

(l/calculation "L23-011" 1 r011)

(p/prose material 1)

(l/source material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b013 "L23-013" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 2) @!b013))

(l/graph "L23-013" r013)

(l/calculation "L23-013" 2 r013)

(l/source material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b015 "L23-015" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 3) @!b015))

(l/graph "L23-015" r015)

(l/calculation "L23-015" 3 r015)

(l/note "L23.02")

(l/nav "L23.02")
