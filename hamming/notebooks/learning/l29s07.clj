^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.07")

;; # 29.7 当人们开始适应考核

(l/overview "L29.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b024 "L29-024" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 9) @!b024))

(l/graph "L29-024" r024)

(l/calculation "L29-024" 9 r024)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b025 "L29-025" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 10) @!b025))

(l/graph "L29-025" r025)

(l/calculation "L29-025" 10 r025)

(p/prose material 2)

(p/prose material 3)

(l/note "L29.07")

(l/nav "L29.07")
