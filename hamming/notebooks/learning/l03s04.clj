^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.04")

;; # 3.4 把运算速度换算成人的时间

(l/overview "L03.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.04"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b022 "L03-022" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 7) @!b022))

(l/graph "L03-022" r022)

(l/calculation "L03-022" 7 r022)

(p/prose material 2)

(p/prose material 3)

(l/source material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b026 "L03-026" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 8) @!b026))

(l/graph "L03-026" r026)

(l/calculation "L03-026" 8 r026)

(l/note "L03.04")

(l/nav "L03.04")
