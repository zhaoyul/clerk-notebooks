^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.05")

;; # 26.5 人和机器如何分工

(l/overview "L26.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.05"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b025 "L26-025" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 8) @!b025))

(l/graph "L26-025" r025)

(l/calculation "L26-025" 8 r025)

(l/note "L26.05")

(l/nav "L26.05")
