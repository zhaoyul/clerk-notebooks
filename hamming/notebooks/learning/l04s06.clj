^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.06")

;; # 4.6 在 IBM 650 上造一台新机器

(l/overview "L04.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.06"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

(l/source material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b034 "L04-034" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 11) @!b034))

(l/graph "L04-034" r034)

(l/calculation "L04-034" 11 r034)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b036 "L04-036" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 12) @!b036))

(l/graph "L04-036" r036)

(l/calculation "L04-036" 12 r036)

(p/prose material 6)

(l/note "L04.06")

(l/nav "L04.06")
