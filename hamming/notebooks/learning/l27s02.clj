^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.02")

;; # 27.2 如何发现不可能的记录

(l/overview "L27.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b008 "L27-008" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 3) @!b008))

(l/graph "L27-008" r008)

(l/calculation "L27-008" 3 r008)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b009 "L27-009" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 4) @!b009))

(l/graph "L27-009" r009)

(l/calculation "L27-009" 4 r009)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b010 "L27-010" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 5) @!b010))

(l/graph "L27-010" r010)

(l/calculation "L27-010" 5 r010)

(l/note "L27.02")

(l/nav "L27.02")
