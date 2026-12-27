^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l22s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l22 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L22.02")

;; # 22.2 Stanford 自动判题与 PLATO

(l/overview "L22.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L22.02"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b009 "L22-009" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 2) @!b009))

(l/graph "L22-009" r009)

(l/calculation "L22-009" 2 r009)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b010 "L22-010" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 3) @!b010))

(l/graph "L22-010" r010)

(l/calculation "L22-010" 3 r010)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b012 "L22-012" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 4) @!b012))

(l/graph "L22-012" r012)

(l/calculation "L22-012" 4 r012)

(l/note "L22.02")

(l/nav "L22.02")
