^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p04s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m04 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "4.6")

;; # 4.6 展开有理生成函数

(p/overview "4.6")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "4.6"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !4-6 (atom (p/initial (m/models "4.6"))))

(p/parameters #'!4-6 "4.6" (m/models "4.6"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4-6 (p/solve (m/models "4.6") @!4-6))

(p/graph "4.6" r4-6)

(p/calculation "4.6" r4-6)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/note "4.6")

(p/nav "4.6")
