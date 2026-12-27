^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s12
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.12")

;; # 5.12 总结

(p/overview "5.12")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.12"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-12 (atom (p/initial (m/models "5.12"))))

(p/parameters #'!5-12 "5.12" (m/models "5.12"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-12 (p/solve (m/models "5.12") @!5-12))

(p/graph "5.12" r5-12)

(p/calculation "5.12" r5-12)

(p/note "5.12")

(p/nav "5.12")
