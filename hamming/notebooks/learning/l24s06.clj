^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.06")

;; # 24.6 随机性、信念与自由意志

(l/overview "L24.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b020 "L24-020" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 8) @!b020))

(l/graph "L24-020" r020)

(l/calculation "L24-020" 8 r020)

(p/prose material 4)

(p/prose material 5)

(l/note "L24.06")

(l/nav "L24.06")
