^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.7")

;; # 1.7 样本空间的子集

(p/overview "1.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-7 (atom (p/initial (m/models "1.7"))))

(p/parameters #'!1-7 "1.7" (m/models "1.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-7 (p/solve (m/models "1.7") @!1-7))

(p/graph "1.7" r1-7)

(p/calculation "1.7" r1-7)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-7-1 (atom (p/initial (m/models "1.7-1"))))

(p/parameters #'!1-7-1 "1.7-1" (m/models "1.7-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-7-1 (p/solve (m/models "1.7-1") @!1-7-1))

(p/graph "1.7-1" r1-7-1)

(p/calculation "1.7-1" r1-7-1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-7-2 (atom (p/initial (m/models "1.7-2"))))

(p/parameters #'!1-7-2 "1.7-2" (m/models "1.7-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-7-2 (p/solve (m/models "1.7-2") @!1-7-2))

(p/graph "1.7-2" r1-7-2)

(p/calculation "1.7-2" r1-7-2)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/prose material 10)

(p/prose material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-7-side (atom (p/initial (m/models "1.7-side"))))

(p/parameters #'!1-7-side "1.7-side" (m/models "1.7-side"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-7-side (p/solve (m/models "1.7-side") @!1-7-side))

(p/graph "1.7-side" r1-7-side)

(p/calculation "1.7-side" r1-7-side)

(p/prose material 12)

(p/prose material 13)

(p/prose material 14)

(p/note "1.7")

(p/nav "1.7")
