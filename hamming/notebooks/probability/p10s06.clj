^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.6")

;; # 10.6 思维模拟

(p/overview "10.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.6"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-6 (atom (p/initial (m/models "10.6"))))

(p/parameters #'!10-6 "10.6" (m/models "10.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-6 (p/solve (m/models "10.6") @!10-6))

(p/graph "10.6" r10-6)

(p/calculation "10.6" r10-6)

(p/note "10.6")

(p/nav "10.6")
