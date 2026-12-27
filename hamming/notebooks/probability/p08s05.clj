^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.5")

;; # 8.5 数学方法

(p/overview "8.5")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.5"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-5 (atom (p/initial (m/models "8.5"))))

(p/parameters #'!8-5 "8.5" (m/models "8.5"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-5 (p/solve (m/models "8.5") @!8-5))

(p/graph "8.5" r8-5)

(p/calculation "8.5" r8-5)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/note "8.5")

(p/nav "8.5")
