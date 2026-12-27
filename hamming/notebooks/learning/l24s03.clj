^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.03")

;; # 24.3 同一组观测能否唯一确定理论

(l/overview "L24.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b010 "L24-010" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 4) @!b010))

(l/graph "L24-010" r010)

(l/calculation "L24-010" 4 r010)

(l/note "L24.03")

(l/nav "L24.03")
