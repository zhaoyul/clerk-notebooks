^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.05")

;; # 4.5 从附录里的解释器到设计原则

(l/overview "L04.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.05"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b025 "L04-025" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 9) @!b025))

(l/graph "L04-025" r025)

(l/calculation "L04-025" 9 r025)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b030 "L04-030" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 10) @!b030))

(l/graph "L04-030" r030)

(l/calculation "L04-030" 10 r030)

(l/note "L04.05")

(l/nav "L04.05")
