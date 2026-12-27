^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.03")

;; # 10.3 码字反转后的等待

(l/overview "L10.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.03"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b034 "L10-034" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 3) @!b034))

(l/graph "L10-034" r034)

(l/calculation "L10-034" 3 r034)

(l/note "L10.03")

(l/nav "L10.03")
