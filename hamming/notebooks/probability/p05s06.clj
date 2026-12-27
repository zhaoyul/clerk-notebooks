^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.6")

;; # 5.6 向倒数分布的收敛

(p/overview "5.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.6"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-6 (atom (p/initial (m/models "5.6"))))

(p/parameters #'!5-6 "5.6" (m/models "5.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-6 (p/solve (m/models "5.6") @!5-6))

(p/graph "5.6" r5-6)

(p/calculation "5.6" r5-6)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-6-1 (atom (p/initial (m/models "5.6-1"))))

(p/parameters #'!5-6-1 "5.6-1" (m/models "5.6-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-6-1 (p/solve (m/models "5.6-1") @!5-6-1))

(p/graph "5.6-1" r5-6-1)

(p/calculation "5.6-1" r5-6-1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-6-2 (atom (p/initial (m/models "5.6-2"))))

(p/parameters #'!5-6-2 "5.6-2" (m/models "5.6-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-6-2 (p/solve (m/models "5.6-2") @!5-6-2))

(p/graph "5.6-2" r5-6-2)

(p/calculation "5.6-2" r5-6-2)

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

(p/equation material 23)

(p/prose material 24)

(p/prose material 25)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-6-3 (atom (p/initial (m/models "5.6-3"))))

(p/parameters #'!5-6-3 "5.6-3" (m/models "5.6-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-6-3 (p/solve (m/models "5.6-3") @!5-6-3))

(p/graph "5.6-3" r5-6-3)

(p/calculation "5.6-3" r5-6-3)

(p/equation material 26)

(p/prose material 27)

(p/equation material 28)

(p/prose material 29)

(p/prose material 30)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-6-4 (atom (p/initial (m/models "5.6-4"))))

(p/parameters #'!5-6-4 "5.6-4" (m/models "5.6-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-6-4 (p/solve (m/models "5.6-4") @!5-6-4))

(p/graph "5.6-4" r5-6-4)

(p/calculation "5.6-4" r5-6-4)

(p/prose material 31)

(p/prose material 32)

(p/note "5.6")

(p/nav "5.6")
