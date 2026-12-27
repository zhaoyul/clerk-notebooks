^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p07s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m07 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "7.4")

;; # 7.4 一些简单应用

(p/overview "7.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "7.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-4 (atom (p/initial (m/models "7.4"))))

(p/parameters #'!7-4 "7.4" (m/models "7.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-4 (p/solve (m/models "7.4") @!7-4))

(p/graph "7.4" r7-4)

(p/calculation "7.4" r7-4)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-4-1 (atom (p/initial (m/models "7.4-1"))))

(p/parameters #'!7-4-1 "7.4-1" (m/models "7.4-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-4-1 (p/solve (m/models "7.4-1") @!7-4-1))

(p/graph "7.4-1" r7-4-1)

(p/calculation "7.4-1" r7-4-1)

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

(p/prose material 12)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-4-2 (atom (p/initial (m/models "7.4-2"))))

(p/parameters #'!7-4-2 "7.4-2" (m/models "7.4-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-4-2 (p/solve (m/models "7.4-2") @!7-4-2))

(p/graph "7.4-2" r7-4-2)

(p/calculation "7.4-2" r7-4-2)

(p/equation material 13)

(p/prose material 14)

(p/prose material 15)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-4-3 (atom (p/initial (m/models "7.4-3"))))

(p/parameters #'!7-4-3 "7.4-3" (m/models "7.4-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-4-3 (p/solve (m/models "7.4-3") @!7-4-3))

(p/graph "7.4-3" r7-4-3)

(p/calculation "7.4-3" r7-4-3)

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

(p/equation material 28)

(p/prose material 29)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-4-4 (atom (p/initial (m/models "7.4-4"))))

(p/parameters #'!7-4-4 "7.4-4" (m/models "7.4-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-4-4 (p/solve (m/models "7.4-4") @!7-4-4))

(p/graph "7.4-4" r7-4-4)

(p/calculation "7.4-4" r7-4-4)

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

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-4-5 (atom (p/initial (m/models "7.4-5"))))

(p/parameters #'!7-4-5 "7.4-5" (m/models "7.4-5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-4-5 (p/solve (m/models "7.4-5") @!7-4-5))

(p/graph "7.4-5" r7-4-5)

(p/calculation "7.4-5" r7-4-5)

(p/equation material 44)

(p/prose material 45)

(p/equation material 46)

(p/prose material 47)

(p/prose material 48)

(p/note "7.4")

(p/nav "7.4")
