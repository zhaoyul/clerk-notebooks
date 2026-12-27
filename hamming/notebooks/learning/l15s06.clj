^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.06")

;; # 15.6 有限观测的频谱

(l/overview "L15.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.06"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b068 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b068 "L15-068" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r068 (p/solve (nth m/models 9) @!b068))

(l/graph "L15-068" r068)

(l/calculation "L15-068" 9 r068)

(l/note "L15.06")

(l/nav "L15.06")
