^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l08s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l08 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L08.04")

;; # 8.4 第二场讨论如何面向未来

(l/overview "L08.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L08.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b012 "L08-012" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 6) @!b012))

(l/graph "L08-012" r012)

(l/calculation "L08-012" 6 r012)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b013 "L08-013" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 7) @!b013))

(l/graph "L08-013" r013)

(l/calculation "L08-013" 7 r013)

(l/note "L08.04")

(l/nav "L08.04")
