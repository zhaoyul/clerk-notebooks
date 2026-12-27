^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.5")

;; # 10.5 使用一些建模

(p/overview "10.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.5"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-5 (atom (p/initial (m/models "10.5"))))

(p/parameters #'!10-5 "10.5" (m/models "10.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-5 (p/solve (m/models "10.5") @!10-5))

(p/graph "10.5" r10-5)

(p/calculation "10.5" r10-5)

(p/prose material 1)

(p/note "10.5")

(p/nav "10.5")
