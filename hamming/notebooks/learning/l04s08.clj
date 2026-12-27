^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.08")

;; # 4.8 验收, 维护与生产率

(l/overview "L04.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b048 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b048 "L04-048" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r048 (p/solve (nth m/models 15) @!b048))

(l/graph "L04-048" r048)

(l/calculation "L04-048" 15 r048)

(p/prose material 4)

(l/source material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b051 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b051 "L04-051" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r051 (p/solve (nth m/models 16) @!b051))

(l/graph "L04-051" r051)

(l/calculation "L04-051" 16 r051)

(p/prose material 7)

(l/note "L04.08")

(l/nav "L04.08")
