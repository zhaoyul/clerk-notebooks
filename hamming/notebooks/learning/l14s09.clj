^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.09")

;; # 14.9 正交投影与 Bessel 界

(l/overview "L14.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.09"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/equation material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b090 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b090 "L14-090" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r090 (p/solve (nth m/models 15) @!b090))

(l/graph "L14-090" r090)

(l/calculation "L14-090" 15 r090)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/prose material 21)

(p/equation material 22)

(p/prose material 23)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b105 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b105 "L14-105" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r105 (p/solve (nth m/models 16) @!b105))

(l/graph "L14-105" r105)

(l/calculation "L14-105" 16 r105)

(l/note "L14.09")

(l/nav "L14.09")
