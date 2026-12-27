^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.04")

;; # 15.4 Lanczos 平均与半权端点

(l/overview "L15.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.04"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b043 "L15-043" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 6) @!b043))

(l/graph "L15-043" r043)

(l/calculation "L15-043" 6 r043)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b048 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b048 "L15-048" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r048 (p/solve (nth m/models 7) @!b048))

(l/graph "L15-048" r048)

(l/calculation "L15-048" 7 r048)

(l/note "L15.04")

(l/nav "L15.04")
