^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.01")

;; # 12.1 周末停机与多数表决

(l/overview "L12.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b004 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b004 "L12-004" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r004 (p/solve (nth m/models 0) @!b004))

(l/graph "L12-004" r004)

(l/calculation "L12-004" 0 r004)

(p/prose material 4)

(l/note "L12.01")

(l/nav "L12.01")
