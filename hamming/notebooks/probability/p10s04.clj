^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.4")

;; # 10.4 直接模拟

(p/overview "10.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-4 (atom (p/initial (m/models "10.4"))))

(p/parameters #'!10-4 "10.4" (m/models "10.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-4 (p/solve (m/models "10.4") @!10-4))

(p/graph "10.4" r10-4)

(p/calculation "10.4" r10-4)

(p/prose material 1)

(p/prose material 2)

(p/note "10.4")

(p/nav "10.4")
