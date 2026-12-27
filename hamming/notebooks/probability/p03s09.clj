^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.9")

;; # 3.9 稳健性

(p/overview "3.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.9"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-9 (atom (p/initial (m/models "3.9"))))

(p/parameters #'!3-9 "3.9" (m/models "3.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-9 (p/solve (m/models "3.9") @!3-9))

(p/graph "3.9" r3-9)

(p/calculation "3.9" r3-9)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-9-1 (atom (p/initial (m/models "3.9-1"))))

(p/parameters #'!3-9-1 "3.9-1" (m/models "3.9-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-9-1 (p/solve (m/models "3.9-1") @!3-9-1))

(p/graph "3.9-1" r3-9-1)

(p/calculation "3.9-1" r3-9-1)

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

(p/prose material 28)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-9-2 (atom (p/initial (m/models "3.9-2"))))

(p/parameters #'!3-9-2 "3.9-2" (m/models "3.9-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-9-2 (p/solve (m/models "3.9-2") @!3-9-2))

(p/graph "3.9-2" r3-9-2)

(p/calculation "3.9-2" r3-9-2)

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

(p/equation material 39)

(p/equation material 40)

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

(p/equation material 52)

(p/prose material 53)

(p/prose material 54)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-9-3 (atom (p/initial (m/models "3.9-3"))))

(p/parameters #'!3-9-3 "3.9-3" (m/models "3.9-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-9-3 (p/solve (m/models "3.9-3") @!3-9-3))

(p/graph "3.9-3" r3-9-3)

(p/calculation "3.9-3" r3-9-3)

(p/prose material 55)

(p/equation material 56)

(p/prose material 57)

(p/equation material 58)

(p/prose material 59)

(p/equation material 60)

(p/prose material 61)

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

(p/equation material 78)

(p/prose material 79)

(p/equation material 80)

(p/prose material 81)

(p/prose material 82)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-9-4 (atom (p/initial (m/models "3.9-4"))))

(p/parameters #'!3-9-4 "3.9-4" (m/models "3.9-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-9-4 (p/solve (m/models "3.9-4") @!3-9-4))

(p/graph "3.9-4" r3-9-4)

(p/calculation "3.9-4" r3-9-4)

(p/prose material 83)

(p/note "3.9")

(p/nav "3.9")
