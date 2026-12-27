^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p09s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m09 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "9.7")

;; # 9.7 Zipf 分布

(p/overview "9.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "9.7"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !9-7 (atom (p/initial (m/models "9.7"))))

(p/parameters #'!9-7 "9.7" (m/models "9.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9-7 (p/solve (m/models "9.7") @!9-7))

(p/graph "9.7" r9-7)

(p/calculation "9.7" r9-7)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/note "9.7")

(p/nav "9.7")
