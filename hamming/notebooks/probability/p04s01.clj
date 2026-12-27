^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.1")

;; # 4.1 引言

(p/overview "4.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-1 (atom (p/initial (m/models "4.1"))))

(p/parameters #'!4-1 "4.1" (m/models "4.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-1 (p/solve (m/models "4.1") @!4-1))

(p/graph "4.1" r4-1)

(p/calculation "4.1" r4-1)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-1-side (atom (p/initial (m/models "4.1-side"))))

(p/parameters #'!4-1-side "4.1-side" (m/models "4.1-side"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-1-side (p/solve (m/models "4.1-side") @!4-1-side))

(p/graph "4.1-side" r4-1-side)

(p/calculation "4.1-side" r4-1-side)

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

(p/equation material 28)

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

(p/prose material 39)

(p/equation material 40)

(p/prose material 41)

(p/equation material 42)

(p/prose material 43)

(p/equation material 44)

(p/prose material 45)

(p/equation material 46)

(p/prose material 47)

(p/prose material 48)

(p/note "4.1")

(p/nav "4.1")
