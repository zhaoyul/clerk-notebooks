^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.08")

;; # 15.8 窗的命名与成果署名

(l/overview "L15.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b083 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b083 "L15-083" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r083 (p/solve (nth m/models 12) @!b083))

(l/graph "L15-083" r083)

(l/calculation "L15-083" 12 r083)

(l/note "L15.08")

(l/nav "L15.08")
