^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.2")

;; # 8.2 回顾

(p/overview "8.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.2"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-2 (atom (p/initial (m/models "8.2"))))

(p/parameters #'!8-2 "8.2" (m/models "8.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-2 (p/solve (m/models "8.2") @!8-2))

(p/graph "8.2" r8-2)

(p/calculation "8.2" r8-2)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/note "8.2")

(p/nav "8.2")
