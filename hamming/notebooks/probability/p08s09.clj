^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.9")

;; # 8.9 di Finetti

(p/overview "8.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.9"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-9 (atom (p/initial (m/models "8.9"))))

(p/parameters #'!8-9 "8.9" (m/models "8.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-9 (p/solve (m/models "8.9") @!8-9))

(p/graph "8.9" r8-9)

(p/calculation "8.9" r8-9)

(p/prose material 1)

(p/note "8.9")

(p/nav "8.9")
