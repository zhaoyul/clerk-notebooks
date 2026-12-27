^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.07")

;; # 24.7 成对测量与远距离关联

(l/overview "L24.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b023 "L24-023" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 9) @!b023))

(l/graph "L24-023" r023)

(l/calculation "L24-023" 9 r023)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b025 "L24-025" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 10) @!b025))

(l/graph "L24-025" r025)

(l/calculation "L24-025" 10 r025)

(p/prose material 3)

(l/note "L24.07")

(l/nav "L24.07")
