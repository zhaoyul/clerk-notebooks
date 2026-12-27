^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.7")

;; # 10.7 Monte Carlo 方法

(p/overview "10.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-7 (atom (p/initial (m/models "10.7"))))

(p/parameters #'!10-7 "10.7" (m/models "10.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-7 (p/solve (m/models "10.7") @!10-7))

(p/graph "10.7" r10-7)

(p/calculation "10.7" r10-7)

(p/note "10.7")

(p/nav "10.7")
