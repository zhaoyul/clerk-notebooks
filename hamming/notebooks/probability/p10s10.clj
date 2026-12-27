^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p10s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m10 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "10.10")

;; # 10.10 总结

(p/overview "10.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "10.10"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !10-10 (atom (p/initial (m/models "10.10"))))

(p/parameters #'!10-10 "10.10" (m/models "10.10"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10-10 (p/solve (m/models "10.10") @!10-10))

(p/graph "10.10" r10-10)

(p/calculation "10.10" r10-10)

(p/note "10.10")

(p/nav "10.10")
