^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.8")

;; # 9.8 总结

(p/overview "9.8")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.8"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-8 (atom (p/initial (m/models "9.8"))))

(p/parameters #'!9-8 "9.8" (m/models "9.8"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-8 (p/solve (m/models "9.8") @!9-8))

(p/graph "9.8" r9-8)

(p/calculation "9.8" r9-8)

(p/note "9.8")

(p/nav "9.8")
