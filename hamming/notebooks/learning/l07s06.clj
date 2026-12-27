^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.06")

;; # 7.6 符号计算的几条路径

(l/overview "L07.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.06"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b033 "L07-033" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 11) @!b033))

(l/graph "L07-033" r033)

(l/calculation "L07-033" 11 r033)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b034 "L07-034" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 12) @!b034))

(l/graph "L07-034" r034)

(l/calculation "L07-034" 12 r034)

(l/note "L07.06")

(l/nav "L07.06")
