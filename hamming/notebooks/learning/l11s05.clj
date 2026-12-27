^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.05")

;; # 11.5 奇偶校验的能力与盲点

(l/overview "L11.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.05"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b036 "L11-036" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 8) @!b036))

(l/graph "L11-036" r036)

(l/calculation "L11-036" 8 r036)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b039 "L11-039" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 9) @!b039))

(l/graph "L11-039" r039)

(l/calculation "L11-039" 9 r039)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b040 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b040 "L11-040" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r040 (p/solve (nth m/models 10) @!b040))

(l/graph "L11-040" r040)

(l/calculation "L11-040" 10 r040)

(l/note "L11.05")

(l/nav "L11.05")
