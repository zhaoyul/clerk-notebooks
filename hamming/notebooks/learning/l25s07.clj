^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.07")

;; # 25.7 何时放弃一个问题

(l/overview "L25.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b025 "L25-025" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 12) @!b025))

(l/graph "L25-025" r025)

(l/calculation "L25-025" 12 r025)

(p/prose material 1)

(l/note "L25.07")

(l/nav "L25.07")
