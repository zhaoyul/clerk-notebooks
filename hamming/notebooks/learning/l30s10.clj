^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.10")

;; # 30.10 使别人能够理解并使用成果

(l/overview "L30.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.10"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b032 "L30-032" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 13) @!b032))

(l/graph "L30-032" r032)

(l/calculation "L30-032" 13 r032)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b034 "L30-034" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 14) @!b034))

(l/graph "L30-034" r034)

(l/calculation "L30-034" 14 r034)

(l/note "L30.10")

(l/nav "L30.10")
