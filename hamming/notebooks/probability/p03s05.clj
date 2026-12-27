^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.5")

;; # 3.5 递归方法

(p/overview "3.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.5"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-5 (atom (p/initial (m/models "3.5"))))

(p/parameters #'!3-5 "3.5" (m/models "3.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-5 (p/solve (m/models "3.5") @!3-5))

(p/graph "3.5" r3-5)

(p/calculation "3.5" r3-5)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-5-1 (atom (p/initial (m/models "3.5-1"))))

(p/parameters #'!3-5-1 "3.5-1" (m/models "3.5-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-5-1 (p/solve (m/models "3.5-1") @!3-5-1))

(p/graph "3.5-1" r3-5-1)

(p/calculation "3.5-1" r3-5-1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-5-2 (atom (p/initial (m/models "3.5-2"))))

(p/parameters #'!3-5-2 "3.5-2" (m/models "3.5-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-5-2 (p/solve (m/models "3.5-2") @!3-5-2))

(p/graph "3.5-2" r3-5-2)

(p/calculation "3.5-2" r3-5-2)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/prose material 13)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-5-3 (atom (p/initial (m/models "3.5-3"))))

(p/parameters #'!3-5-3 "3.5-3" (m/models "3.5-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-5-3 (p/solve (m/models "3.5-3") @!3-5-3))

(p/graph "3.5-3" r3-5-3)

(p/calculation "3.5-3" r3-5-3)

(p/equation material 14)

(p/prose material 15)

(p/equation material 16)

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

(p/prose material 33)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-5-4 (atom (p/initial (m/models "3.5-4"))))

(p/parameters #'!3-5-4 "3.5-4" (m/models "3.5-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-5-4 (p/solve (m/models "3.5-4") @!3-5-4))

(p/graph "3.5-4" r3-5-4)

(p/calculation "3.5-4" r3-5-4)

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

(p/equation material 59)

(p/prose material 60)

(p/equation material 61)

(p/prose material 62)

(p/prose material 63)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-5-5 (atom (p/initial (m/models "3.5-5"))))

(p/parameters #'!3-5-5 "3.5-5" (m/models "3.5-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-5-5 (p/solve (m/models "3.5-5") @!3-5-5))

(p/graph "3.5-5" r3-5-5)

(p/calculation "3.5-5" r3-5-5)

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

(p/equation material 96)

(p/prose material 97)

(p/equation material 98)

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

(p/equation material 109)

(p/prose material 110)

(p/equation material 111)

(p/prose material 112)

(p/equation material 113)

(p/prose material 114)

(p/note "3.5")

(p/nav "3.5")
