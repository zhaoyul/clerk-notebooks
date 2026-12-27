^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.3")

;; # 2.3 组合

(p/overview "2.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.3"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-3 (atom (p/initial (m/models "2.3"))))

(p/parameters #'!2-3 "2.3" (m/models "2.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3 (p/solve (m/models "2.3") @!2-3))

(p/graph "2.3" r2-3)

(p/calculation "2.3" r2-3)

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
(defonce !2-3-1 (atom (p/initial (m/models "2.3-1"))))

(p/parameters #'!2-3-1 "2.3-1" (m/models "2.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-1 (p/solve (m/models "2.3-1") @!2-3-1))

(p/graph "2.3-1" r2-3-1)

(p/calculation "2.3-1" r2-3-1)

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
(defonce !2-3-2 (atom (p/initial (m/models "2.3-2"))))

(p/parameters #'!2-3-2 "2.3-2" (m/models "2.3-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-2 (p/solve (m/models "2.3-2") @!2-3-2))

(p/graph "2.3-2" r2-3-2)

(p/calculation "2.3-2" r2-3-2)

(p/prose material 38)

(p/equation material 39)

(p/prose material 40)

(p/equation material 41)

(p/prose material 42)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-3-3 (atom (p/initial (m/models "2.3-3"))))

(p/parameters #'!2-3-3 "2.3-3" (m/models "2.3-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-3 (p/solve (m/models "2.3-3") @!2-3-3))

(p/graph "2.3-3" r2-3-3)

(p/calculation "2.3-3" r2-3-3)

(p/prose material 43)

(p/equation material 44)

(p/prose material 45)

(p/equation material 46)

(p/prose material 47)

(p/prose material 48)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-3-4 (atom (p/initial (m/models "2.3-4"))))

(p/parameters #'!2-3-4 "2.3-4" (m/models "2.3-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-4 (p/solve (m/models "2.3-4") @!2-3-4))

(p/graph "2.3-4" r2-3-4)

(p/calculation "2.3-4" r2-3-4)

(p/equation material 49)

(p/prose material 50)

(p/equation material 51)

(p/prose material 52)

(p/equation material 53)

(p/prose material 54)

(p/prose material 55)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-3-5 (atom (p/initial (m/models "2.3-5"))))

(p/parameters #'!2-3-5 "2.3-5" (m/models "2.3-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-5 (p/solve (m/models "2.3-5") @!2-3-5))

(p/graph "2.3-5" r2-3-5)

(p/calculation "2.3-5" r2-3-5)

(p/prose material 56)

(p/equation material 57)

(p/prose material 58)

(p/equation material 59)

(p/prose material 60)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-3-6 (atom (p/initial (m/models "2.3-6"))))

(p/parameters #'!2-3-6 "2.3-6" (m/models "2.3-6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-6 (p/solve (m/models "2.3-6") @!2-3-6))

(p/graph "2.3-6" r2-3-6)

(p/calculation "2.3-6" r2-3-6)

(p/prose material 61)

(p/equation material 62)

(p/prose material 63)

(p/prose material 64)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-3-7 (atom (p/initial (m/models "2.3-7"))))

(p/parameters #'!2-3-7 "2.3-7" (m/models "2.3-7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-3-7 (p/solve (m/models "2.3-7") @!2-3-7))

(p/graph "2.3-7" r2-3-7)

(p/calculation "2.3-7" r2-3-7)

(p/equation material 65)

(p/prose material 66)

(p/prose material 67)

(p/equation material 68)

(p/prose material 69)

(p/equation material 70)

(p/prose material 71)

(p/note "2.3")

(p/nav "2.3")
