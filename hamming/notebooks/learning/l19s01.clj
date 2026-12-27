^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.01")

;; # 19.1 仿真可靠还是对象可靠

(l/overview "L19.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b006 "L19-006" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 0) @!b006))

(l/graph "L19-006" r006)

(l/calculation "L19-006" 0 r006)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b008 "L19-008" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 1) @!b008))

(l/graph "L19-008" r008)

(l/calculation "L19-008" 1 r008)

(l/note "L19.01")

(l/nav "L19.01")
