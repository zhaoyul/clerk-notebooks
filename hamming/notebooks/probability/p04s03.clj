^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.3")

;; # 4.3 应采取的策略

(p/overview "4.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-3 (atom (p/initial (m/models "4.3"))))

(p/parameters #'!4-3 "4.3" (m/models "4.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-3 (p/solve (m/models "4.3") @!4-3))

(p/graph "4.3" r4-3)

(p/calculation "4.3" r4-3)

(p/note "4.3")

(p/nav "4.3")
