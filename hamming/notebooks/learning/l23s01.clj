^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.01")

;; # 23.1 数学作为清晰表达

(l/overview "L23.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b009 "L23-009" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 0) @!b009))

(l/graph "L23-009" r009)

(l/calculation "L23-009" 0 r009)

(p/prose material 9)

(l/note "L23.01")

(l/nav "L23.01")
