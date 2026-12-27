^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.03")

;; # 27.3 试点为什么失效

(l/overview "L27.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b011 "L27-011" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 6) @!b011))

(l/graph "L27-011" r011)

(l/calculation "L27-011" 6 r011)

(l/source material 1)

(l/note "L27.03")

(l/nav "L27.03")
