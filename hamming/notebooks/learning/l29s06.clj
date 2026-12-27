^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.06")

;; # 29.6 尺度如何改变印象

(l/overview "L29.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b022 "L29-022" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 8) @!b022))

(l/graph "L29-022" r022)

(l/calculation "L29-022" 8 r022)

(p/prose material 4)

(l/note "L29.06")

(l/nav "L29.06")
