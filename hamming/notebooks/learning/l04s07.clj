^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.07")

;; # 4.7 冗余如何帮助人发现错误

(l/overview "L04.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.07"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b039 "L04-039" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 13) @!b039))

(l/graph "L04-039" r039)

(l/calculation "L04-039" 13 r039)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b043 "L04-043" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 14) @!b043))

(l/graph "L04-043" r043)

(l/calculation "L04-043" 14 r043)

(p/prose material 6)

(l/note "L04.07")

(l/nav "L04.07")
