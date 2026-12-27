^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.5")

;; # 2.5 随机变量, 均值与期望值

(p/overview "2.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.5"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-5 (atom (p/initial (m/models "2.5"))))

(p/parameters #'!2-5 "2.5" (m/models "2.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-5 (p/solve (m/models "2.5") @!2-5))

(p/graph "2.5" r2-5)

(p/calculation "2.5" r2-5)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/prose material 12)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-5-1 (atom (p/initial (m/models "2.5-1"))))

(p/parameters #'!2-5-1 "2.5-1" (m/models "2.5-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-5-1 (p/solve (m/models "2.5-1") @!2-5-1))

(p/graph "2.5-1" r2-5-1)

(p/calculation "2.5-1" r2-5-1)

(p/equation material 13)

(p/prose material 14)

(p/prose material 15)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-5-2 (atom (p/initial (m/models "2.5-2"))))

(p/parameters #'!2-5-2 "2.5-2" (m/models "2.5-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-5-2 (p/solve (m/models "2.5-2") @!2-5-2))

(p/graph "2.5-2" r2-5-2)

(p/calculation "2.5-2" r2-5-2)

(p/equation material 16)

(p/prose material 17)

(p/equation material 18)

(p/prose material 19)

(p/prose material 20)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-5-3 (atom (p/initial (m/models "2.5-3"))))

(p/parameters #'!2-5-3 "2.5-3" (m/models "2.5-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-5-3 (p/solve (m/models "2.5-3") @!2-5-3))

(p/graph "2.5-3" r2-5-3)

(p/calculation "2.5-3" r2-5-3)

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

(p/prose material 51)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-5-4 (atom (p/initial (m/models "2.5-4"))))

(p/parameters #'!2-5-4 "2.5-4" (m/models "2.5-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-5-4 (p/solve (m/models "2.5-4") @!2-5-4))

(p/graph "2.5-4" r2-5-4)

(p/calculation "2.5-4" r2-5-4)

(p/equation material 52)

(p/prose material 53)

(p/equation material 54)

(p/prose material 55)

(p/prose material 56)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-5-side (atom (p/initial (m/models "2.5-side"))))

(p/parameters #'!2-5-side "2.5-side" (m/models "2.5-side"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-5-side (p/solve (m/models "2.5-side") @!2-5-side))

(p/graph "2.5-side" r2-5-side)

(p/calculation "2.5-side" r2-5-side)

(p/equation material 57)

(p/equation material 58)

(p/prose material 59)

(p/equation material 60)

(p/prose material 61)

(p/equation material 62)

(p/prose material 63)

(p/note "2.5")

(p/nav "2.5")
