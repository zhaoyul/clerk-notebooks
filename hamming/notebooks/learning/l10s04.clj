^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.04")

;; # 10.4 两棵树的平均码长

(l/overview "L10.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.04"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(l/source material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(l/source material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b042 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b042 "L10-042" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r042 (p/solve (nth m/models 4) @!b042))

(l/graph "L10-042" r042)

(l/calculation "L10-042" 4 r042)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b048 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b048 "L10-048" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r048 (p/solve (nth m/models 5) @!b048))

(l/graph "L10-048" r048)

(l/calculation "L10-048" 5 r048)

(p/prose material 14)

(p/prose material 15)

(p/equation material 16)

(p/prose material 17)

(p/equation material 18)

(p/prose material 19)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b054 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b054 "L10-054" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r054 (p/solve (nth m/models 6) @!b054))

(l/graph "L10-054" r054)

(l/calculation "L10-054" 6 r054)

(l/note "L10.04")

(l/nav "L10.04")
