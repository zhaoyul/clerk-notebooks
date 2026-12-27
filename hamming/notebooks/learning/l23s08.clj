^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.08")

;; # 23.8 从实际错误到数学运算

(l/overview "L23.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b051 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b051 "L23-051" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r051 (p/solve (nth m/models 12) @!b051))

(l/graph "L23-051" r051)

(l/calculation "L23-051" 12 r051)

(p/prose material 4)

(p/prose material 5)

(l/note "L23.08")

(l/nav "L23.08")
