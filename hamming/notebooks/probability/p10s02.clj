^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.2")

;; # 10.2 用于检查的模拟

(p/overview "10.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.2"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-2 (atom (p/initial (m/models "10.2"))))

(p/parameters #'!10-2 "10.2" (m/models "10.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-2 (p/solve (m/models "10.2") @!10-2))

(p/graph "10.2" r10-2)

(p/calculation "10.2" r10-2)

(p/note "10.2")

(p/nav "10.2")
