^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.03")

;; # 30.3 化学家餐桌上的三个问题

(l/overview "L30.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.03"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b013 "L30-013" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 3) @!b013))

(l/graph "L30-013" r013)

(l/calculation "L30-013" 3 r013)

(p/prose material 2)

(p/prose material 3)

(l/note "L30.03")

(l/nav "L30.03")
