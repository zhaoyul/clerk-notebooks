^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.3")

;; # 6.3 数学概率

(p/overview "6.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.3"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-3 (atom (p/initial (m/models "6.3"))))

(p/parameters #'!6-3 "6.3" (m/models "6.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-3 (p/solve (m/models "6.3") @!6-3))

(p/graph "6.3" r6-3)

(p/calculation "6.3" r6-3)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

(p/equation material 16)

(p/prose material 17)

(p/prose material 18)

(p/note "6.3")

(p/nav "6.3")
