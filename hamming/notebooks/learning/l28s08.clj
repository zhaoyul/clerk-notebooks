^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.08")

;; # 28.8 怎样练习找对问题

(l/overview "L28.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b045 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b045 "L28-045" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r045 (p/solve (nth m/models 12) @!b045))

(l/graph "L28-045" r045)

(l/calculation "L28-045" 12 r045)

(p/prose material 5)

(l/note "L28.08")

(l/nav "L28.08")
