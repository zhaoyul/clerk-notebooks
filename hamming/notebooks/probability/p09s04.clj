^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.4")

;; # 9.4 用正态分布作近似

(p/overview "9.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-4 (atom (p/initial (m/models "9.4"))))

(p/parameters #'!9-4 "9.4" (m/models "9.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-4 (p/solve (m/models "9.4") @!9-4))

(p/graph "9.4" r9-4)

(p/calculation "9.4" r9-4)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-4-1 (atom (p/initial (m/models "9.4-1"))))

(p/parameters #'!9-4-1 "9.4-1" (m/models "9.4-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-4-1 (p/solve (m/models "9.4-1") @!9-4-1))

(p/graph "9.4-1" r9-4-1)

(p/calculation "9.4-1" r9-4-1)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-4-2 (atom (p/initial (m/models "9.4-2"))))

(p/parameters #'!9-4-2 "9.4-2" (m/models "9.4-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-4-2 (p/solve (m/models "9.4-2") @!9-4-2))

(p/graph "9.4-2" r9-4-2)

(p/calculation "9.4-2" r9-4-2)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/prose material 15)

(p/note "9.4")

(p/nav "9.4")
