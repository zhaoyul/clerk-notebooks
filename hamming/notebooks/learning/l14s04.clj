^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.04")

;; # 14.4 采样率的三个现场判断

(l/overview "L14.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.04"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b028 "L14-028" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 6) @!b028))

(l/graph "L14-028" r028)

(l/calculation "L14-028" 6 r028)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b029 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b029 "L14-029" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r029 (p/solve (nth m/models 7) @!b029))

(l/graph "L14-029" r029)

(l/calculation "L14-029" 7 r029)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b030 "L14-030" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 8) @!b030))

(l/graph "L14-030" r030)

(l/calculation "L14-030" 8 r030)

(l/note "L14.04")

(l/nav "L14.04")
