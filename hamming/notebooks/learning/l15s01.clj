^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.01")

;; # 15.1 三点与五点平均的串联

(l/overview "L15.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(l/source material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b006 "L15-006" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 0) @!b006))

(l/graph "L15-006" r006)

(l/calculation "L15-006" 0 r006)

(l/note "L15.01")

(l/nav "L15.01")
