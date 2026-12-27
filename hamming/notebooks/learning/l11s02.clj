^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.02")

;; # 11.2 五符号的两种 Huffman 树

(l/overview "L11.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.02"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b015 "L11-015" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 1) @!b015))

(l/graph "L11-015" r015)

(l/calculation "L11-015" 1 r015)

(l/source material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(l/source material 6)

(l/source material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b021 "L11-021" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 2) @!b021))

(l/graph "L11-021" r021)

(l/calculation "L11-021" 2 r021)

(l/note "L11.02")

(l/nav "L11.02")
