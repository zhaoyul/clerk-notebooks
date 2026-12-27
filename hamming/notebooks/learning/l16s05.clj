^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.05")

;; # 16.5 离散正交与快速变换

(l/overview "L16.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b035 "L16-035" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 7) @!b035))

(l/graph "L16-035" r035)

(l/calculation "L16-035" 7 r035)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b036 "L16-036" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 8) @!b036))

(l/graph "L16-036" r036)

(l/calculation "L16-036" 8 r036)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b038 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b038 "L16-038" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r038 (p/solve (nth m/models 9) @!b038))

(l/graph "L16-038" r038)

(l/calculation "L16-038" 9 r038)

(l/note "L16.05")

(l/nav "L16.05")
