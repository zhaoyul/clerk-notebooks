^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s13
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.13")

;; # 8.13 复概率

(p/overview "8.13")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.13"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-13 (atom (p/initial (m/models "8.13"))))

(p/parameters #'!8-13 "8.13" (m/models "8.13"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-13 (p/solve (m/models "8.13") @!8-13))

(p/graph "8.13" r8-13)

(p/calculation "8.13" r8-13)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/note "8.13")

(p/nav "8.13")
