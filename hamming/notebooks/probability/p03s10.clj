^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.10")

;; # 3.10 容斥原理

(p/overview "3.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.10"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-10 (atom (p/initial (m/models "3.10"))))

(p/parameters #'!3-10 "3.10" (m/models "3.10"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-10 (p/solve (m/models "3.10") @!3-10))

(p/graph "3.10" r3-10)

(p/calculation "3.10" r3-10)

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

(p/equation material 19)

(p/prose material 20)

(p/equation material 21)

(p/prose material 22)

(p/prose material 23)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-10-1 (atom (p/initial (m/models "3.10-1"))))

(p/parameters #'!3-10-1 "3.10-1" (m/models "3.10-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-10-1 (p/solve (m/models "3.10-1") @!3-10-1))

(p/graph "3.10-1" r3-10-1)

(p/calculation "3.10-1" r3-10-1)

(p/prose material 24)

(p/equation material 25)

(p/prose material 26)

(p/equation material 27)

(p/prose material 28)

(p/equation material 29)

(p/prose material 30)

(p/equation material 31)

(p/prose material 32)

(p/prose material 33)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-10-2 (atom (p/initial (m/models "3.10-2"))))

(p/parameters #'!3-10-2 "3.10-2" (m/models "3.10-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-10-2 (p/solve (m/models "3.10-2") @!3-10-2))

(p/graph "3.10-2" r3-10-2)

(p/calculation "3.10-2" r3-10-2)

(p/equation material 34)

(p/prose material 35)

(p/prose material 36)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-10-3 (atom (p/initial (m/models "3.10-3"))))

(p/parameters #'!3-10-3 "3.10-3" (m/models "3.10-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-10-3 (p/solve (m/models "3.10-3") @!3-10-3))

(p/graph "3.10-3" r3-10-3)

(p/calculation "3.10-3" r3-10-3)

(p/equation material 37)

(p/prose material 38)

(p/equation material 39)

(p/prose material 40)

(p/prose material 41)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-10-4 (atom (p/initial (m/models "3.10-4"))))

(p/parameters #'!3-10-4 "3.10-4" (m/models "3.10-4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-10-4 (p/solve (m/models "3.10-4") @!3-10-4))

(p/graph "3.10-4" r3-10-4)

(p/calculation "3.10-4" r3-10-4)

(p/prose material 42)

(p/equation material 43)

(p/prose material 44)

(p/equation material 45)

(p/prose material 46)

(p/equation material 47)

(p/prose material 48)

(p/equation material 49)

(p/prose material 50)

(p/note "3.10")

(p/nav "3.10")
