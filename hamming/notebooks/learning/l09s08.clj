^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.08")

;; # 9.8 中心球何时穿出立方体

(l/overview "L09.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.08"))

(l/source material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b100 (atom (p/initial (nth m/models 15))))

(l/parameters #'!b100 "L09-100" (nth m/models 15))

^{::clerk/visibility {:code :hide :result :hide}}
(def r100 (p/solve (nth m/models 15) @!b100))

(l/graph "L09-100" r100)

(l/calculation "L09-100" 15 r100)

(p/prose material 12)

(l/note "L09.08")

(l/nav "L09.08")
