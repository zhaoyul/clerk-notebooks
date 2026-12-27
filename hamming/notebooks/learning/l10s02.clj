^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.02")

;; # 10.2 唯一解码与前缀树

(l/overview "L10.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b020 "L10-020" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 1) @!b020))

(l/graph "L10-020" r020)

(l/calculation "L10-020" 1 r020)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/equation material 13)

(p/prose material 14)

(p/prose material 15)

(l/source material 16)

(p/prose material 17)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b030 "L10-030" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 2) @!b030))

(l/graph "L10-030" r030)

(l/calculation "L10-030" 2 r030)

(p/prose material 18)

(l/note "L10.02")

(l/nav "L10.02")
