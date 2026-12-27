^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.6")

;; # 6.6 自然变量

(p/overview "6.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.6"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-6 (atom (p/initial (m/models "6.6"))))

(p/parameters #'!6-6 "6.6" (m/models "6.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-6 (p/solve (m/models "6.6") @!6-6))

(p/graph "6.6" r6-6)

(p/calculation "6.6" r6-6)

(p/equation material 1)

(p/prose material 2)

(p/note "6.6")

(p/nav "6.6")
