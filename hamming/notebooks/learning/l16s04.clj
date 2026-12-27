^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.04")

;; # 16.4 平台高度与多边缘干扰

(l/overview "L16.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.04"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b032 "L16-032" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 5) @!b032))

(l/graph "L16-032" r032)

(l/calculation "L16-032" 5 r032)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b034 "L16-034" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 6) @!b034))

(l/graph "L16-034" r034)

(l/calculation "L16-034" 6 r034)

(l/note "L16.04")

(l/nav "L16.04")
