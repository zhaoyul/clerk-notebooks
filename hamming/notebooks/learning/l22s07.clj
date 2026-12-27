^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l22s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l22 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L22.07")

;; # 22.7 管理模拟的迁移边界

(l/overview "L22.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L22.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b039 "L22-039" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 14) @!b039))

(l/graph "L22-039" r039)

(l/calculation "L22-039" 14 r039)

(l/note "L22.07")

(l/nav "L22.07")
