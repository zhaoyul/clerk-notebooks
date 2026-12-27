^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.01")

;; # 29.1 短期账面与长期选择

(l/overview "L29.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.01"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b002 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b002 "L29-002" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r002 (p/solve (nth m/models 0) @!b002))

(l/graph "L29-002" r002)

(l/calculation "L29-002" 0 r002)

(l/note "L29.01")

(l/nav "L29.01")
