^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.06")

;; # 25.6 限期、习惯与自信

(l/overview "L25.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b022 "L25-022" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 10) @!b022))

(l/graph "L25-022" r022)

(l/calculation "L25-022" 10 r022)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b024 "L25-024" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 11) @!b024))

(l/graph "L25-024" r024)

(l/calculation "L25-024" 11 r024)

(l/note "L25.06")

(l/nav "L25.06")
