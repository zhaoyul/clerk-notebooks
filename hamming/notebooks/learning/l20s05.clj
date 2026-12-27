^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.05")

;; # 20.5 利用不稳定性解边值问题

(l/overview "L20.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.05"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(l/source material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b041 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b041 "L20-041" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r041 (p/solve (nth m/models 8) @!b041))

(l/graph "L20-041" r041)

(l/calculation "L20-041" 8 r041)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b044 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b044 "L20-044" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r044 (p/solve (nth m/models 9) @!b044))

(l/graph "L20-044" r044)

(l/calculation "L20-044" 9 r044)

(l/note "L20.05")

(l/nav "L20.05")
