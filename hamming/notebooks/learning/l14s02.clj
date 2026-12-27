^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.02")

;; # 14.2 为什么选 Fourier 基底

(l/overview "L14.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b011 "L14-011" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 2) @!b011))

(l/graph "L14-011" r011)

(l/calculation "L14-011" 2 r011)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b013 "L14-013" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 3) @!b013))

(l/graph "L14-013" r013)

(l/calculation "L14-013" 3 r013)

(p/prose material 6)

(p/prose material 7)

(l/note "L14.02")

(l/nav "L14.02")
