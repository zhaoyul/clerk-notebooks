^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.04")

;; # 25.4 倒推答案应有的形状

(l/overview "L25.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.04"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b015 "L25-015" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 6) @!b015))

(l/graph "L25-015" r015)

(l/calculation "L25-015" 6 r015)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b017 "L25-017" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 7) @!b017))

(l/graph "L25-017" r017)

(l/calculation "L25-017" 7 r017)

(l/note "L25.04")

(l/nav "L25.04")
