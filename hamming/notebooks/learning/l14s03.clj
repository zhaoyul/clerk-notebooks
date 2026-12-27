^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.03")

;; # 14.3 量化与频率折叠

(l/overview "L14.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.03"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b017 "L14-017" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 4) @!b017))

(l/graph "L14-017" r017)

(l/calculation "L14-017" 4 r017)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/prose material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b024 "L14-024" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 5) @!b024))

(l/graph "L14-024" r024)

(l/calculation "L14-024" 5 r024)

(l/note "L14.03")

(l/nav "L14.03")
