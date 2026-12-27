^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02sa
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.A")

;; # 附录 2.A 弱大数定律的推导

(p/overview "2.A")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.A"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-A (atom (p/initial (m/models "2.A"))))

(p/parameters #'!2-A "2.A" (m/models "2.A"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-A (p/solve (m/models "2.A") @!2-A))

(p/graph "2.A" r2-A)

(p/calculation "2.A" r2-A)

(p/equation material 3)

(p/prose material 4)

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

(p/equation material 25)

(p/prose material 26)

(p/note "2.A")

(p/nav "2.A")
