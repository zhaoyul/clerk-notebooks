^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.05")

;; # 1.5 过时的知识和下一代的书架

(l/overview "L01.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b028 "L01-028" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 7) @!b028))

(l/graph "L01-028" r028)

(l/calculation "L01-028" 7 r028)

(p/prose material 1)

(l/source material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b030 "L01-030" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 8) @!b030))

(l/graph "L01-030" r030)

(l/calculation "L01-030" 8 r030)

(p/prose material 3)

(l/note "L01.05")

(l/nav "L01.05")
