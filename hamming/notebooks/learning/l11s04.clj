^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.04")

;; # 11.4 从均匀分布到逗号码

(l/overview "L11.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b032 "L11-032" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 6) @!b032))

(l/graph "L11-032" r032)

(l/calculation "L11-032" 6 r032)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b033 "L11-033" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 7) @!b033))

(l/graph "L11-033" r033)

(l/calculation "L11-033" 7 r033)

(l/note "L11.04")

(l/nav "L11.04")
