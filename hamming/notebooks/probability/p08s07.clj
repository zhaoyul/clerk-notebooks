^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.7")

;; # 8.7 当均值不存在时

(p/overview "8.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-7 (atom (p/initial (m/models "8.7"))))

(p/parameters #'!8-7 "8.7" (m/models "8.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-7 (p/solve (m/models "8.7") @!8-7))

(p/graph "8.7" r8-7)

(p/calculation "8.7" r8-7)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-7-1 (atom (p/initial (m/models "8.7-1"))))

(p/parameters #'!8-7-1 "8.7-1" (m/models "8.7-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-7-1 (p/solve (m/models "8.7-1") @!8-7-1))

(p/graph "8.7-1" r8-7-1)

(p/calculation "8.7-1" r8-7-1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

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

(p/equation material 20)

(p/prose material 21)

(p/equation material 22)

(p/prose material 23)

(p/equation material 24)

(p/prose material 25)

(p/equation material 26)

(p/prose material 27)

(p/equation material 28)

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

(p/prose material 42)

(p/equation material 43)

(p/prose material 44)

(p/equation material 45)

(p/prose material 46)

(p/prose material 47)

(p/note "8.7")

(p/nav "8.7")
