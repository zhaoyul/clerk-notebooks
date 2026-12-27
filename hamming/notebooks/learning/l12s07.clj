^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.07")

;; # 12.7 球体积和可装入的码字数

(l/overview "L12.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b041 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b041 "L12-041" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r041 (p/solve (nth m/models 12) @!b041))

(l/graph "L12-041" r041)

(l/calculation "L12-041" 12 r041)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b045 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b045 "L12-045" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r045 (p/solve (nth m/models 13) @!b045))

(l/graph "L12-045" r045)

(l/calculation "L12-045" 13 r045)

(l/note "L12.07")

(l/nav "L12.07")
