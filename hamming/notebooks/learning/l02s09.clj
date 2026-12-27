^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.09")

;; # 2.9 方向场与有限区间

(l/overview "L02.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.09"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b033 "L02-033" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 14) @!b033))

(l/graph "L02-033" r033)

(l/calculation "L02-033" 14 r033)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b036 "L02-036" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 15) @!b036))

(l/graph "L02-036" r036)

(l/calculation "L02-036" 15 r036)

(l/note "L02.09")

(l/nav "L02.09")
