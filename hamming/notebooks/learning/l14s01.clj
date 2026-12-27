^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.01")

;; # 14.1 从继电器转型到写滤波教材

(l/overview "L14.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b004 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b004 "L14-004" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r004 (p/solve (nth m/models 0) @!b004))

(l/graph "L14-004" r004)

(l/calculation "L14-004" 0 r004)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b007 "L14-007" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 1) @!b007))

(l/graph "L14-007" r007)

(l/calculation "L14-007" 1 r007)

(l/note "L14.01")

(l/nav "L14.01")
