^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.8")

;; # 1.8 条件概率

(p/overview "1.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-8 (atom (p/initial (m/models "1.8"))))

(p/parameters #'!1-8 "1.8" (m/models "1.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-8 (p/solve (m/models "1.8") @!1-8))

(p/graph "1.8" r1-8)

(p/calculation "1.8" r1-8)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-8-1 (atom (p/initial (m/models "1.8-1"))))

(p/parameters #'!1-8-1 "1.8-1" (m/models "1.8-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-8-1 (p/solve (m/models "1.8-1") @!1-8-1))

(p/graph "1.8-1" r1-8-1)

(p/calculation "1.8-1" r1-8-1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-8-2 (atom (p/initial (m/models "1.8-2"))))

(p/parameters #'!1-8-2 "1.8-2" (m/models "1.8-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-8-2 (p/solve (m/models "1.8-2") @!1-8-2))

(p/graph "1.8-2" r1-8-2)

(p/calculation "1.8-2" r1-8-2)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-8-3 (atom (p/initial (m/models "1.8-3"))))

(p/parameters #'!1-8-3 "1.8-3" (m/models "1.8-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-8-3 (p/solve (m/models "1.8-3") @!1-8-3))

(p/graph "1.8-3" r1-8-3)

(p/calculation "1.8-3" r1-8-3)

(p/prose material 15)

(p/equation material 16)

(p/prose material 17)

(p/note "1.8")

(p/nav "1.8")
