^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.07")

;; # 11.7 加权校验与人工录入

(l/overview "L11.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.07"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b045 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b045 "L11-045" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r045 (p/solve (nth m/models 12) @!b045))

(l/graph "L11-045" r045)

(l/calculation "L11-045" 12 r045)

(p/prose material 3)

(l/source material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b047 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b047 "L11-047" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r047 (p/solve (nth m/models 13) @!b047))

(l/graph "L11-047" r047)

(l/calculation "L11-047" 13 r047)

(p/prose material 5)

(p/prose material 6)

(l/note "L11.07")

(l/nav "L11.07")
