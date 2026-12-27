^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.2")

;; # 9.2 正态分布

(p/overview "9.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.2"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-2 (atom (p/initial (m/models "9.2"))))

(p/parameters #'!9-2 "9.2" (m/models "9.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-2 (p/solve (m/models "9.2") @!9-2))

(p/graph "9.2" r9-2)

(p/calculation "9.2" r9-2)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/prose material 21)

(p/prose material 22)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-2-1 (atom (p/initial (m/models "9.2-1"))))

(p/parameters #'!9-2-1 "9.2-1" (m/models "9.2-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-2-1 (p/solve (m/models "9.2-1") @!9-2-1))

(p/graph "9.2-1" r9-2-1)

(p/calculation "9.2-1" r9-2-1)

(p/equation material 23)

(p/prose material 24)

(p/equation material 25)

(p/prose material 26)

(p/equation material 27)

(p/prose material 28)

(p/prose material 29)

(p/note "9.2")

(p/nav "9.2")
