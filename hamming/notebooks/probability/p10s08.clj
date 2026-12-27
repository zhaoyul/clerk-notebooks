^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.8")

;; # 10.8 一些简单分布

(p/overview "10.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-8 (atom (p/initial (m/models "10.8"))))

(p/parameters #'!10-8 "10.8" (m/models "10.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-8 (p/solve (m/models "10.8") @!10-8))

(p/graph "10.8" r10-8)

(p/calculation "10.8" r10-8)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-8-1 (atom (p/initial (m/models "10.8-1"))))

(p/parameters #'!10-8-1 "10.8-1" (m/models "10.8-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-8-1 (p/solve (m/models "10.8-1") @!10-8-1))

(p/graph "10.8-1" r10-8-1)

(p/calculation "10.8-1" r10-8-1)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

(p/prose material 16)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-8-2 (atom (p/initial (m/models "10.8-2"))))

(p/parameters #'!10-8-2 "10.8-2" (m/models "10.8-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-8-2 (p/solve (m/models "10.8-2") @!10-8-2))

(p/graph "10.8-2" r10-8-2)

(p/calculation "10.8-2" r10-8-2)

(p/prose material 17)

(p/prose material 18)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-8-3 (atom (p/initial (m/models "10.8-3"))))

(p/parameters #'!10-8-3 "10.8-3" (m/models "10.8-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-8-3 (p/solve (m/models "10.8-3") @!10-8-3))

(p/graph "10.8-3" r10-8-3)

(p/calculation "10.8-3" r10-8-3)

(p/equation material 19)

(p/prose material 20)

(p/note "10.8")

(p/nav "10.8")
