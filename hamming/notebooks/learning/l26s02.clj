^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.02")

;; # 26.2 大陆漂移的三组证据

(l/overview "L26.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b007 "L26-007" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 2) @!b007))

(l/graph "L26-007" r007)

(l/calculation "L26-007" 2 r007)

(l/note "L26.02")

(l/nav "L26.02")
