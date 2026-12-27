^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.11")

;; # 30.11 争取研究自由与回顾自己的改变

(l/overview "L30.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.11"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b036 "L30-036" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 15) @!b036))

(l/graph "L30-036" r036)

(l/calculation "L30-036" 15 r036)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(l/note "L30.11")

(l/nav "L30.11")
