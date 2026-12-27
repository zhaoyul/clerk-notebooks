^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.2")

;; # 6.2 实验结果

(p/overview "6.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.2"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-2 (atom (p/initial (m/models "6.2"))))

(p/parameters #'!6-2 "6.2" (m/models "6.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-2 (p/solve (m/models "6.2") @!6-2))

(p/graph "6.2" r6-2)

(p/calculation "6.2" r6-2)

(p/prose material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/note "6.2")

(p/nav "6.2")
