^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.01")

;; # 20.1 输入误差能传多远

(l/overview "L20.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.01"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(l/source material 6)

(l/source material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b008 "L20-008" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 0) @!b008))

(l/graph "L20-008" r008)

(l/calculation "L20-008" 0 r008)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(l/source material 12)

(p/prose material 13)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b014 "L20-014" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 1) @!b014))

(l/graph "L20-014" r014)

(l/calculation "L20-014" 1 r014)

(l/note "L20.01")

(l/nav "L20.01")
