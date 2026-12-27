^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.01")

;; # 5.1 用演讲训练表达

(l/overview "L05.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b005 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b005 "L05-005" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r005 (p/solve (nth m/models 0) @!b005))

(l/graph "L05-005" r005)

(l/calculation "L05-005" 0 r005)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b008 "L05-008" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 1) @!b008))

(l/graph "L05-008" r008)

(l/calculation "L05-008" 1 r008)

(l/note "L05.01")

(l/nav "L05.01")
