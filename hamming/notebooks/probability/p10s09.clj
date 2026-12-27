^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.9")

;; # 10.9 关于大量模拟程序设计的若干说明

(p/overview "10.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.9"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-9 (atom (p/initial (m/models "10.9"))))

(p/parameters #'!10-9 "10.9" (m/models "10.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-9 (p/solve (m/models "10.9") @!10-9))

(p/graph "10.9" r10-9)

(p/calculation "10.9" r10-9)

(p/note "10.9")

(p/nav "10.9")
