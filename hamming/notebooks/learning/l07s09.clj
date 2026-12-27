^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.09")

;; # 7.9 怎样算是在思考

(l/overview "L07.09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.09"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b050 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b050 "L07-050" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r050 (p/solve (nth m/models 16) @!b050))

(l/graph "L07-050" r050)

(l/calculation "L07-050" 16 r050)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

(l/note "L07.09")

(l/nav "L07.09")
