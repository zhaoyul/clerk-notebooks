^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.9")

;; # 1.9 随机性

(p/overview "1.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.9"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9 (atom (p/initial (m/models "1.9"))))

(p/parameters #'!1-9 "1.9" (m/models "1.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9 (p/solve (m/models "1.9") @!1-9))

(p/graph "1.9" r1-9)

(p/calculation "1.9" r1-9)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9-1 (atom (p/initial (m/models "1.9-1"))))

(p/parameters #'!1-9-1 "1.9-1" (m/models "1.9-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-1 (p/solve (m/models "1.9-1") @!1-9-1))

(p/graph "1.9-1" r1-9-1)

(p/calculation "1.9-1" r1-9-1)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9-2 (atom (p/initial (m/models "1.9-2"))))

(p/parameters #'!1-9-2 "1.9-2" (m/models "1.9-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-2 (p/solve (m/models "1.9-2") @!1-9-2))

(p/graph "1.9-2" r1-9-2)

(p/calculation "1.9-2" r1-9-2)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/prose material 12)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9-3 (atom (p/initial (m/models "1.9-3"))))

(p/parameters #'!1-9-3 "1.9-3" (m/models "1.9-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-3 (p/solve (m/models "1.9-3") @!1-9-3))

(p/graph "1.9-3" r1-9-3)

(p/calculation "1.9-3" r1-9-3)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/prose material 19)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9-4 (atom (p/initial (m/models "1.9-4"))))

(p/parameters #'!1-9-4 "1.9-4" (m/models "1.9-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-4 (p/solve (m/models "1.9-4") @!1-9-4))

(p/graph "1.9-4" r1-9-4)

(p/calculation "1.9-4" r1-9-4)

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
(defonce !1-9-5 (atom (p/initial (m/models "1.9-5"))))

(p/parameters #'!1-9-5 "1.9-5" (m/models "1.9-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-5 (p/solve (m/models "1.9-5") @!1-9-5))

(p/graph "1.9-5" r1-9-5)

(p/calculation "1.9-5" r1-9-5)

(p/prose material 30)

(p/equation material 31)

(p/prose material 32)

(p/prose material 33)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9-6 (atom (p/initial (m/models "1.9-6"))))

(p/parameters #'!1-9-6 "1.9-6" (m/models "1.9-6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-6 (p/solve (m/models "1.9-6") @!1-9-6))

(p/graph "1.9-6" r1-9-6)

(p/calculation "1.9-6" r1-9-6)

(p/prose material 34)

(p/equation material 35)

(p/prose material 36)

(p/equation material 37)

(p/prose material 38)

(p/equation material 39)

(p/prose material 40)

(p/equation material 41)

(p/prose material 42)

(p/prose material 43)

(p/prose material 44)

(p/equation material 45)

(p/prose material 46)

(p/prose material 47)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-9-7 (atom (p/initial (m/models "1.9-7"))))

(p/parameters #'!1-9-7 "1.9-7" (m/models "1.9-7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-7 (p/solve (m/models "1.9-7") @!1-9-7))

(p/graph "1.9-7" r1-9-7)

(p/calculation "1.9-7" r1-9-7)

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
(defonce !1-9-8 (atom (p/initial (m/models "1.9-8"))))

(p/parameters #'!1-9-8 "1.9-8" (m/models "1.9-8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-9-8 (p/solve (m/models "1.9-8") @!1-9-8))

(p/graph "1.9-8" r1-9-8)

(p/calculation "1.9-8" r1-9-8)

(p/prose material 74)

(p/equation material 75)

(p/prose material 76)

(p/equation material 77)

(p/prose material 78)

(p/equation material 79)

(p/prose material 80)

(p/equation material 81)

(p/prose material 82)

(p/prose material 83)

(p/note "1.9")

(p/nav "1.9")
