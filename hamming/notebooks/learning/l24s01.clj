^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.01")

;; # 24.1 连续模型遇到离散谱线

(l/overview "L24.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b004 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b004 "L24-004" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r004 (p/solve (nth m/models 0) @!b004))

(l/graph "L24-004" r004)

(l/calculation "L24-004" 0 r004)

(l/note "L24.01")

(l/nav "L24.01")
