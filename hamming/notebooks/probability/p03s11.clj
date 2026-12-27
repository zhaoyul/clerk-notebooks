^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.11")

;; # 3.11 总结

(p/overview "3.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.11"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-11 (atom (p/initial (m/models "3.11"))))

(p/parameters #'!3-11 "3.11" (m/models "3.11"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-11 (p/solve (m/models "3.11") @!3-11))

(p/graph "3.11" r3-11)

(p/calculation "3.11" r3-11)

(p/note "3.11")

(p/nav "3.11")
