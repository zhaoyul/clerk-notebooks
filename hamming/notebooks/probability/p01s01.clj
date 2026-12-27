^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.1")

;; # 1.1 引言

(p/overview "1.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-1 (atom (p/initial (m/models "1.1"))))

(p/parameters #'!1-1 "1.1" (m/models "1.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-1 (p/solve (m/models "1.1") @!1-1))

(p/graph "1.1" r1-1)

(p/calculation "1.1" r1-1)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/note "1.1")

(p/nav "1.1")
