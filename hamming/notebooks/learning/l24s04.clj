^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.04")

;; # 24.4 尺度决定可见的细节

(l/overview "L24.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.04"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b011 "L24-011" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 5) @!b011))

(l/graph "L24-011" r011)

(l/calculation "L24-011" 5 r011)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b013 "L24-013" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 6) @!b013))

(l/graph "L24-013" r013)

(l/calculation "L24-013" 6 r013)

(p/prose material 3)

(l/note "L24.04")

(l/nav "L24.04")
