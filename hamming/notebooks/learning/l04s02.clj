^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.02")

;; # 4.2 绝对地址怎样变成符号

(l/overview "L04.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b007 "L04-007" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 2) @!b007))

(l/graph "L04-007" r007)

(l/calculation "L04-007" 2 r007)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b008 "L04-008" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 3) @!b008))

(l/graph "L04-008" r008)

(l/calculation "L04-008" 3 r008)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b011 "L04-011" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 4) @!b011))

(l/graph "L04-011" r011)

(l/calculation "L04-011" 4 r011)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b013 "L04-013" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 5) @!b013))

(l/graph "L04-013" r013)

(l/calculation "L04-013" 5 r013)

(l/note "L04.02")

(l/nav "L04.02")
