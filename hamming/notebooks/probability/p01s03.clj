^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p01s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m01 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "1.3")

;; # 1.3 否定频率方法

(p/overview "1.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "1.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !1-3 (atom (p/initial (m/models "1.3"))))

(p/parameters #'!1-3 "1.3" (m/models "1.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1-3 (p/solve (m/models "1.3") @!1-3))

(p/graph "1.3" r1-3)

(p/calculation "1.3" r1-3)

(p/prose material 1)

(p/note "1.3")

(p/nav "1.3")
