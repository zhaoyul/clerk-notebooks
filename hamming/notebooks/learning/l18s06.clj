^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.06")

;; # 18.6 符号相同, 解释不同

(l/overview "L18.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b032 "L18-032" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 10) @!b032))

(l/graph "L18-032" r032)

(l/calculation "L18-032" 10 r032)

(p/prose material 2)

(p/equation material 3)

(l/source material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b036 "L18-036" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 11) @!b036))

(l/graph "L18-036" r036)

(l/calculation "L18-036" 11 r036)

(l/note "L18.06")

(l/nav "L18.06")
