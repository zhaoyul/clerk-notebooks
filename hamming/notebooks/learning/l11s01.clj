^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.01")

;; # 11.1 交换论证与最短码长

(l/overview "L11.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/equation material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b012 "L11-012" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 0) @!b012))

(l/graph "L11-012" r012)

(l/calculation "L11-012" 0 r012)

(p/prose material 12)

(l/note "L11.01")

(l/nav "L11.01")
