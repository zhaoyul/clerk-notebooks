^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.02")

;; # 1.2 教练, 画家和自己的风格

(l/overview "L01.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b009 "L01-009" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 1) @!b009))

(l/graph "L01-009" r009)

(l/calculation "L01-009" 1 r009)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b013 "L01-013" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 2) @!b013))

(l/graph "L01-013" r013)

(l/calculation "L01-013" 2 r013)

(l/note "L01.02")

(l/nav "L01.02")
