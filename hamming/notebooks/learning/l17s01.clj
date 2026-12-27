^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.01")

;; # 17.1 实时因果性和稳态传递函数

(l/overview "L17.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.01"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b004 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b004 "L17-004" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r004 (p/solve (nth m/models 0) @!b004))

(l/graph "L17-004" r004)

(l/calculation "L17-004" 0 r004)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b011 "L17-011" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 1) @!b011))

(l/graph "L17-011" r011)

(l/calculation "L17-011" 1 r011)

(l/note "L17.01")

(l/nav "L17.01")
