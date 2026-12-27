^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.06")

;; # 17.6 非线性与中值滤波

(l/overview "L17.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.06"))

(p/prose material 0)

(p/prose material 1)

(l/source material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b032 "L17-032" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 9) @!b032))

(l/graph "L17-032" r032)

(l/calculation "L17-032" 9 r032)

(p/prose material 3)

(l/note "L17.06")

(l/nav "L17.06")
