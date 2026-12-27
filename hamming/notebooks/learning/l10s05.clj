^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.05")

;; # 10.5 Kraft 不等式与 McMillan 证明

(l/overview "L10.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.05"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(l/source material 3)

(p/prose material 4)

(p/equation material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b060 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b060 "L10-060" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r060 (p/solve (nth m/models 7) @!b060))

(l/graph "L10-060" r060)

(l/calculation "L10-060" 7 r060)

(p/prose material 6)

(p/prose material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b067 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b067 "L10-067" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r067 (p/solve (nth m/models 8) @!b067))

(l/graph "L10-067" r067)

(l/calculation "L10-067" 8 r067)

(p/prose material 13)

(l/note "L10.05")

(l/nav "L10.05")
