^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s14
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.14")

;; # 8.14 总结

(p/overview "8.14")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.14"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-14 (atom (p/initial (m/models "8.14"))))

(p/parameters #'!8-14 "8.14" (m/models "8.14"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-14 (p/solve (m/models "8.14") @!8-14))

(p/graph "8.14" r8-14)

(p/calculation "8.14" r8-14)

(p/prose material 1)

(p/equation material 2)

(p/equation material 3)

(p/equation material 4)

(p/prose material 5)

(p/note "8.14")

(p/nav "8.14")
