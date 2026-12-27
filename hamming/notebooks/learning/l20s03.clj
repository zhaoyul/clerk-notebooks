^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.03")

;; # 20.3 训练器的验收目标

(l/overview "L20.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(l/source material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b024 "L20-024" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 4) @!b024))

(l/graph "L20-024" r024)

(l/calculation "L20-024" 4 r024)

(l/note "L20.03")

(l/nav "L20.03")
