^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.05")

;; # 6.5 类比, 证据与意识

(l/overview "L06.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.05"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b022 "L06-022" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 6) @!b022))

(l/graph "L06-022" r022)

(l/calculation "L06-022" 6 r022)

(p/prose material 5)

(l/note "L06.05")

(l/nav "L06.05")
