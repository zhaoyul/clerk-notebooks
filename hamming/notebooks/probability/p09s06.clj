^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.6")

;; # 9.6 随机时间

(p/overview "9.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.6"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-6 (atom (p/initial (m/models "9.6"))))

(p/parameters #'!9-6 "9.6" (m/models "9.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-6 (p/solve (m/models "9.6") @!9-6))

(p/graph "9.6" r9-6)

(p/calculation "9.6" r9-6)

(p/prose material 2)

(p/note "9.6")

(p/nav "9.6")
