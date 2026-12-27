^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.11")

;; # 2.11 专用芯片的全部代价

(l/overview "L02.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.11"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 17))))

(l/parameters #'!b043 "L02-043" (nth m/models 17))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 17) @!b043))

(l/graph "L02-043" r043)

(l/calculation "L02-043" 17 r043)

(l/note "L02.11")

(l/nav "L02.11")
