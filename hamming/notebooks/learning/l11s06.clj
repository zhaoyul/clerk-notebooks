^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.06")

;; # 11.6 继电器与恒重码

(l/overview "L11.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b042 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b042 "L11-042" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r042 (p/solve (nth m/models 11) @!b042))

(l/graph "L11-042" r042)

(l/calculation "L11-042" 11 r042)

(l/note "L11.06")

(l/nav "L11.06")
