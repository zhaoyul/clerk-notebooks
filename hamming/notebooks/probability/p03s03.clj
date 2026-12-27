^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.3")

;; # 3.3 枚举

(p/overview "3.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-3 (atom (p/initial (m/models "3.3"))))

(p/parameters #'!3-3 "3.3" (m/models "3.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-3 (p/solve (m/models "3.3") @!3-3))

(p/graph "3.3" r3-3)

(p/calculation "3.3" r3-3)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-3-1 (atom (p/initial (m/models "3.3-1"))))

(p/parameters #'!3-3-1 "3.3-1" (m/models "3.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-3-1 (p/solve (m/models "3.3-1") @!3-3-1))

(p/graph "3.3-1" r3-3-1)

(p/calculation "3.3-1" r3-3-1)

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

(p/equation material 19)

(p/prose material 20)

(p/equation material 21)

(p/prose material 22)

(p/prose material 23)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-3-2 (atom (p/initial (m/models "3.3-2"))))

(p/parameters #'!3-3-2 "3.3-2" (m/models "3.3-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-3-2 (p/solve (m/models "3.3-2") @!3-3-2))

(p/graph "3.3-2" r3-3-2)

(p/calculation "3.3-2" r3-3-2)

(p/prose material 24)

(p/equation material 25)

(p/prose material 26)

(p/equation material 27)

(p/prose material 28)

(p/prose material 29)

(p/note "3.3")

(p/nav "3.3")
