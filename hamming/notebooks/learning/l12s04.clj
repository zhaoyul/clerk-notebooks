^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.04")

;; # 12.4 四个消息位和三个校验位

(l/overview "L12.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.04"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(l/source material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b028 "L12-028" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 7) @!b028))

(l/graph "L12-028" r028)

(l/calculation "L12-028" 7 r028)

(p/prose material 9)

(p/prose material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b030 "L12-030" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 8) @!b030))

(l/graph "L12-030" r030)

(l/calculation "L12-030" 8 r030)

(l/note "L12.04")

(l/nav "L12.04")
