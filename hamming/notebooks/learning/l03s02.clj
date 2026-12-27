^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.02")

;; # 3.2 用加法制表和乘法

(l/overview "L03.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b009 "L03-009" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 2) @!b009))

(l/graph "L03-009" r009)

(l/calculation "L03-009" 2 r009)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b011 "L03-011" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 3) @!b011))

(l/graph "L03-011" r011)

(l/calculation "L03-011" 3 r011)

(p/prose material 5)

(l/note "L03.02")

(l/nav "L03.02")
