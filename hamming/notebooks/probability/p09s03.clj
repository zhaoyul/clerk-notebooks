^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.3")



(p/overview "9.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.3"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-3 (atom (p/initial (m/models "9.3"))))

(p/parameters #'!9-3 "9.3" (m/models "9.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-3 (p/solve (m/models "9.3") @!9-3))

(p/graph "9.3" r9-3)

(p/calculation "9.3" r9-3)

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

(p/prose material 31)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-3-1 (atom (p/initial (m/models "9.3-1"))))

(p/parameters #'!9-3-1 "9.3-1" (m/models "9.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-3-1 (p/solve (m/models "9.3-1") @!9-3-1))

(p/graph "9.3-1" r9-3-1)

(p/calculation "9.3-1" r9-3-1)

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

(p/equation material 48)

(p/prose material 49)

(p/equation material 50)

(p/prose material 51)

(p/equation material 52)

(p/prose material 53)

(p/prose material 54)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-3-2 (atom (p/initial (m/models "9.3-2"))))

(p/parameters #'!9-3-2 "9.3-2" (m/models "9.3-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-3-2 (p/solve (m/models "9.3-2") @!9-3-2))

(p/graph "9.3-2" r9-3-2)

(p/calculation "9.3-2" r9-3-2)

(p/equation material 55)

(p/prose material 56)

(p/equation material 57)

(p/prose material 58)

(p/equation material 59)

(p/prose material 60)

(p/prose material 61)

(p/note "9.3")

(p/nav "9.3")
