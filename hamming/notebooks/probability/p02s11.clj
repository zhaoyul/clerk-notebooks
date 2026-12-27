^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.11")

;; # 2.11 总结

(p/overview "2.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.11"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-11 (atom (p/initial (m/models "2.11"))))

(p/parameters #'!2-11 "2.11" (m/models "2.11"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-11 (p/solve (m/models "2.11") @!2-11))

(p/graph "2.11" r2-11)

(p/calculation "2.11" r2-11)

(p/note "2.11")

(p/nav "2.11")
