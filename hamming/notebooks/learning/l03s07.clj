^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.07")

;; # 3.7 租用还是自建计算中心

(l/overview "L03.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b037 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b037 "L03-037" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r037 (p/solve (nth m/models 13) @!b037))

(l/graph "L03-037" r037)

(l/calculation "L03-037" 13 r037)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(l/note "L03.07")

(l/nav "L03.07")
