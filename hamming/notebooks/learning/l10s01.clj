^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.01")

;; # 10.1 信源、信道与噪声

(l/overview "L10.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.01"))

(p/prose material 0)

(p/prose material 1)

(l/source material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

(p/prose material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b010 "L10-010" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 0) @!b010))

(l/graph "L10-010" r010)

(l/calculation "L10-010" 0 r010)

(p/prose material 10)

(p/prose material 11)

(l/note "L10.01")

(l/nav "L10.01")
