^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.8")

;; # 8.8 把概率看作逻辑的扩展

(p/overview "8.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-8 (atom (p/initial (m/models "8.8"))))

(p/parameters #'!8-8 "8.8" (m/models "8.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-8 (p/solve (m/models "8.8") @!8-8))

(p/graph "8.8" r8-8)

(p/calculation "8.8" r8-8)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-8-1 (atom (p/initial (m/models "8.8-1"))))

(p/parameters #'!8-8-1 "8.8-1" (m/models "8.8-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-8-1 (p/solve (m/models "8.8-1") @!8-8-1))

(p/graph "8.8-1" r8-8-1)

(p/calculation "8.8-1" r8-8-1)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/note "8.8")

(p/nav "8.8")
