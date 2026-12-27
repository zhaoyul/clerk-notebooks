^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.04")

;; # 13.4 伪概率和无噪声编码下界

(l/overview "L13.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.04"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b040 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b040 "L13-040" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r040 (p/solve (nth m/models 7) @!b040))

(l/graph "L13-040" r040)

(l/calculation "L13-040" 7 r040)

(l/note "L13.04")

(l/nav "L13.04")
