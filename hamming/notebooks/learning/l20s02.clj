^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.02")

;; # 20.2 从切线外推到预测校正

(l/overview "L20.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.02"))

(p/prose material 0)

(l/source material 1)

(l/source material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b017 "L20-017" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 2) @!b017))

(l/graph "L20-017" r017)

(l/calculation "L20-017" 2 r017)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b019 "L20-019" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 3) @!b019))

(l/graph "L20-019" r019)

(l/calculation "L20-019" 3 r019)

(l/note "L20.02")

(l/nav "L20.02")
