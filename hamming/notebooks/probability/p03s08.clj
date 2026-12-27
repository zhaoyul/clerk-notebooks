^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.8")

;; # 3.8 Bernoulli 评价

(p/overview "3.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-8 (atom (p/initial (m/models "3.8"))))

(p/parameters #'!3-8 "3.8" (m/models "3.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-8 (p/solve (m/models "3.8") @!3-8))

(p/graph "3.8" r3-8)

(p/calculation "3.8" r3-8)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-8-side (atom (p/initial (m/models "3.8-side"))))

(p/parameters #'!3-8-side "3.8-side" (m/models "3.8-side"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-8-side (p/solve (m/models "3.8-side") @!3-8-side))

(p/graph "3.8-side" r3-8-side)

(p/calculation "3.8-side" r3-8-side)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/prose material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-8-1 (atom (p/initial (m/models "3.8-1"))))

(p/parameters #'!3-8-1 "3.8-1" (m/models "3.8-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-8-1 (p/solve (m/models "3.8-1") @!3-8-1))

(p/graph "3.8-1" r3-8-1)

(p/calculation "3.8-1" r3-8-1)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/prose material 17)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-8-2 (atom (p/initial (m/models "3.8-2"))))

(p/parameters #'!3-8-2 "3.8-2" (m/models "3.8-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-8-2 (p/solve (m/models "3.8-2") @!3-8-2))

(p/graph "3.8-2" r3-8-2)

(p/calculation "3.8-2" r3-8-2)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/prose material 21)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-8-3 (atom (p/initial (m/models "3.8-3"))))

(p/parameters #'!3-8-3 "3.8-3" (m/models "3.8-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-8-3 (p/solve (m/models "3.8-3") @!3-8-3))

(p/graph "3.8-3" r3-8-3)

(p/calculation "3.8-3" r3-8-3)

(p/equation material 22)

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

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-8-4 (atom (p/initial (m/models "3.8-4"))))

(p/parameters #'!3-8-4 "3.8-4" (m/models "3.8-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-8-4 (p/solve (m/models "3.8-4") @!3-8-4))

(p/graph "3.8-4" r3-8-4)

(p/calculation "3.8-4" r3-8-4)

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

(p/note "3.8")

(p/nav "3.8")
