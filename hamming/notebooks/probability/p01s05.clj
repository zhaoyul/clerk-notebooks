^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.5")

;; # 1.5 以对称性作为概率的度量

(p/overview "1.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.5"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-5 (atom (p/initial (m/models "1.5"))))

(p/parameters #'!1-5 "1.5" (m/models "1.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-5 (p/solve (m/models "1.5") @!1-5))

(p/graph "1.5" r1-5)

(p/calculation "1.5" r1-5)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-5-1 (atom (p/initial (m/models "1.5-1"))))

(p/parameters #'!1-5-1 "1.5-1" (m/models "1.5-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-5-1 (p/solve (m/models "1.5-1") @!1-5-1))

(p/graph "1.5-1" r1-5-1)

(p/calculation "1.5-1" r1-5-1)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-5-2 (atom (p/initial (m/models "1.5-2"))))

(p/parameters #'!1-5-2 "1.5-2" (m/models "1.5-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-5-2 (p/solve (m/models "1.5-2") @!1-5-2))

(p/graph "1.5-2" r1-5-2)

(p/calculation "1.5-2" r1-5-2)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/prose material 13)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-5-3 (atom (p/initial (m/models "1.5-3"))))

(p/parameters #'!1-5-3 "1.5-3" (m/models "1.5-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-5-3 (p/solve (m/models "1.5-3") @!1-5-3))

(p/graph "1.5-3" r1-5-3)

(p/calculation "1.5-3" r1-5-3)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/note "1.5")

(p/nav "1.5")
