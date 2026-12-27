^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.02")

;; # 6.2 专家能说出自己知道的一切吗

(l/overview "L06.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b006 "L06-006" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 2) @!b006))

(l/graph "L06-006" r006)

(l/calculation "L06-006" 2 r006)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(l/note "L06.02")

(l/nav "L06.02")
