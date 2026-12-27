^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.6")

;; # 2.6 方差

(p/overview "2.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.6"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-6 (atom (p/initial (m/models "2.6"))))

(p/parameters #'!2-6 "2.6" (m/models "2.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-6 (p/solve (m/models "2.6") @!2-6))

(p/graph "2.6" r2-6)

(p/calculation "2.6" r2-6)

(p/prose material 4)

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

(p/prose material 53)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-6-1 (atom (p/initial (m/models "2.6-1"))))

(p/parameters #'!2-6-1 "2.6-1" (m/models "2.6-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-6-1 (p/solve (m/models "2.6-1") @!2-6-1))

(p/graph "2.6-1" r2-6-1)

(p/calculation "2.6-1" r2-6-1)

(p/equation material 54)

(p/prose material 55)

(p/equation material 56)

(p/prose material 57)

(p/equation material 58)

(p/prose material 59)

(p/equation material 60)

(p/prose material 61)

(p/equation material 62)

(p/prose material 63)

(p/prose material 64)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-6-2 (atom (p/initial (m/models "2.6-2"))))

(p/parameters #'!2-6-2 "2.6-2" (m/models "2.6-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-6-2 (p/solve (m/models "2.6-2") @!2-6-2))

(p/graph "2.6-2" r2-6-2)

(p/calculation "2.6-2" r2-6-2)

(p/equation material 65)

(p/prose material 66)

(p/equation material 67)

(p/prose material 68)

(p/equation material 69)

(p/prose material 70)

(p/equation material 71)

(p/prose material 72)

(p/equation material 73)

(p/prose material 74)

(p/prose material 75)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-6-3 (atom (p/initial (m/models "2.6-3"))))

(p/parameters #'!2-6-3 "2.6-3" (m/models "2.6-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-6-3 (p/solve (m/models "2.6-3") @!2-6-3))

(p/graph "2.6-3" r2-6-3)

(p/calculation "2.6-3" r2-6-3)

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

(p/note "2.6")

(p/nav "2.6")
