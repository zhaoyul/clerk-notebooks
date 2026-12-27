^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.02")

;; # 2.2 集成电路与信息社会

(l/overview "L02.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b004 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b004 "L02-004" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r004 (p/solve (nth m/models 1) @!b004))

(l/graph "L02-004" r004)

(l/calculation "L02-004" 1 r004)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b005 "L02-005" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 2) @!b005))

(l/graph "L02-005" r005)

(l/calculation "L02-005" 2 r005)

(l/note "L02.02")

(l/nav "L02.02")
