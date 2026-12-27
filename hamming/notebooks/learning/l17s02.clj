^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.02")

;; # 17.2 淋浴调温与反馈延迟

(l/overview "L17.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.02"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b014 "L17-014" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 2) @!b014))

(l/graph "L17-014" r014)

(l/calculation "L17-014" 2 r014)

(l/note "L17.02")

(l/nav "L17.02")
