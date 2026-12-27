^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l18s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l18 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L18.04")

;; # 18.4 慢计算、粗模型与矛盾证据

(l/overview "L18.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L18.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b023 "L18-023" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 6) @!b023))

(l/graph "L18-023" r023)

(l/calculation "L18-023" 6 r023)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b026 "L18-026" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 7) @!b026))

(l/graph "L18-026" r026)

(l/calculation "L18-026" 7 r026)

(p/prose material 6)

(l/note "L18.04")

(l/nav "L18.04")
