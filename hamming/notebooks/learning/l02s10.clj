^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.10")

;; # 2.10 多代创新的 S 曲线

(l/overview "L02.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.10"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b039 "L02-039" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 16) @!b039))

(l/graph "L02-039" r039)

(l/calculation "L02-039" 16 r039)

(l/note "L02.10")

(l/nav "L02.10")
