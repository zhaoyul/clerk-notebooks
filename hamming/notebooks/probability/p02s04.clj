^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.4")

;; # 2.4 二项分布: Bernoulli 试验

(p/overview "2.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.4"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4 (atom (p/initial (m/models "2.4"))))

(p/parameters #'!2-4 "2.4" (m/models "2.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4 (p/solve (m/models "2.4") @!2-4))

(p/graph "2.4" r2-4)

(p/calculation "2.4" r2-4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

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

(p/prose material 27)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4-1 (atom (p/initial (m/models "2.4-1"))))

(p/parameters #'!2-4-1 "2.4-1" (m/models "2.4-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4-1 (p/solve (m/models "2.4-1") @!2-4-1))

(p/graph "2.4-1" r2-4-1)

(p/calculation "2.4-1" r2-4-1)

(p/prose material 28)

(p/equation material 29)

(p/prose material 30)

(p/equation material 31)

(p/prose material 32)

(p/equation material 33)

(p/prose material 34)

(p/equation material 35)

(p/prose material 36)

(p/prose material 37)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4-2 (atom (p/initial (m/models "2.4-2"))))

(p/parameters #'!2-4-2 "2.4-2" (m/models "2.4-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4-2 (p/solve (m/models "2.4-2") @!2-4-2))

(p/graph "2.4-2" r2-4-2)

(p/calculation "2.4-2" r2-4-2)

(p/prose material 38)

(p/equation material 39)

(p/prose material 40)

(p/equation material 41)

(p/prose material 42)

(p/equation material 43)

(p/prose material 44)

(p/equation material 45)

(p/prose material 46)

(p/prose material 47)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4-3 (atom (p/initial (m/models "2.4-3"))))

(p/parameters #'!2-4-3 "2.4-3" (m/models "2.4-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4-3 (p/solve (m/models "2.4-3") @!2-4-3))

(p/graph "2.4-3" r2-4-3)

(p/calculation "2.4-3" r2-4-3)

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

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4-4 (atom (p/initial (m/models "2.4-4"))))

(p/parameters #'!2-4-4 "2.4-4" (m/models "2.4-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4-4 (p/solve (m/models "2.4-4") @!2-4-4))

(p/graph "2.4-4" r2-4-4)

(p/calculation "2.4-4" r2-4-4)

(p/prose material 60)

(p/equation material 61)

(p/prose material 62)

(p/equation material 63)

(p/prose material 64)

(p/equation material 65)

(p/prose material 66)

(p/equation material 67)

(p/prose material 68)

(p/equation material 69)

(p/prose material 70)

(p/equation material 71)

(p/prose material 72)

(p/prose material 73)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4-5 (atom (p/initial (m/models "2.4-5"))))

(p/parameters #'!2-4-5 "2.4-5" (m/models "2.4-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4-5 (p/solve (m/models "2.4-5") @!2-4-5))

(p/graph "2.4-5" r2-4-5)

(p/calculation "2.4-5" r2-4-5)

(p/equation material 74)

(p/prose material 75)

(p/equation material 76)

(p/prose material 77)

(p/prose material 78)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-4-6 (atom (p/initial (m/models "2.4-6"))))

(p/parameters #'!2-4-6 "2.4-6" (m/models "2.4-6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-4-6 (p/solve (m/models "2.4-6") @!2-4-6))

(p/graph "2.4-6" r2-4-6)

(p/calculation "2.4-6" r2-4-6)

(p/prose material 79)

(p/equation material 80)

(p/prose material 81)

(p/equation material 82)

(p/prose material 83)

(p/note "2.4")

(p/nav "2.4")
