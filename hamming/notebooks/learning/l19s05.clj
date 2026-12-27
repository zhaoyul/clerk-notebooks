^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.05")

;; # 19.5 简化的边界与验证数据

(l/overview "L19.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b022 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b022 "L19-022" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r022 (p/solve (nth m/models 8) @!b022))

(l/graph "L19-022" r022)

(l/calculation "L19-022" 8 r022)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b023 "L19-023" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 9) @!b023))

(l/graph "L19-023" r023)

(l/calculation "L19-023" 9 r023)

(l/note "L19.05")

(l/nav "L19.05")
