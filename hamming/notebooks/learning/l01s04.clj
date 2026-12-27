^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.04")

;; # 1.4 把常数换成参数

(l/overview "L01.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.04"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b026 "L01-026" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 6) @!b026))

(l/graph "L01-026" r026)

(l/calculation "L01-026" 6 r026)

(p/prose material 5)

(l/note "L01.04")

(l/nav "L01.04")
