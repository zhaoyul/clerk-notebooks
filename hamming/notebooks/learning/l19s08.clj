^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.08")

;; # 19.8 采样、混叠与实现精度

(l/overview "L19.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b035 "L19-035" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 14) @!b035))

(l/graph "L19-035" r035)

(l/calculation "L19-035" 14 r035)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b036 "L19-036" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 15) @!b036))

(l/graph "L19-036" r036)

(l/calculation "L19-036" 15 r036)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b037 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b037 "L19-037" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r037 (p/solve (nth m/models 16) @!b037))

(l/graph "L19-037" r037)

(l/calculation "L19-037" 16 r037)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 17))))

(l/parameters #'!b039 "L19-039" (nth m/models 17))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 17) @!b039))

(l/graph "L19-039" r039)

(l/calculation "L19-039" 17 r039)

(l/note "L19.08")

(l/nav "L19.08")
