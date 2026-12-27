^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.09")

;; # 6.9 让两个版本自己比赛

(l/overview "L06.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.09"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b035 "L06-035" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 11) @!b035))

(l/graph "L06-035" r035)

(l/calculation "L06-035" 11 r035)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(l/note "L06.09")

(l/nav "L06.09")
