^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.03")

;; # 2.3 机械化会改变产品

(l/overview "L02.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b006 "L02-006" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 3) @!b006))

(l/graph "L02-006" r006)

(l/calculation "L02-006" 3 r006)

(l/note "L02.03")

(l/nav "L02.03")
