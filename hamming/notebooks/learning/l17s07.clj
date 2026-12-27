^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.07")

;; # 17.7 分辨率和观察工具

(l/overview "L17.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b034 "L17-034" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 10) @!b034))

(l/graph "L17-034" r034)

(l/calculation "L17-034" 10 r034)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b035 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b035 "L17-035" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r035 (p/solve (nth m/models 11) @!b035))

(l/graph "L17-035" r035)

(l/calculation "L17-035" 11 r035)

(p/prose material 2)

(l/note "L17.07")

(l/nav "L17.07")
