^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s12
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.12")

;; # 8.12 科学中的概率

(p/overview "8.12")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.12"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-12 (atom (p/initial (m/models "8.12"))))

(p/parameters #'!8-12 "8.12" (m/models "8.12"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-12 (p/solve (m/models "8.12") @!8-12))

(p/graph "8.12" r8-12)

(p/calculation "8.12" r8-12)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/note "8.12")

(p/nav "8.12")
