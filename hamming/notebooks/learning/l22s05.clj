^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l22s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l22 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L22.05")

;; # 22.5 从坐标图到抽象模式

(l/overview "L22.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L22.05"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b025 "L22-025" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 10) @!b025))

(l/graph "L22-025" r025)

(l/calculation "L22-025" 10 r025)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b032 "L22-032" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 11) @!b032))

(l/graph "L22-032" r032)

(l/calculation "L22-032" 11 r032)

(l/note "L22.05")

(l/nav "L22.05")
