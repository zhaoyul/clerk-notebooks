^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p07s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m07 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "7.3")

;; # 7.3 熵函数的一些数学性质

(p/overview "7.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "7.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-3 (atom (p/initial (m/models "7.3"))))

(p/parameters #'!7-3 "7.3" (m/models "7.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-3 (p/solve (m/models "7.3") @!7-3))

(p/graph "7.3" r7-3)

(p/calculation "7.3" r7-3)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-3-1 (atom (p/initial (m/models "7.3-1"))))

(p/parameters #'!7-3-1 "7.3-1" (m/models "7.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-3-1 (p/solve (m/models "7.3-1") @!7-3-1))

(p/graph "7.3-1" r7-3-1)

(p/calculation "7.3-1" r7-3-1)

(p/equation material 2)

(p/prose material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-3-2 (atom (p/initial (m/models "7.3-2"))))

(p/parameters #'!7-3-2 "7.3-2" (m/models "7.3-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-3-2 (p/solve (m/models "7.3-2") @!7-3-2))

(p/graph "7.3-2" r7-3-2)

(p/calculation "7.3-2" r7-3-2)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

(p/prose material 16)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-3-3 (atom (p/initial (m/models "7.3-3"))))

(p/parameters #'!7-3-3 "7.3-3" (m/models "7.3-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-3-3 (p/solve (m/models "7.3-3") @!7-3-3))

(p/graph "7.3-3" r7-3-3)

(p/calculation "7.3-3" r7-3-3)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/equation material 21)

(p/prose material 22)

(p/equation material 23)

(p/prose material 24)

(p/equation material 25)

(p/prose material 26)

(p/equation material 27)

(p/prose material 28)

(p/prose material 29)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-3-4 (atom (p/initial (m/models "7.3-4"))))

(p/parameters #'!7-3-4 "7.3-4" (m/models "7.3-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-3-4 (p/solve (m/models "7.3-4") @!7-3-4))

(p/graph "7.3-4" r7-3-4)

(p/calculation "7.3-4" r7-3-4)

(p/equation material 30)

(p/prose material 31)

(p/equation material 32)

(p/prose material 33)

(p/equation material 34)

(p/prose material 35)

(p/equation material 36)

(p/prose material 37)

(p/prose material 38)

(p/note "7.3")

(p/nav "7.3")
