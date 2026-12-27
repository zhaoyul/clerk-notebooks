^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.11")

;; # 5.11 生灭系统

(p/overview "5.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.11"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-11 (atom (p/initial (m/models "5.11"))))

(p/parameters #'!5-11 "5.11" (m/models "5.11"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-11 (p/solve (m/models "5.11") @!5-11))

(p/graph "5.11" r5-11)

(p/calculation "5.11" r5-11)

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

(p/prose material 15)

(p/equation material 16)

(p/note "5.11")

(p/nav "5.11")
