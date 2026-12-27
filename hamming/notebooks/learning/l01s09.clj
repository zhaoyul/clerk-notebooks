^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.09")

;; # 1.9 随机游走与方向

(l/overview "L01.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.09"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b052 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b052 "L01-052" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r052 (p/solve (nth m/models 13) @!b052))

(l/graph "L01-052" r052)

(l/calculation "L01-052" 13 r052)

(p/prose material 2)

(p/prose material 3)

(l/note "L01.09")

(l/nav "L01.09")
