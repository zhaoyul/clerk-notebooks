^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.05")

;; # 13.5 二元信道的容量

(l/overview "L13.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.05"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b046 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b046 "L13-046" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r046 (p/solve (nth m/models 8) @!b046))

(l/graph "L13-046" r046)

(l/calculation "L13-046" 8 r046)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b050 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b050 "L13-050" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r050 (p/solve (nth m/models 9) @!b050))

(l/graph "L13-050" r050)

(l/calculation "L13-050" 9 r050)

(l/note "L13.05")

(l/nav "L13.05")
