^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.6")

;; # 8.6 统计方法

(p/overview "8.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.6"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-6 (atom (p/initial (m/models "8.6"))))

(p/parameters #'!8-6 "8.6" (m/models "8.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-6 (p/solve (m/models "8.6") @!8-6))

(p/graph "8.6" r8-6)

(p/calculation "8.6" r8-6)

(p/note "8.6")

(p/nav "8.6")
