^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.7")

;; # 2.7 生成函数

(p/overview "2.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.7"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-7 (atom (p/initial (m/models "2.7"))))

(p/parameters #'!2-7 "2.7" (m/models "2.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-7 (p/solve (m/models "2.7") @!2-7))

(p/graph "2.7" r2-7)

(p/calculation "2.7" r2-7)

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

(p/prose material 23)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-7-1 (atom (p/initial (m/models "2.7-1"))))

(p/parameters #'!2-7-1 "2.7-1" (m/models "2.7-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-7-1 (p/solve (m/models "2.7-1") @!2-7-1))

(p/graph "2.7-1" r2-7-1)

(p/calculation "2.7-1" r2-7-1)

(p/equation material 24)

(p/equation material 25)

(p/equation material 26)

(p/prose material 27)

(p/equation material 28)

(p/equation material 29)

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

(p/equation material 40)

(p/prose material 41)

(p/equation material 42)

(p/prose material 43)

(p/equation material 44)

(p/prose material 45)

(p/prose material 46)

(p/equation material 47)

(p/prose material 48)

(p/equation material 49)

(p/prose material 50)

(p/equation material 51)

(p/prose material 52)

(p/equation material 53)

(p/prose material 54)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-7-2 (atom (p/initial (m/models "2.7-2"))))

(p/parameters #'!2-7-2 "2.7-2" (m/models "2.7-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-7-2 (p/solve (m/models "2.7-2") @!2-7-2))

(p/graph "2.7-2" r2-7-2)

(p/calculation "2.7-2" r2-7-2)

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

(p/prose material 65)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-7-3 (atom (p/initial (m/models "2.7-3"))))

(p/parameters #'!2-7-3 "2.7-3" (m/models "2.7-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-7-3 (p/solve (m/models "2.7-3") @!2-7-3))

(p/graph "2.7-3" r2-7-3)

(p/calculation "2.7-3" r2-7-3)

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

(p/note "2.7")

(p/nav "2.7")
