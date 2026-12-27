^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.06")

;; # 28.6 专家团队与整体目标

(l/overview "L28.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b035 "L28-035" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 9) @!b035))

(l/graph "L28-035" r035)

(l/calculation "L28-035" 9 r035)

(l/note "L28.06")

(l/nav "L28.06")
