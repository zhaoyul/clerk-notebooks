^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.09")

;; # 4.9 把学习过程写成可复用程序

(l/overview "L04.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.09"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b054 (atom (p/initial (nth m/models 17))))

(l/parameters #'!b054 "L04-054" (nth m/models 17))

^{::clerk/visibility {:code :hide :result :hide}}
(def r054 (p/solve (nth m/models 17) @!b054))

(l/graph "L04-054" r054)

(l/calculation "L04-054" 17 r054)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(l/note "L04.09")

(l/nav "L04.09")
