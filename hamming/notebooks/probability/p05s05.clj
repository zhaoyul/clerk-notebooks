^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.5")

;; # 5.5 数的分布

(p/overview "5.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.5"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-5 (atom (p/initial (m/models "5.5"))))

(p/parameters #'!5-5 "5.5" (m/models "5.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-5 (p/solve (m/models "5.5") @!5-5))

(p/graph "5.5" r5-5)

(p/calculation "5.5" r5-5)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-5-1 (atom (p/initial (m/models "5.5-1"))))

(p/parameters #'!5-5-1 "5.5-1" (m/models "5.5-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-5-1 (p/solve (m/models "5.5-1") @!5-5-1))

(p/graph "5.5-1" r5-5-1)

(p/calculation "5.5-1" r5-5-1)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/prose material 21)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-5-2 (atom (p/initial (m/models "5.5-2"))))

(p/parameters #'!5-5-2 "5.5-2" (m/models "5.5-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-5-2 (p/solve (m/models "5.5-2") @!5-5-2))

(p/graph "5.5-2" r5-5-2)

(p/calculation "5.5-2" r5-5-2)

(p/equation material 22)

(p/prose material 23)

(p/equation material 24)

(p/prose material 25)

(p/prose material 26)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-5-3 (atom (p/initial (m/models "5.5-3"))))

(p/parameters #'!5-5-3 "5.5-3" (m/models "5.5-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-5-3 (p/solve (m/models "5.5-3") @!5-5-3))

(p/graph "5.5-3" r5-5-3)

(p/calculation "5.5-3" r5-5-3)

(p/prose material 27)

(p/equation material 28)

(p/prose material 29)

(p/equation material 30)

(p/prose material 31)

(p/prose material 32)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-5-4 (atom (p/initial (m/models "5.5-4"))))

(p/parameters #'!5-5-4 "5.5-4" (m/models "5.5-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-5-4 (p/solve (m/models "5.5-4") @!5-5-4))

(p/graph "5.5-4" r5-5-4)

(p/calculation "5.5-4" r5-5-4)

(p/equation material 33)

(p/prose material 34)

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

(p/note "5.5")

(p/nav "5.5")
