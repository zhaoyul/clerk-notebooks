^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.07")

;; # 18.7 交换局、声学阵列与中继站

(l/overview "L18.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b037 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b037 "L18-037" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r037 (p/solve (nth m/models 12) @!b037))

(l/graph "L18-037" r037)

(l/calculation "L18-037" 12 r037)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b038 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b038 "L18-038" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r038 (p/solve (nth m/models 13) @!b038))

(l/graph "L18-038" r038)

(l/calculation "L18-038" 13 r038)

(l/note "L18.07")

(l/nav "L18.07")
