^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l22s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l22 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L22.06")

;; # 22.6 积分伪装与被推迟的代价

(l/overview "L22.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L22.06"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b035 "L22-035" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 12) @!b035))

(l/graph "L22-035" r035)

(l/calculation "L22-035" 12 r035)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b036 "L22-036" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 13) @!b036))

(l/graph "L22-036" r036)

(l/calculation "L22-036" 13 r036)

(l/note "L22.06")

(l/nav "L22.06")
