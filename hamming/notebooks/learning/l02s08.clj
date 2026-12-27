^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.08")

;; # 2.8 非对称增长的最大斜率

(l/overview "L02.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.08"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b031 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b031 "L02-031" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r031 (p/solve (nth m/models 13) @!b031))

(l/graph "L02-031" r031)

(l/calculation "L02-031" 13 r031)

(l/note "L02.08")

(l/nav "L02.08")
