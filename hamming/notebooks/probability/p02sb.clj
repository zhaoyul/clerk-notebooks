^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02sb
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.B")

;; # 附录 2.B 有用的二项式恒等式

(p/overview "2.B")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.B"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-B (atom (p/initial (m/models "2.B"))))

(p/parameters #'!2-B "2.B" (m/models "2.B"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-B (p/solve (m/models "2.B") @!2-B))

(p/graph "2.B" r2-B)

(p/calculation "2.B" r2-B)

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

(p/equation material 18)

(p/note "2.B")

(p/nav "2.B")
