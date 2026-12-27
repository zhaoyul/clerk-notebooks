^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.09")

;; # 9.9 度量改变了圆的形状

(l/overview "L09.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.09"))

(p/prose material 0)

(p/prose material 1)

(l/source material 2)

(l/source material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b106 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b106 "L09-106" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r106 (p/solve (nth m/models 16) @!b106))

(l/graph "L09-106" r106)

(l/calculation "L09-106" 16 r106)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b109 (atom (p/initial (nth m/models 17))))

(l/parameters #'!b109 "L09-109" (nth m/models 17))

^{::clerk/visibility {:code :hide :result :hide}}
(def r109 (p/solve (nth m/models 17) @!b109))

(l/graph "L09-109" r109)

(l/calculation "L09-109" 17 r109)

(p/prose material 8)

(p/prose material 9)

(p/prose material 10)

(l/note "L09.09")

(l/nav "L09.09")
