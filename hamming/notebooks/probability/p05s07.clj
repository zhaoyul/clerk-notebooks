^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.7")

;; # 5.7 随机时间

(p/overview "5.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-7 (atom (p/initial (m/models "5.7"))))

(p/parameters #'!5-7 "5.7" (m/models "5.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-7 (p/solve (m/models "5.7") @!5-7))

(p/graph "5.7" r5-7)

(p/calculation "5.7" r5-7)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-7-1 (atom (p/initial (m/models "5.7-1"))))

(p/parameters #'!5-7-1 "5.7-1" (m/models "5.7-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-7-1 (p/solve (m/models "5.7-1") @!5-7-1))

(p/graph "5.7-1" r5-7-1)

(p/calculation "5.7-1" r5-7-1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/prose material 13)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-7-2 (atom (p/initial (m/models "5.7-2"))))

(p/parameters #'!5-7-2 "5.7-2" (m/models "5.7-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-7-2 (p/solve (m/models "5.7-2") @!5-7-2))

(p/graph "5.7-2" r5-7-2)

(p/calculation "5.7-2" r5-7-2)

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

(p/prose material 40)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-7-3 (atom (p/initial (m/models "5.7-3"))))

(p/parameters #'!5-7-3 "5.7-3" (m/models "5.7-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-7-3 (p/solve (m/models "5.7-3") @!5-7-3))

(p/graph "5.7-3" r5-7-3)

(p/calculation "5.7-3" r5-7-3)

(p/prose material 41)

(p/note "5.7")

(p/nav "5.7")
