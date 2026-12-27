^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.08")

;; # 7.8 逻辑新颖和心理新颖

(l/overview "L07.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b046 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b046 "L07-046" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r046 (p/solve (nth m/models 15) @!b046))

(l/graph "L07-046" r046)

(l/calculation "L07-046" 15 r046)

(l/note "L07.08")

(l/nav "L07.08")
