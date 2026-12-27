^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.08")

;; # 6.8 必胜, 阻挡与双重威胁

(l/overview "L06.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.08"))

(p/prose material 0)

(p/prose material 1)

(l/source material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b032 "L06-032" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 9) @!b032))

(l/graph "L06-032" r032)

(l/calculation "L06-032" 9 r032)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b034 "L06-034" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 10) @!b034))

(l/graph "L06-034" r034)

(l/calculation "L06-034" 10 r034)

(l/note "L06.08")

(l/nav "L06.08")
