^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.6")

;; # 3.6 随机变量方法

(p/overview "3.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.6"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-6 (atom (p/initial (m/models "3.6"))))

(p/parameters #'!3-6 "3.6" (m/models "3.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-6 (p/solve (m/models "3.6") @!3-6))

(p/graph "3.6" r3-6)

(p/calculation "3.6" r3-6)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-6-1 (atom (p/initial (m/models "3.6-1"))))

(p/parameters #'!3-6-1 "3.6-1" (m/models "3.6-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-6-1 (p/solve (m/models "3.6-1") @!3-6-1))

(p/graph "3.6-1" r3-6-1)

(p/calculation "3.6-1" r3-6-1)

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

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/prose material 19)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-6-2 (atom (p/initial (m/models "3.6-2"))))

(p/parameters #'!3-6-2 "3.6-2" (m/models "3.6-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-6-2 (p/solve (m/models "3.6-2") @!3-6-2))

(p/graph "3.6-2" r3-6-2)

(p/calculation "3.6-2" r3-6-2)

(p/prose material 20)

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

(p/prose material 31)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-6-3 (atom (p/initial (m/models "3.6-3"))))

(p/parameters #'!3-6-3 "3.6-3" (m/models "3.6-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-6-3 (p/solve (m/models "3.6-3") @!3-6-3))

(p/graph "3.6-3" r3-6-3)

(p/calculation "3.6-3" r3-6-3)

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

(p/prose material 45)

(p/note "3.6")

(p/nav "3.6")
