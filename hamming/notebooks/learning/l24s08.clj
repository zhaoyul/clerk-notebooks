^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.08")

;; # 24.8 能预测与能解释之间的距离

(l/overview "L24.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b031 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b031 "L24-031" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r031 (p/solve (nth m/models 11) @!b031))

(l/graph "L24-031" r031)

(l/calculation "L24-031" 11 r031)

(p/prose material 5)

(l/note "L24.08")

(l/nav "L24.08")
