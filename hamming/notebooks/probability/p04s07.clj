^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.7")

;; # 4.7 检查解

(p/overview "4.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-7 (atom (p/initial (m/models "4.7"))))

(p/parameters #'!4-7 "4.7" (m/models "4.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-7 (p/solve (m/models "4.7") @!4-7))

(p/graph "4.7" r4-7)

(p/calculation "4.7" r4-7)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-7-1 (atom (p/initial (m/models "4.7-1"))))

(p/parameters #'!4-7-1 "4.7-1" (m/models "4.7-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-7-1 (p/solve (m/models "4.7-1") @!4-7-1))

(p/graph "4.7-1" r4-7-1)

(p/calculation "4.7-1" r4-7-1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/equation material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/equation material 20)

(p/prose material 21)

(p/prose material 22)

(p/note "4.7")

(p/nav "4.7")
