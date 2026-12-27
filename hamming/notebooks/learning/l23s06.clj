^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.06")

;; # 23.6 程序证明与规格

(l/overview "L23.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b037 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b037 "L23-037" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r037 (p/solve (nth m/models 9) @!b037))

(l/graph "L23-037" r037)

(l/calculation "L23-037" 9 r037)

(p/prose material 3)

(p/prose material 4)

(l/note "L23.06")

(l/nav "L23.06")
