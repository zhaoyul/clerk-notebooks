^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.3")

;; # 10.3 当你无法计算结果时

(p/overview "10.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-3 (atom (p/initial (m/models "10.3"))))

(p/parameters #'!10-3 "10.3" (m/models "10.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-3 (p/solve (m/models "10.3") @!10-3))

(p/graph "10.3" r10-3)

(p/calculation "10.3" r10-3)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-3-1 (atom (p/initial (m/models "10.3-1"))))

(p/parameters #'!10-3-1 "10.3-1" (m/models "10.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-3-1 (p/solve (m/models "10.3-1") @!10-3-1))

(p/graph "10.3-1" r10-3-1)

(p/calculation "10.3-1" r10-3-1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/prose material 9)

(p/note "10.3")

(p/nav "10.3")
