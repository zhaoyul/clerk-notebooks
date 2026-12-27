^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.06")

;; # 14.6 直线拟合与滑动平均

(l/overview "L14.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.06"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b050 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b050 "L14-050" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r050 (p/solve (nth m/models 10) @!b050))

(l/graph "L14-050" r050)

(l/calculation "L14-050" 10 r050)

(p/prose material 13)

(l/source material 14)

(p/prose material 15)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b053 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b053 "L14-053" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r053 (p/solve (nth m/models 11) @!b053))

(l/graph "L14-053" r053)

(l/calculation "L14-053" 11 r053)

(l/note "L14.06")

(l/nav "L14.06")
