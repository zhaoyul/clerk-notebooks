^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.5")

;; # 4.5 状态图的生成函数

(p/overview "4.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.5"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-5 (atom (p/initial (m/models "4.5"))))

(p/parameters #'!4-5 "4.5" (m/models "4.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-5 (p/solve (m/models "4.5") @!4-5))

(p/graph "4.5" r4-5)

(p/calculation "4.5" r4-5)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-5-1 (atom (p/initial (m/models "4.5-1"))))

(p/parameters #'!4-5-1 "4.5-1" (m/models "4.5-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-5-1 (p/solve (m/models "4.5-1") @!4-5-1))

(p/graph "4.5-1" r4-5-1)

(p/calculation "4.5-1" r4-5-1)

(p/equation material 7)

(p/equation material 8)

(p/equation material 9)

(p/equation material 10)

(p/equation material 11)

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

(p/equation material 23)

(p/prose material 24)

(p/equation material 25)

(p/prose material 26)

(p/prose material 27)

(p/equation material 28)

(p/prose material 29)

(p/equation material 30)

(p/prose material 31)

(p/equation material 32)

(p/prose material 33)

(p/equation material 34)

(p/prose material 35)

(p/prose material 36)

(p/note "4.5")

(p/nav "4.5")
