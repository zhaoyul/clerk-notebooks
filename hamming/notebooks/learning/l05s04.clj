^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.04")

;; # 5.4 不断接替的应用需求

(l/overview "L05.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.04"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b018 "L05-018" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 5) @!b018))

(l/graph "L05-018" r018)

(l/calculation "L05-018" 5 r018)

(p/prose material 3)

(l/note "L05.04")

(l/nav "L05.04")
