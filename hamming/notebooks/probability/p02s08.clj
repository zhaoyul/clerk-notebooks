^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.8")

;; # 2.8 弱大数定律

(p/overview "2.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.8"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-8 (atom (p/initial (m/models "2.8"))))

(p/parameters #'!2-8 "2.8" (m/models "2.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-8 (p/solve (m/models "2.8") @!2-8))

(p/graph "2.8" r2-8)

(p/calculation "2.8" r2-8)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/equation material 21)

(p/prose material 22)

(p/equation material 23)

(p/prose material 24)

(p/prose material 25)

(p/note "2.8")

(p/nav "2.8")
