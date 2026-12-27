^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.05")

;; # 23.5 逻辑, 构造与可计算性

(l/overview "L23.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.05"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b032 "L23-032" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 7) @!b032))

(l/graph "L23-032" r032)

(l/calculation "L23-032" 7 r032)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b034 "L23-034" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 8) @!b034))

(l/graph "L23-034" r034)

(l/calculation "L23-034" 8 r034)

(l/note "L23.05")

(l/nav "L23.05")
