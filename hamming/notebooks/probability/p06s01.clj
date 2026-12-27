^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.1")

;; # 6.1 机械概率

(p/overview "6.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-1 (atom (p/initial (m/models "6.1"))))

(p/parameters #'!6-1 "6.1" (m/models "6.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-1 (p/solve (m/models "6.1") @!6-1))

(p/graph "6.1" r6-1)

(p/calculation "6.1" r6-1)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/note "6.1")

(p/nav "6.1")
