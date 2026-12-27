^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.04")

;; # 6.4 定义与可检验的行为

(l/overview "L06.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.04"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b015 "L06-015" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 4) @!b015))

(l/graph "L06-015" r015)

(l/calculation "L06-015" 4 r015)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b017 "L06-017" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 5) @!b017))

(l/graph "L06-017" r017)

(l/calculation "L06-017" 5 r017)

(l/note "L06.04")

(l/nav "L06.04")
