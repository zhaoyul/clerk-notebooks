^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.06")

;; # 30.6 Tukey 与知识的复利

(l/overview "L30.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b022 "L30-022" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 8) @!b022))

(l/graph "L30-022" r022)

(l/calculation "L30-022" 8 r022)

(l/note "L30.06")

(l/nav "L30.06")
