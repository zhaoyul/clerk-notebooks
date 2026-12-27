^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.07")

;; # 27.7 时间序列里的定义变化

(l/overview "L27.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b027 "L27-027" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 13) @!b027))

(l/graph "L27-027" r027)

(l/calculation "L27-027" 13 r027)

(p/prose material 3)

(l/note "L27.07")

(l/nav "L27.07")
