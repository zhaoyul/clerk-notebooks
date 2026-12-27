^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.06")

;; # 12.6 把码字看作立方体顶点

(l/overview "L12.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(l/source material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b038 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b038 "L12-038" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r038 (p/solve (nth m/models 11) @!b038))

(l/graph "L12-038" r038)

(l/calculation "L12-038" 11 r038)

(p/prose material 5)

(l/source material 6)

(l/note "L12.06")

(l/nav "L12.06")
