^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.05")

;; # 7.5 候选方案和持续监测

(l/overview "L07.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b027 "L07-027" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 8) @!b027))

(l/graph "L07-027" r027)

(l/calculation "L07-027" 8 r027)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b030 "L07-030" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 9) @!b030))

(l/graph "L07-030" r030)

(l/calculation "L07-030" 9 r030)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b032 "L07-032" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 10) @!b032))

(l/graph "L07-032" r032)

(l/calculation "L07-032" 10 r032)

(l/note "L07.05")

(l/nav "L07.05")
