^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.05")

;; # 2.5 信息如何改变组织

(l/overview "L02.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b009 "L02-009" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 6) @!b009))

(l/graph "L02-009" r009)

(l/calculation "L02-009" 6 r009)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b010 "L02-010" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 7) @!b010))

(l/graph "L02-010" r010)

(l/calculation "L02-010" 7 r010)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b011 "L02-011" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 8) @!b011))

(l/graph "L02-011" r011)

(l/calculation "L02-011" 8 r011)

(l/note "L02.05")

(l/nav "L02.05")
