^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.07")

;; # 6.7 立方棋盘上的 76 条直线

(l/overview "L06.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.07"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b028 "L06-028" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 8) @!b028))

(l/graph "L06-028" r028)

(l/calculation "L06-028" 8 r028)

(p/prose material 2)

(l/note "L06.07")

(l/nav "L06.07")
