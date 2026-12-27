^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.04")

;; # 30.4 名望、开门与研究条件

(l/overview "L30.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.04"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b016 "L30-016" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 4) @!b016))

(l/graph "L30-016" r016)

(l/calculation "L30-016" 4 r016)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b017 "L30-017" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 5) @!b017))

(l/graph "L30-017" r017)

(l/calculation "L30-017" 5 r017)

(l/note "L30.04")

(l/nav "L30.04")
