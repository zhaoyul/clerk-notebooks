^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.09")

;; # 13.9 容量证明的最后一步

(l/overview "L13.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.09"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b088 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b088 "L13-088" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r088 (p/solve (nth m/models 15) @!b088))

(l/graph "L13-088" r088)

(l/calculation "L13-088" 15 r088)

(p/prose material 5)

(l/note "L13.09")

(l/nav "L13.09")
