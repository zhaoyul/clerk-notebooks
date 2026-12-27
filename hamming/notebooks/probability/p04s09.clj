^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.9")

;; # 4.9 总结

(p/overview "4.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.9"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-9 (atom (p/initial (m/models "4.9"))))

(p/parameters #'!4-9 "4.9" (m/models "4.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-9 (p/solve (m/models "4.9") @!4-9))

(p/graph "4.9" r4-9)

(p/calculation "4.9" r4-9)

(p/note "4.9")

(p/nav "4.9")
