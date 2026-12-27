^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.08")

;; # 16.8 积分器的误差增长

(l/overview "L16.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b050 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b050 "L16-050" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r050 (p/solve (nth m/models 15) @!b050))

(l/graph "L16-050" r050)

(l/calculation "L16-050" 15 r050)

(p/prose material 3)

(l/note "L16.08")

(l/nav "L16.08")
