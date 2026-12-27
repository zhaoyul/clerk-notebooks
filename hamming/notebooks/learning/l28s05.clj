^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.05")

;; # 28.5 为变更和过载留出空间

(l/overview "L28.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b024 "L28-024" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 7) @!b024))

(l/graph "L28-024" r024)

(l/calculation "L28-024" 7 r024)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b030 "L28-030" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 8) @!b030))

(l/graph "L28-030" r030)

(l/calculation "L28-030" 8 r030)

(l/note "L28.05")

(l/nav "L28.05")
