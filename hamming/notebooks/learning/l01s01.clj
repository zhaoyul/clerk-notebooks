^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.01")

;; # 1.1 从第一手经验学习思考方式

(l/overview "L01.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b006 "L01-006" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 0) @!b006))

(l/graph "L01-006" r006)

(l/calculation "L01-006" 0 r006)

(l/note "L01.01")

(l/nav "L01.01")
