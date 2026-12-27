^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.08")

;; # 12.8 从维护现场看发现过程

(l/overview "L12.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b048 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b048 "L12-048" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r048 (p/solve (nth m/models 14) @!b048))

(l/graph "L12-048" r048)

(l/calculation "L12-048" 14 r048)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b052 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b052 "L12-052" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r052 (p/solve (nth m/models 15) @!b052))

(l/graph "L12-052" r052)

(l/calculation "L12-052" 15 r052)

(p/prose material 7)

(p/prose material 8)

(l/note "L12.08")

(l/nav "L12.08")
