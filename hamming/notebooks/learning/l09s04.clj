^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.04")

;; # 9.4 把阶乘延伸到半整数

(l/overview "L09.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.04"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b039 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b039 "L09-039" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r039 (p/solve (nth m/models 6) @!b039))

(l/graph "L09-039" r039)

(l/calculation "L09-039" 6 r039)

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

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b049 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b049 "L09-049" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r049 (p/solve (nth m/models 7) @!b049))

(l/graph "L09-049" r049)

(l/calculation "L09-049" 7 r049)

(l/note "L09.04")

(l/nav "L09.04")
