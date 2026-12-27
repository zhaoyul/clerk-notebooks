^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.08")

;; # 11.8 ISBN 与人机界面

(l/overview "L11.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.08"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b050 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b050 "L11-050" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r050 (p/solve (nth m/models 14) @!b050))

(l/graph "L11-050" r050)

(l/calculation "L11-050" 14 r050)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b052 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b052 "L11-052" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r052 (p/solve (nth m/models 15) @!b052))

(l/graph "L11-052" r052)

(l/calculation "L11-052" 15 r052)

(l/note "L11.08")

(l/nav "L11.08")
