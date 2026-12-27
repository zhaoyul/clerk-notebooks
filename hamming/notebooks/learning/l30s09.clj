^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.09")

;; # 30.9 把一次解答变成可复用的方法

(l/overview "L30.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.09"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b028 "L30-028" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 12) @!b028))

(l/graph "L30-028" r028)

(l/calculation "L30-028" 12 r028)

(p/prose material 2)

(l/note "L30.09")

(l/nav "L30.09")
