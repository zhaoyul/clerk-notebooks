^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.04")

;; # 28.4 铁路和电话网的接口

(l/overview "L28.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b021 "L28-021" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 6) @!b021))

(l/graph "L28-021" r021)

(l/calculation "L28-021" 6 r021)

(p/prose material 3)

(p/prose material 4)

(l/note "L28.04")

(l/nav "L28.04")
