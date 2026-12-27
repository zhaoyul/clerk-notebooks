^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.09")

;; # 29.9 人的判断与代码行数

(l/overview "L29.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.09"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b032 "L29-032" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 13) @!b032))

(l/graph "L29-032" r032)

(l/calculation "L29-032" 13 r032)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b034 "L29-034" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 14) @!b034))

(l/graph "L29-034" r034)

(l/calculation "L29-034" 14 r034)

(p/prose material 4)

(p/prose material 5)

(l/note "L29.09")

(l/nav "L29.09")
