^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.5")

;; # 6.5 稳健性

(p/overview "6.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.5"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-5 (atom (p/initial (m/models "6.5"))))

(p/parameters #'!6-5 "6.5" (m/models "6.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-5 (p/solve (m/models "6.5") @!6-5))

(p/graph "6.5" r6-5)

(p/calculation "6.5" r6-5)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/note "6.5")

(p/nav "6.5")
