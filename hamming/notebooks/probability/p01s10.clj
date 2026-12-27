^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.10")

;; # 1.10 对模型的批判

(p/overview "1.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.10"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-10 (atom (p/initial (m/models "1.10"))))

(p/parameters #'!1-10 "1.10" (m/models "1.10"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-10 (p/solve (m/models "1.10") @!1-10))

(p/graph "1.10" r1-10)

(p/calculation "1.10" r1-10)

(p/note "1.10")

(p/nav "1.10")
