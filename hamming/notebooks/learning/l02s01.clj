^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.01")

;; # 2.1 跨大陆电话的放大与再生

(l/overview "L02.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b003 "L02-003" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 0) @!b003))

(l/graph "L02-003" r003)

(l/calculation "L02-003" 0 r003)

(l/note "L02.01")

(l/nav "L02.01")
