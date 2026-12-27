^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.4")

;; # 4.4 状态图

(p/overview "4.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.4"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-4 (atom (p/initial (m/models "4.4"))))

(p/parameters #'!4-4 "4.4" (m/models "4.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-4 (p/solve (m/models "4.4") @!4-4))

(p/graph "4.4" r4-4)

(p/calculation "4.4" r4-4)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-4-1 (atom (p/initial (m/models "4.4-1"))))

(p/parameters #'!4-4-1 "4.4-1" (m/models "4.4-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-4-1 (p/solve (m/models "4.4-1") @!4-4-1))

(p/graph "4.4-1" r4-4-1)

(p/calculation "4.4-1" r4-4-1)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

(p/equation material 16)

(p/prose material 17)

(p/equation material 18)

(p/prose material 19)

(p/equation material 20)

(p/prose material 21)

(p/equation material 22)

(p/prose material 23)

(p/equation material 24)

(p/prose material 25)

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

(p/equation material 59)

(p/prose material 60)

(p/prose material 61)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-4-2 (atom (p/initial (m/models "4.4-2"))))

(p/parameters #'!4-4-2 "4.4-2" (m/models "4.4-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-4-2 (p/solve (m/models "4.4-2") @!4-4-2))

(p/graph "4.4-2" r4-4-2)

(p/calculation "4.4-2" r4-4-2)

(p/equation material 62)

(p/prose material 63)

(p/prose material 64)

(p/prose material 65)

(p/equation material 66)

(p/prose material 67)

(p/equation material 68)

(p/prose material 69)

(p/equation material 70)

(p/prose material 71)

(p/equation material 72)

(p/prose material 73)

(p/equation material 74)

(p/prose material 75)

(p/equation material 76)

(p/prose material 77)

(p/equation material 78)

(p/prose material 79)

(p/equation material 80)

(p/prose material 81)

(p/equation material 82)

(p/prose material 83)

(p/equation material 84)

(p/prose material 85)

(p/equation material 86)

(p/prose material 87)

(p/equation material 88)

(p/prose material 89)

(p/equation material 90)

(p/prose material 91)

(p/equation material 92)

(p/prose material 93)

(p/equation material 94)

(p/prose material 95)

(p/prose material 96)

(p/equation material 97)

(p/prose material 98)

(p/equation material 99)

(p/prose material 100)

(p/equation material 101)

(p/prose material 102)

(p/equation material 103)

(p/prose material 104)

(p/equation material 105)

(p/prose material 106)

(p/equation material 107)

(p/prose material 108)

(p/equation material 109)

(p/prose material 110)

(p/prose material 111)

(p/note "4.4")

(p/nav "4.4")
