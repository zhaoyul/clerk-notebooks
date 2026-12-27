^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.4")

;; # 8.4 von Mises 的概率

(p/overview "8.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-4 (atom (p/initial (m/models "8.4"))))

(p/parameters #'!8-4 "8.4" (m/models "8.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-4 (p/solve (m/models "8.4") @!8-4))

(p/graph "8.4" r8-4)

(p/calculation "8.4" r8-4)

(p/prose material 1)

(p/note "8.4")

(p/nav "8.4")
