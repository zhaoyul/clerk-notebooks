^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.07")

;; # 2.7 无量纲化与分离变量

(l/overview "L02.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.07"))

(p/prose material 0)

(p/equation material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b020 "L02-020" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 11) @!b020))

(l/graph "L02-020" r020)

(l/calculation "L02-020" 11 r020)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b023 "L02-023" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 12) @!b023))

(l/graph "L02-023" r023)

(l/calculation "L02-023" 12 r023)

(l/note "L02.07")

(l/nav "L02.07")
