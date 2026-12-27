^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.06")

;; # 1.6 怎样识别基本原理

(l/overview "L01.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b033 "L01-033" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 9) @!b033))

(l/graph "L01-033" r033)

(l/calculation "L01-033" 9 r033)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b038 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b038 "L01-038" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r038 (p/solve (nth m/models 10) @!b038))

(l/graph "L01-038" r038)

(l/calculation "L01-038" 10 r038)

(l/note "L01.06")

(l/nav "L01.06")
