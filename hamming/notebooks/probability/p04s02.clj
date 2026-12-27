^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.2")

;; # 4.2 伯努利试验

(p/overview "4.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.2"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2 (atom (p/initial (m/models "4.2"))))

(p/parameters #'!4-2 "4.2" (m/models "4.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2 (p/solve (m/models "4.2") @!4-2))

(p/graph "4.2" r4-2)

(p/calculation "4.2" r4-2)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-1 (atom (p/initial (m/models "4.2-1"))))

(p/parameters #'!4-2-1 "4.2-1" (m/models "4.2-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-1 (p/solve (m/models "4.2-1") @!4-2-1))

(p/graph "4.2-1" r4-2-1)

(p/calculation "4.2-1" r4-2-1)

(p/equation material 2)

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

(p/prose material 16)

(p/prose material 17)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-2 (atom (p/initial (m/models "4.2-2"))))

(p/parameters #'!4-2-2 "4.2-2" (m/models "4.2-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-2 (p/solve (m/models "4.2-2") @!4-2-2))

(p/graph "4.2-2" r4-2-2)

(p/calculation "4.2-2" r4-2-2)

(p/prose material 18)

(p/prose material 19)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-3 (atom (p/initial (m/models "4.2-3"))))

(p/parameters #'!4-2-3 "4.2-3" (m/models "4.2-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-3 (p/solve (m/models "4.2-3") @!4-2-3))

(p/graph "4.2-3" r4-2-3)

(p/calculation "4.2-3" r4-2-3)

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

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-4 (atom (p/initial (m/models "4.2-4"))))

(p/parameters #'!4-2-4 "4.2-4" (m/models "4.2-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-4 (p/solve (m/models "4.2-4") @!4-2-4))

(p/graph "4.2-4" r4-2-4)

(p/calculation "4.2-4" r4-2-4)

(p/prose material 39)

(p/prose material 40)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-5 (atom (p/initial (m/models "4.2-5"))))

(p/parameters #'!4-2-5 "4.2-5" (m/models "4.2-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-5 (p/solve (m/models "4.2-5") @!4-2-5))

(p/graph "4.2-5" r4-2-5)

(p/calculation "4.2-5" r4-2-5)

(p/prose material 41)

(p/equation material 42)

(p/prose material 43)

(p/equation material 44)

(p/prose material 45)

(p/equation material 46)

(p/prose material 47)

(p/equation material 48)

(p/prose material 49)

(p/equation material 50)

(p/prose material 51)

(p/prose material 52)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-6 (atom (p/initial (m/models "4.2-6"))))

(p/parameters #'!4-2-6 "4.2-6" (m/models "4.2-6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-6 (p/solve (m/models "4.2-6") @!4-2-6))

(p/graph "4.2-6" r4-2-6)

(p/calculation "4.2-6" r4-2-6)

(p/equation material 53)

(p/prose material 54)

(p/equation material 55)

(p/prose material 56)

(p/equation material 57)

(p/prose material 58)

(p/prose material 59)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-7 (atom (p/initial (m/models "4.2-7"))))

(p/parameters #'!4-2-7 "4.2-7" (m/models "4.2-7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-7 (p/solve (m/models "4.2-7") @!4-2-7))

(p/graph "4.2-7" r4-2-7)

(p/calculation "4.2-7" r4-2-7)

(p/equation material 60)

(p/equation material 61)

(p/equation material 62)

(p/prose material 63)

(p/equation material 64)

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

(p/prose material 78)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-8 (atom (p/initial (m/models "4.2-8"))))

(p/parameters #'!4-2-8 "4.2-8" (m/models "4.2-8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-8 (p/solve (m/models "4.2-8") @!4-2-8))

(p/graph "4.2-8" r4-2-8)

(p/calculation "4.2-8" r4-2-8)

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

(p/equation material 96)

(p/prose material 97)

(p/prose material 98)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-9 (atom (p/initial (m/models "4.2-9"))))

(p/parameters #'!4-2-9 "4.2-9" (m/models "4.2-9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-9 (p/solve (m/models "4.2-9") @!4-2-9))

(p/graph "4.2-9" r4-2-9)

(p/calculation "4.2-9" r4-2-9)

(p/prose material 99)

(p/equation material 100)

(p/prose material 101)

(p/equation material 102)

(p/prose material 103)

(p/equation material 104)

(p/prose material 105)

(p/equation material 106)

(p/prose material 107)

(p/prose material 108)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-2-10 (atom (p/initial (m/models "4.2-10"))))

(p/parameters #'!4-2-10 "4.2-10" (m/models "4.2-10"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-2-10 (p/solve (m/models "4.2-10") @!4-2-10))

(p/graph "4.2-10" r4-2-10)

(p/calculation "4.2-10" r4-2-10)

(p/prose material 109)

(p/equation material 110)

(p/prose material 111)

(p/equation material 112)

(p/prose material 113)

(p/equation material 114)

(p/prose material 115)

(p/equation material 116)

(p/prose material 117)

(p/prose material 118)

(p/note "4.2")

(p/nav "4.2")
