^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.8")

;; # 4.8 悖论

(p/overview "4.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-8 (atom (p/initial (m/models "4.8"))))

(p/parameters #'!4-8 "4.8" (m/models "4.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-8 (p/solve (m/models "4.8") @!4-8))

(p/graph "4.8" r4-8)

(p/calculation "4.8" r4-8)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-8-1 (atom (p/initial (m/models "4.8-1"))))

(p/parameters #'!4-8-1 "4.8-1" (m/models "4.8-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-8-1 (p/solve (m/models "4.8-1") @!4-8-1))

(p/graph "4.8-1" r4-8-1)

(p/calculation "4.8-1" r4-8-1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-8-2 (atom (p/initial (m/models "4.8-2"))))

(p/parameters #'!4-8-2 "4.8-2" (m/models "4.8-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-8-2 (p/solve (m/models "4.8-2") @!4-8-2))

(p/graph "4.8-2" r4-8-2)

(p/calculation "4.8-2" r4-8-2)

(p/equation material 7)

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

(p/prose material 20)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-8-3 (atom (p/initial (m/models "4.8-3"))))

(p/parameters #'!4-8-3 "4.8-3" (m/models "4.8-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-8-3 (p/solve (m/models "4.8-3") @!4-8-3))

(p/graph "4.8-3" r4-8-3)

(p/calculation "4.8-3" r4-8-3)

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

(p/prose material 34)

(p/note "4.8")

(p/nav "4.8")
