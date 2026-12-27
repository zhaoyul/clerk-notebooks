^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.1")

;; # 5.1 实数系统的一种哲学

(p/overview "5.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.1"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-1 (atom (p/initial (m/models "5.1"))))

(p/parameters #'!5-1 "5.1" (m/models "5.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-1 (p/solve (m/models "5.1") @!5-1))

(p/graph "5.1" r5-1)

(p/calculation "5.1" r5-1)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/note "5.1")

(p/nav "5.1")
