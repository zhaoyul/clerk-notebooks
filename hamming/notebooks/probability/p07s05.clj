^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p07s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m07 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "7.5")

;; # 7.5 最大熵原理

(p/overview "7.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "7.5"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-5 (atom (p/initial (m/models "7.5"))))

(p/parameters #'!7-5 "7.5" (m/models "7.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-5 (p/solve (m/models "7.5") @!7-5))

(p/graph "7.5" r7-5)

(p/calculation "7.5" r7-5)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-5-1 (atom (p/initial (m/models "7.5-1"))))

(p/parameters #'!7-5-1 "7.5-1" (m/models "7.5-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-5-1 (p/solve (m/models "7.5-1") @!7-5-1))

(p/graph "7.5-1" r7-5-1)

(p/calculation "7.5-1" r7-5-1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/prose material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-5-2 (atom (p/initial (m/models "7.5-2"))))

(p/parameters #'!7-5-2 "7.5-2" (m/models "7.5-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-5-2 (p/solve (m/models "7.5-2") @!7-5-2))

(p/graph "7.5-2" r7-5-2)

(p/calculation "7.5-2" r7-5-2)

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

(p/equation material 21)

(p/prose material 22)

(p/equation material 23)

(p/prose material 24)

(p/equation material 25)

(p/equation material 26)

(p/prose material 27)

(p/equation material 28)

(p/prose material 29)

(p/equation material 30)

(p/prose material 31)

(p/equation material 32)

(p/prose material 33)

(p/equation material 34)

(p/prose material 35)

(p/equation material 36)

(p/prose material 37)

(p/equation material 38)

(p/prose material 39)

(p/equation material 40)

(p/prose material 41)

(p/prose material 42)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-5-3 (atom (p/initial (m/models "7.5-3"))))

(p/parameters #'!7-5-3 "7.5-3" (m/models "7.5-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-5-3 (p/solve (m/models "7.5-3") @!7-5-3))

(p/graph "7.5-3" r7-5-3)

(p/calculation "7.5-3" r7-5-3)

(p/prose material 43)

(p/equation material 44)

(p/prose material 45)

(p/equation material 46)

(p/equation material 47)

(p/prose material 48)

(p/equation material 49)

(p/prose material 50)

(p/equation material 51)

(p/prose material 52)

(p/equation material 53)

(p/prose material 54)

(p/equation material 55)

(p/prose material 56)

(p/equation material 57)

(p/prose material 58)

(p/equation material 59)

(p/prose material 60)

(p/equation material 61)

(p/prose material 62)

(p/equation material 63)

(p/equation material 64)

(p/prose material 65)

(p/equation material 66)

(p/prose material 67)

(p/equation material 68)

(p/equation material 69)

(p/prose material 70)

(p/note "7.5")

(p/nav "7.5")
