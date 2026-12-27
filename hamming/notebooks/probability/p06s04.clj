^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.4")

;; # 6.4 逻辑概率

(p/overview "6.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-4 (atom (p/initial (m/models "6.4"))))

(p/parameters #'!6-4 "6.4" (m/models "6.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-4 (p/solve (m/models "6.4") @!6-4))

(p/graph "6.4" r6-4)

(p/calculation "6.4" r6-4)

(p/prose material 1)

(p/note "6.4")

(p/nav "6.4")
