^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.04")

;; # 4.4 虚拟机器与语言习惯

(l/overview "L04.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b022 "L04-022" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 8) @!b022))

(l/graph "L04-022" r022)

(l/calculation "L04-022" 8 r022)

(p/prose material 4)

(l/note "L04.04")

(l/nav "L04.04")
