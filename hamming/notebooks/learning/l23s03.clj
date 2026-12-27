^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.03")

;; # 23.3 发现, 创造和形式推理

(l/overview "L23.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b020 "L23-020" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 4) @!b020))

(l/graph "L23-020" r020)

(l/calculation "L23-020" 4 r020)

(l/note "L23.03")

(l/nav "L23.03")
