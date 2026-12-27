^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.05")

;; # 12.5 再加一位检出双错

(l/overview "L12.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.05"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b032 "L12-032" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 9) @!b032))

(l/graph "L12-032" r032)

(l/calculation "L12-032" 9 r032)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b033 "L12-033" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 10) @!b033))

(l/graph "L12-033" r033)

(l/calculation "L12-033" 10 r033)

(l/note "L12.05")

(l/nav "L12.05")
