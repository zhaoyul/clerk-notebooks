^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.2")

;; # 1.2 一般意义上的模型

(p/overview "1.2")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.2"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-2 (atom (p/initial (m/models "1.2"))))

(p/parameters #'!1-2 "1.2" (m/models "1.2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-2 (p/solve (m/models "1.2") @!1-2))

(p/graph "1.2" r1-2)

(p/calculation "1.2" r1-2)

(p/prose material 1)

(p/note "1.2")

(p/nav "1.2")
