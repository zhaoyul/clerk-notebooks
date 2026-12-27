^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.11")

;; # 1.11 重新划分人与机器的工作

(l/overview "L01.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.11"))

(p/prose material 0)

(p/prose material 1)

(l/source material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b063 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b063 "L01-063" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r063 (p/solve (nth m/models 15) @!b063))

(l/graph "L01-063" r063)

(l/calculation "L01-063" 15 r063)

(p/prose material 4)

(p/prose material 5)

(l/note "L01.11")

(l/nav "L01.11")
