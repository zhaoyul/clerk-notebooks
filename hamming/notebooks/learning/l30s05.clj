^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.05")

;; # 30.5 把缺少人手变成一个工具问题

(l/overview "L30.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b018 "L30-018" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 6) @!b018))

(l/graph "L30-018" r018)

(l/calculation "L30-018" 6 r018)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b019 "L30-019" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 7) @!b019))

(l/graph "L30-019" r019)

(l/calculation "L30-019" 7 r019)

(p/prose material 2)

(l/note "L30.05")

(l/nav "L30.05")
