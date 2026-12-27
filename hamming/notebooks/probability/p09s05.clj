^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.5")

;; # 9.5 正态分布的另一种推导

(p/overview "9.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.5"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-5 (atom (p/initial (m/models "9.5"))))

(p/parameters #'!9-5 "9.5" (m/models "9.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-5 (p/solve (m/models "9.5") @!9-5))

(p/graph "9.5" r9-5)

(p/calculation "9.5" r9-5)

(p/prose material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/prose material 11)

(p/note "9.5")

(p/nav "9.5")
