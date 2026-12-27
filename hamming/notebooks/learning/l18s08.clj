^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.08")

;; # 18.8 模型也可能预设答案

(l/overview "L18.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.08"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b040 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b040 "L18-040" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r040 (p/solve (nth m/models 14) @!b040))

(l/graph "L18-040" r040)

(l/calculation "L18-040" 14 r040)

(l/note "L18.08")

(l/nav "L18.08")
