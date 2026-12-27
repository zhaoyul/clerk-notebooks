^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.10")

;; # 1.10 可能, 会发生, 值得发生

(l/overview "L01.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.10"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b059 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b059 "L01-059" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r059 (p/solve (nth m/models 14) @!b059))

(l/graph "L01-059" r059)

(l/calculation "L01-059" 14 r059)

(l/note "L01.10")

(l/nav "L01.10")
