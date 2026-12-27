^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.07")

;; # 10.7 听到的消息与说出的消息

(l/overview "L10.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.07"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b085 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b085 "L10-085" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r085 (p/solve (nth m/models 12) @!b085))

(l/graph "L10-085" r085)

(l/calculation "L10-085" 12 r085)

(l/note "L10.07")

(l/nav "L10.07")
