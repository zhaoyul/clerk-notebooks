^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.07")

;; # 16.7 去趋势, 折叠与解释的边界

(l/overview "L16.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b044 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b044 "L16-044" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r044 (p/solve (nth m/models 11) @!b044))

(l/graph "L16-044" r044)

(l/calculation "L16-044" 11 r044)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b045 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b045 "L16-045" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r045 (p/solve (nth m/models 12) @!b045))

(l/graph "L16-045" r045)

(l/calculation "L16-045" 12 r045)

(l/source material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b046 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b046 "L16-046" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r046 (p/solve (nth m/models 13) @!b046))

(l/graph "L16-046" r046)

(l/calculation "L16-046" 13 r046)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b047 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b047 "L16-047" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r047 (p/solve (nth m/models 14) @!b047))

(l/graph "L16-047" r047)

(l/calculation "L16-047" 14 r047)

(l/note "L16.07")

(l/nav "L16.07")
