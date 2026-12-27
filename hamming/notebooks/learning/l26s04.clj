^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.04")

;; # 26.4 当评审的时间有限

(l/overview "L26.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b019 "L26-019" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 5) @!b019))

(l/graph "L26-019" r019)

(l/calculation "L26-019" 5 r019)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b020 "L26-020" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 6) @!b020))

(l/graph "L26-020" r020)

(l/calculation "L26-020" 6 r020)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b022 "L26-022" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 7) @!b022))

(l/graph "L26-022" r022)

(l/calculation "L26-022" 7 r022)

(l/note "L26.04")

(l/nav "L26.04")
