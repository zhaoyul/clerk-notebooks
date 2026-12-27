^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.06")

;; # 20.6 随机开关与模式错觉

(l/overview "L20.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b047 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b047 "L20-047" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r047 (p/solve (nth m/models 10) @!b047))

(l/graph "L20-047" r047)

(l/calculation "L20-047" 10 r047)

(p/prose material 3)

(p/prose material 4)

(l/note "L20.06")

(l/nav "L20.06")
