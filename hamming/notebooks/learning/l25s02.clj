^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.02")

;; # 25.2 谁来判断一个贡献

(l/overview "L25.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.02"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b007 "L25-007" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 2) @!b007))

(l/graph "L25-007" r007)

(l/calculation "L25-007" 2 r007)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b008 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b008 "L25-008" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r008 (p/solve (nth m/models 3) @!b008))

(l/graph "L25-008" r008)

(l/calculation "L25-008" 3 r008)

(l/note "L25.02")

(l/nav "L25.02")
