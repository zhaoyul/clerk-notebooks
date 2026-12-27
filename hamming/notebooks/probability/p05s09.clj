^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p05s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m05 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "5.9")

;; # 5.9 时间中的 Poisson 分布

(p/overview "5.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "5.9"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-9 (atom (p/initial (m/models "5.9"))))

(p/parameters #'!5-9 "5.9" (m/models "5.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-9 (p/solve (m/models "5.9") @!5-9))

(p/graph "5.9" r5-9)

(p/calculation "5.9" r5-9)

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

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !5-9-1 (atom (p/initial (m/models "5.9-1"))))

(p/parameters #'!5-9-1 "5.9-1" (m/models "5.9-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5-9-1 (p/solve (m/models "5.9-1") @!5-9-1))

(p/graph "5.9-1" r5-9-1)

(p/calculation "5.9-1" r5-9-1)

(p/prose material 19)

(p/equation material 20)

(p/prose material 21)

(p/equation material 22)

(p/prose material 23)

(p/equation material 24)

(p/prose material 25)

(p/equation material 26)

(p/prose material 27)

(p/equation material 28)

(p/prose material 29)

(p/equation material 30)

(p/prose material 31)

(p/equation material 32)

(p/prose material 33)

(p/equation material 34)

(p/prose material 35)

(p/equation material 36)

(p/prose material 37)

(p/prose material 38)

(p/note "5.9")

(p/nav "5.9")
