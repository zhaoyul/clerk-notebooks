^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.4")

;; # 1.4 单一事件模型

(p/overview "1.4")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.4"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-4 (atom (p/initial (m/models "1.4"))))

(p/parameters #'!1-4 "1.4" (m/models "1.4"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-4 (p/solve (m/models "1.4") @!1-4))

(p/graph "1.4" r1-4)

(p/calculation "1.4" r1-4)

(p/prose material 1)

(p/note "1.4")

(p/nav "1.4")
