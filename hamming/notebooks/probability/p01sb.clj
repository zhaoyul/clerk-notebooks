^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01sb
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.B")

;; # 附录 1.B 一个有用的界

(p/overview "1.B")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.B"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-B (atom (p/initial (m/models "1.B"))))

(p/parameters #'!1-B "1.B" (m/models "1.B"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-B (p/solve (m/models "1.B") @!1-B))

(p/graph "1.B" r1-B)

(p/calculation "1.B" r1-B)

(p/equation material 4)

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

(p/note "1.B")

(p/nav "1.B")
