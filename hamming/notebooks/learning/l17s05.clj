^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.05")

;; # 17.5 自由度和跨专业协作

(l/overview "L17.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b025 "L17-025" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 7) @!b025))

(l/graph "L17-025" r025)

(l/calculation "L17-025" 7 r025)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b027 "L17-027" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 8) @!b027))

(l/graph "L17-027" r027)

(l/calculation "L17-027" 8 r027)

(p/prose material 3)

(p/prose material 4)

(l/note "L17.05")

(l/nav "L17.05")
