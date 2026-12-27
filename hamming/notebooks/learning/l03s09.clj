^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.09")

;; # 3.9 位模式与它的意义

(l/overview "L03.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.09"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b050 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b050 "L03-050" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r050 (p/solve (nth m/models 16) @!b050))

(l/graph "L03-050" r050)

(l/calculation "L03-050" 16 r050)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(l/note "L03.09")

(l/nav "L03.09")
