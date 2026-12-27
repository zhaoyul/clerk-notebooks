^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.1")

;; # 2.1 引言

(p/overview "2.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-1 (atom (p/initial (m/models "2.1"))))

(p/parameters #'!2-1 "2.1" (m/models "2.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-1 (p/solve (m/models "2.1") @!2-1))

(p/graph "2.1" r2-1)

(p/calculation "2.1" r2-1)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/note "2.1")

(p/nav "2.1")
