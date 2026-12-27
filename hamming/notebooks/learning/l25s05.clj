^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.05")

;; # 25.5 借类比找到下一步

(l/overview "L25.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.05"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b019 "L25-019" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 8) @!b019))

(l/graph "L25-019" r019)

(l/calculation "L25-019" 8 r019)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b020 "L25-020" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 9) @!b020))

(l/graph "L25-020" r020)

(l/calculation "L25-020" 9 r020)

(l/note "L25.05")

(l/nav "L25.05")
