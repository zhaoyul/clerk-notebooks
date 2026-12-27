^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.11")

;; # 8.11 模糊概率

(p/overview "8.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.11"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-11 (atom (p/initial (m/models "8.11"))))

(p/parameters #'!8-11 "8.11" (m/models "8.11"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-11 (p/solve (m/models "8.11") @!8-11))

(p/graph "8.11" r8-11)

(p/calculation "8.11" r8-11)

(p/prose material 1)

(p/note "8.11")

(p/nav "8.11")
