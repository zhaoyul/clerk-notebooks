^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.07")

;; # 28.7 解法会反过来改变问题

(l/overview "L28.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b036 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b036 "L28-036" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r036 (p/solve (nth m/models 10) @!b036))

(l/graph "L28-036" r036)

(l/calculation "L28-036" 10 r036)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b038 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b038 "L28-038" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r038 (p/solve (nth m/models 11) @!b038))

(l/graph "L28-038" r038)

(l/calculation "L28-038" 11 r038)

(p/prose material 3)

(p/prose material 4)

(l/note "L28.07")

(l/nav "L28.07")
