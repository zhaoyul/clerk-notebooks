^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.03")

;; # 18.3 天气网格与不同尺度的稳定性

(l/overview "L18.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.03"))

(l/source material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b017 "L18-017" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 4) @!b017))

(l/graph "L18-017" r017)

(l/calculation "L18-017" 4 r017)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b019 "L18-019" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 5) @!b019))

(l/graph "L18-019" r019)

(l/calculation "L18-019" 5 r019)

(p/prose material 4)

(l/note "L18.03")

(l/nav "L18.03")
