^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p07s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m07 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "7.6")

;; # 7.6 总结

(p/overview "7.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "7.6"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !7-6 (atom (p/initial (m/models "7.6"))))

(p/parameters #'!7-6 "7.6" (m/models "7.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7-6 (p/solve (m/models "7.6") @!7-6))

(p/graph "7.6" r7-6)

(p/calculation "7.6" r7-6)

(p/note "7.6")

(p/nav "7.6")
