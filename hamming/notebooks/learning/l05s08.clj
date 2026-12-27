^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.08")

;; # 5.8 从现场维护检验设计

(l/overview "L05.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.08"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b032 "L05-032" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 12) @!b032))

(l/graph "L05-032" r032)

(l/calculation "L05-032" 12 r032)

(p/prose material 2)

(p/prose material 3)

(l/note "L05.08")

(l/nav "L05.08")
