^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l15s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l15 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L15.07")

;; # 15.7 Hann 窗与 Hamming 窗

(l/overview "L15.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L15.07"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b074 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b074 "L15-074" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r074 (p/solve (nth m/models 10) @!b074))

(l/graph "L15-074" r074)

(l/calculation "L15-074" 10 r074)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(l/source material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b080 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b080 "L15-080" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r080 (p/solve (nth m/models 11) @!b080))

(l/graph "L15-080" r080)

(l/calculation "L15-080" 11 r080)

(l/note "L15.07")

(l/nav "L15.07")
