^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p07s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m07 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "7.2")

;; # 7.2 Shannon 熵

(p/overview "7.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "7.2"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-2 (atom (p/initial (m/models "7.2"))))

(p/parameters #'!7-2 "7.2" (m/models "7.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-2 (p/solve (m/models "7.2") @!7-2))

(p/graph "7.2" r7-2)

(p/calculation "7.2" r7-2)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/prose material 12)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-2-1 (atom (p/initial (m/models "7.2-1"))))

(p/parameters #'!7-2-1 "7.2-1" (m/models "7.2-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-2-1 (p/solve (m/models "7.2-1") @!7-2-1))

(p/graph "7.2-1" r7-2-1)

(p/calculation "7.2-1" r7-2-1)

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

(p/prose material 26)

(p/equation material 27)

(p/prose material 28)

(p/equation material 29)

(p/prose material 30)

(p/equation material 31)

(p/prose material 32)

(p/equation material 33)

(p/prose material 34)

(p/equation material 35)

(p/prose material 36)

(p/equation material 37)

(p/prose material 38)

(p/equation material 39)

(p/prose material 40)

(p/equation material 41)

(p/prose material 42)

(p/equation material 43)

(p/prose material 44)

(p/equation material 45)

(p/prose material 46)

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

(p/prose material 59)

(p/equation material 60)

(p/prose material 61)

(p/equation material 62)

(p/prose material 63)

(p/prose material 64)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-2-2 (atom (p/initial (m/models "7.2-2"))))

(p/parameters #'!7-2-2 "7.2-2" (m/models "7.2-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-2-2 (p/solve (m/models "7.2-2") @!7-2-2))

(p/graph "7.2-2" r7-2-2)

(p/calculation "7.2-2" r7-2-2)

(p/equation material 65)

(p/prose material 66)

(p/equation material 67)

(p/prose material 68)

(p/prose material 69)

(p/note "7.2")

(p/nav "7.2")
