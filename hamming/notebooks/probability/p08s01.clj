^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.1")

;; # 8.1 一般性说明

(p/overview "8.1")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.1"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-1 (atom (p/initial (m/models "8.1"))))

(p/parameters #'!8-1 "8.1" (m/models "8.1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-1 (p/solve (m/models "8.1") @!8-1))

(p/graph "8.1" r8-1)

(p/calculation "8.1" r8-1)

(p/prose material 1)

(p/note "8.1")

(p/nav "8.1")
