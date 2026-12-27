^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.04")

;; # 2.4 仿真与反馈控制

(l/overview "L02.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.04"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b007 "L02-007" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 4) @!b007))

(l/graph "L02-007" r007)

(l/calculation "L02-007" 4 r007)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b008 "L02-008" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 5) @!b008))

(l/graph "L02-008" r008)

(l/calculation "L02-008" 5 r008)

(l/note "L02.04")

(l/nav "L02.04")
