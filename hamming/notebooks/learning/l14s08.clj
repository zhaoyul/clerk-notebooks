^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.08")

;; # 14.8 从对称系数到频率响应

(l/overview "L14.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.08"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(l/source material 7)

(l/source material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b077 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b077 "L14-077" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r077 (p/solve (nth m/models 13) @!b077))

(l/graph "L14-077" r077)

(l/calculation "L14-077" 13 r077)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b080 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b080 "L14-080" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r080 (p/solve (nth m/models 14) @!b080))

(l/graph "L14-080" r080)

(l/calculation "L14-080" 14 r080)

(p/prose material 12)

(l/note "L14.08")

(l/nav "L14.08")
