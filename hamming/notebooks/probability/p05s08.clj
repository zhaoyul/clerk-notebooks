^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.8")

;; # 5.8 死时间

(p/overview "5.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-8 (atom (p/initial (m/models "5.8"))))

(p/parameters #'!5-8 "5.8" (m/models "5.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-8 (p/solve (m/models "5.8") @!5-8))

(p/graph "5.8" r5-8)

(p/calculation "5.8" r5-8)

(p/note "5.8")

(p/nav "5.8")
