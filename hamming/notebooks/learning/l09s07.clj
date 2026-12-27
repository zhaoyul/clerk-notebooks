^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.07")

;; # 9.7 对角线与随机方向

(l/overview "L09.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.07"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b074 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b074 "L09-074" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r074 (p/solve (nth m/models 12) @!b074))

(l/graph "L09-074" r074)

(l/calculation "L09-074" 12 r074)

(p/prose material 3)

(l/source material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b082 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b082 "L09-082" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r082 (p/solve (nth m/models 13) @!b082))

(l/graph "L09-082" r082)

(l/calculation "L09-082" 13 r082)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

(p/prose material 15)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b087 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b087 "L09-087" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r087 (p/solve (nth m/models 14) @!b087))

(l/graph "L09-087" r087)

(l/calculation "L09-087" 14 r087)

(p/prose material 16)

(l/note "L09.07")

(l/nav "L09.07")
