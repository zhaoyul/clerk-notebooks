^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.3")

;; # 5.3 一些悖论

(p/overview "5.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-3 (atom (p/initial (m/models "5.3"))))

(p/parameters #'!5-3 "5.3" (m/models "5.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-3 (p/solve (m/models "5.3") @!5-3))

(p/graph "5.3" r5-3)

(p/calculation "5.3" r5-3)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-3-1 (atom (p/initial (m/models "5.3-1"))))

(p/parameters #'!5-3-1 "5.3-1" (m/models "5.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-3-1 (p/solve (m/models "5.3-1") @!5-3-1))

(p/graph "5.3-1" r5-3-1)

(p/calculation "5.3-1" r5-3-1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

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

(p/prose material 17)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-3-2 (atom (p/initial (m/models "5.3-2"))))

(p/parameters #'!5-3-2 "5.3-2" (m/models "5.3-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-3-2 (p/solve (m/models "5.3-2") @!5-3-2))

(p/graph "5.3-2" r5-3-2)

(p/calculation "5.3-2" r5-3-2)

(p/prose material 18)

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

(p/prose material 43)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-3-3 (atom (p/initial (m/models "5.3-3"))))

(p/parameters #'!5-3-3 "5.3-3" (m/models "5.3-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-3-3 (p/solve (m/models "5.3-3") @!5-3-3))

(p/graph "5.3-3" r5-3-3)

(p/calculation "5.3-3" r5-3-3)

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

(p/note "5.3")

(p/nav "5.3")
