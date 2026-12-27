^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.07")

;; # 20.7 独立验证和盲法

(l/overview "L20.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b052 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b052 "L20-052" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r052 (p/solve (nth m/models 11) @!b052))

(l/graph "L20-052" r052)

(l/calculation "L20-052" 11 r052)

(p/prose material 3)

(p/prose material 4)

(l/note "L20.07")

(l/nav "L20.07")
