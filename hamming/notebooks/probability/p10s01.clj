^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.1")

;; # 10.1 引言

(p/overview "10.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-1 (atom (p/initial (m/models "10.1"))))

(p/parameters #'!10-1 "10.1" (m/models "10.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-1 (p/solve (m/models "10.1") @!10-1))

(p/graph "10.1" r10-1)

(p/calculation "10.1" r10-1)

(p/note "10.1")

(p/nav "10.1")
