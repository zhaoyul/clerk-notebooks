^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l08s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l08 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L08.01")

;; # 8.1 第一场讨论如何开始

(l/overview "L08.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L08.01"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b002 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b002 "L08-002" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r002 (p/solve (nth m/models 0) @!b002))

(l/graph "L08-002" r002)

(l/calculation "L08-002" 0 r002)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b004 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b004 "L08-004" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r004 (p/solve (nth m/models 1) @!b004))

(l/graph "L08-004" r004)

(l/calculation "L08-004" 1 r004)

(l/note "L08.01")

(l/nav "L08.01")
