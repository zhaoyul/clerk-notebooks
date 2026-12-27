^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.2")

;; # 5.2 一些最初的例子

(p/overview "5.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.2"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2 (atom (p/initial (m/models "5.2"))))

(p/parameters #'!5-2 "5.2" (m/models "5.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2 (p/solve (m/models "5.2") @!5-2))

(p/graph "5.2" r5-2)

(p/calculation "5.2" r5-2)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2-1 (atom (p/initial (m/models "5.2-1"))))

(p/parameters #'!5-2-1 "5.2-1" (m/models "5.2-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2-1 (p/solve (m/models "5.2-1") @!5-2-1))

(p/graph "5.2-1" r5-2-1)

(p/calculation "5.2-1" r5-2-1)

(p/prose material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2-2 (atom (p/initial (m/models "5.2-2"))))

(p/parameters #'!5-2-2 "5.2-2" (m/models "5.2-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2-2 (p/solve (m/models "5.2-2") @!5-2-2))

(p/graph "5.2-2" r5-2-2)

(p/calculation "5.2-2" r5-2-2)

(p/prose material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

(p/prose material 16)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2-3 (atom (p/initial (m/models "5.2-3"))))

(p/parameters #'!5-2-3 "5.2-3" (m/models "5.2-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2-3 (p/solve (m/models "5.2-3") @!5-2-3))

(p/graph "5.2-3" r5-2-3)

(p/calculation "5.2-3" r5-2-3)

(p/prose material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/equation material 21)

(p/prose material 22)

(p/equation material 23)

(p/prose material 24)

(p/prose material 25)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2-4 (atom (p/initial (m/models "5.2-4"))))

(p/parameters #'!5-2-4 "5.2-4" (m/models "5.2-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2-4 (p/solve (m/models "5.2-4") @!5-2-4))

(p/graph "5.2-4" r5-2-4)

(p/calculation "5.2-4" r5-2-4)

(p/prose material 26)

(p/prose material 27)

(p/equation material 28)

(p/prose material 29)

(p/equation material 30)

(p/prose material 31)

(p/equation material 32)

(p/prose material 33)

(p/equation material 34)

(p/prose material 35)

(p/prose material 36)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2-5 (atom (p/initial (m/models "5.2-5"))))

(p/parameters #'!5-2-5 "5.2-5" (m/models "5.2-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2-5 (p/solve (m/models "5.2-5") @!5-2-5))

(p/graph "5.2-5" r5-2-5)

(p/calculation "5.2-5" r5-2-5)

(p/prose material 37)

(p/equation material 38)

(p/prose material 39)

(p/equation material 40)

(p/prose material 41)

(p/prose material 42)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-2-6 (atom (p/initial (m/models "5.2-6"))))

(p/parameters #'!5-2-6 "5.2-6" (m/models "5.2-6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-2-6 (p/solve (m/models "5.2-6") @!5-2-6))

(p/graph "5.2-6" r5-2-6)

(p/calculation "5.2-6" r5-2-6)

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

(p/equation material 63)

(p/prose material 64)

(p/equation material 65)

(p/prose material 66)

(p/equation material 67)

(p/prose material 68)

(p/equation material 69)

(p/prose material 70)

(p/equation material 71)

(p/note "5.2")

(p/nav "5.2")
