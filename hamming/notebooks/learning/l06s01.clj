^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.01")

;; # 6.1 模仿人的求解过程

(l/overview "L06.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.01"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b002 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b002 "L06-002" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r002 (p/solve (nth m/models 0) @!b002))

(l/graph "L06-002" r002)

(l/calculation "L06-002" 0 r002)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b003 "L06-003" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 1) @!b003))

(l/graph "L06-003" r003)

(l/calculation "L06-003" 1 r003)

(l/note "L06.01")

(l/nav "L06.01")
