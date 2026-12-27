^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.6")

;; # 1.6 独立性

(p/overview "1.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.6"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-6 (atom (p/initial (m/models "1.6"))))

(p/parameters #'!1-6 "1.6" (m/models "1.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-6 (p/solve (m/models "1.6") @!1-6))

(p/graph "1.6" r1-6)

(p/calculation "1.6" r1-6)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-6-1 (atom (p/initial (m/models "1.6-1"))))

(p/parameters #'!1-6-1 "1.6-1" (m/models "1.6-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-6-1 (p/solve (m/models "1.6-1") @!1-6-1))

(p/graph "1.6-1" r1-6-1)

(p/calculation "1.6-1" r1-6-1)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-6-2 (atom (p/initial (m/models "1.6-2"))))

(p/parameters #'!1-6-2 "1.6-2" (m/models "1.6-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-6-2 (p/solve (m/models "1.6-2") @!1-6-2))

(p/graph "1.6-2" r1-6-2)

(p/calculation "1.6-2" r1-6-2)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/prose material 14)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-6-3 (atom (p/initial (m/models "1.6-3"))))

(p/parameters #'!1-6-3 "1.6-3" (m/models "1.6-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-6-3 (p/solve (m/models "1.6-3") @!1-6-3))

(p/graph "1.6-3" r1-6-3)

(p/calculation "1.6-3" r1-6-3)

(p/equation material 15)

(p/prose material 16)

(p/prose material 17)

(p/prose material 18)

(p/note "1.6")

(p/nav "1.6")
