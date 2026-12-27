^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.03")

;; # 15.3 截断级数与 Gibbs 过冲

(l/overview "L15.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b026 "L15-026" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 3) @!b026))

(l/graph "L15-026" r026)

(l/calculation "L15-026" 3 r026)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(l/source material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b030 "L15-030" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 4) @!b030))

(l/graph "L15-030" r030)

(l/calculation "L15-030" 4 r030)

(p/prose material 8)

(p/prose material 9)

(l/source material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b033 "L15-033" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 5) @!b033))

(l/graph "L15-033" r033)

(l/calculation "L15-033" 5 r033)

(l/note "L15.03")

(l/nav "L15.03")
