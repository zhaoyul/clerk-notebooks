^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.06")

;; # 9.6 外壳占了多少体积

(l/overview "L09.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.06"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b070 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b070 "L09-070" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r070 (p/solve (nth m/models 11) @!b070))

(l/graph "L09-070" r070)

(l/calculation "L09-070" 11 r070)

(p/prose material 3)

(l/note "L09.06")

(l/nav "L09.06")
