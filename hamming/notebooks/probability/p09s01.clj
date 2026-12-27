^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.1")

;; # 9.1 引言

(p/overview "9.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.1"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-1 (atom (p/initial (m/models "9.1"))))

(p/parameters #'!9-1 "9.1" (m/models "9.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-1 (p/solve (m/models "9.1") @!9-1))

(p/graph "9.1" r9-1)

(p/calculation "9.1" r9-1)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/note "9.1")

(p/nav "9.1")
