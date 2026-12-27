^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.09")

;; # 27.9 抽查、问卷和汇总

(l/overview "L27.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.09"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b036 "L27-036" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 15) @!b036))

(l/graph "L27-036" r036)

(l/calculation "L27-036" 15 r036)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b038 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b038 "L27-038" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r038 (p/solve (nth m/models 16) @!b038))

(l/graph "L27-038" r038)

(l/calculation "L27-038" 16 r038)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 17))))

(l/parameters #'!b039 "L27-039" (nth m/models 17))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 17) @!b039))

(l/graph "L27-039" r039)

(l/calculation "L27-039" 17 r039)

(l/note "L27.09")

(l/nav "L27.09")
