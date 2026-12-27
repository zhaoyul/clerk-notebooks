^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.02")

;; # 5.2 先做难题还是先做便宜的题

(l/overview "L05.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b012 "L05-012" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 2) @!b012))

(l/graph "L05-012" r012)

(l/calculation "L05-012" 2 r012)

(l/note "L05.02")

(l/nav "L05.02")
