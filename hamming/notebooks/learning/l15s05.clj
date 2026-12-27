^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.05")

;; # 15.5 序列卷积与频域相乘

(l/overview "L15.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.05"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b059 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b059 "L15-059" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r059 (p/solve (nth m/models 8) @!b059))

(l/graph "L15-059" r059)

(l/calculation "L15-059" 8 r059)

(l/note "L15.05")

(l/nav "L15.05")
