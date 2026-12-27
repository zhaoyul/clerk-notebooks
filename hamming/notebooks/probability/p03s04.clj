^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.4")

;; # 3.4 历史方法

(p/overview "3.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-4 (atom (p/initial (m/models "3.4"))))

(p/parameters #'!3-4 "3.4" (m/models "3.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-4 (p/solve (m/models "3.4") @!3-4))

(p/graph "3.4" r3-4)

(p/calculation "3.4" r3-4)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-4-1 (atom (p/initial (m/models "3.4-1"))))

(p/parameters #'!3-4-1 "3.4-1" (m/models "3.4-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-4-1 (p/solve (m/models "3.4-1") @!3-4-1))

(p/graph "3.4-1" r3-4-1)

(p/calculation "3.4-1" r3-4-1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-4-2 (atom (p/initial (m/models "3.4-2"))))

(p/parameters #'!3-4-2 "3.4-2" (m/models "3.4-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-4-2 (p/solve (m/models "3.4-2") @!3-4-2))

(p/graph "3.4-2" r3-4-2)

(p/calculation "3.4-2" r3-4-2)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-4-3 (atom (p/initial (m/models "3.4-3"))))

(p/parameters #'!3-4-3 "3.4-3" (m/models "3.4-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-4-3 (p/solve (m/models "3.4-3") @!3-4-3))

(p/graph "3.4-3" r3-4-3)

(p/calculation "3.4-3" r3-4-3)

(p/prose material 8)

(p/prose material 9)

(p/note "3.4")

(p/nav "3.4")
