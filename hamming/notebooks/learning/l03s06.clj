^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.06")

;; # 3.6 怎样检验速度饱和的预测

(l/overview "L03.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b035 "L03-035" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 12) @!b035))

(l/graph "L03-035" r035)

(l/calculation "L03-035" 12 r035)

(p/prose material 5)

(l/note "L03.06")

(l/nav "L03.06")
