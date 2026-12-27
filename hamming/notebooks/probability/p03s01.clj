^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.1")

;; # 3.1 五种方法

(p/overview "3.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-1 (atom (p/initial (m/models "3.1"))))

(p/parameters #'!3-1 "3.1" (m/models "3.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-1 (p/solve (m/models "3.1") @!3-1))

(p/graph "3.1" r3-1)

(p/calculation "3.1" r3-1)

(p/prose material 1)

(p/equation material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-1-1 (atom (p/initial (m/models "3.1-1"))))

(p/parameters #'!3-1-1 "3.1-1" (m/models "3.1-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-1-1 (p/solve (m/models "3.1-1") @!3-1-1))

(p/graph "3.1-1" r3-1-1)

(p/calculation "3.1-1" r3-1-1)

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

(p/equation material 19)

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

(p/equation material 42)

(p/equation material 43)

(p/prose material 44)

(p/equation material 45)

(p/prose material 46)

(p/note "3.1")

(p/nav "3.1")
