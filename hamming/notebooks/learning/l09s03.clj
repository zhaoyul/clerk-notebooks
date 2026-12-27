^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.03")

;; # 9.3 渐近等价与绝对误差

(l/overview "L09.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.03"))

(p/prose material 0)

(p/equation material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b033 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b033 "L09-033" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r033 (p/solve (nth m/models 5) @!b033))

(l/graph "L09-033" r033)

(l/calculation "L09-033" 5 r033)

(l/note "L09.03")

(l/nav "L09.03")
