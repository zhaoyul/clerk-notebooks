^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.04")

;; # 7.4 人机分工与代数化简

(l/overview "L07.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.04"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b020 "L07-020" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 6) @!b020))

(l/graph "L07-020" r020)

(l/calculation "L07-020" 6 r020)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b026 "L07-026" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 7) @!b026))

(l/graph "L07-026" r026)

(l/calculation "L07-026" 7 r026)

(l/note "L07.04")

(l/nav "L07.04")
