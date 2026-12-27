^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.03")

;; # 29.3 考试在测谁

(l/overview "L29.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b007 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b007 "L29-007" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r007 (p/solve (nth m/models 2) @!b007))

(l/graph "L29-007" r007)

(l/calculation "L29-007" 2 r007)

(p/prose material 1)

(l/source material 2)

(l/source material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b010 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b010 "L29-010" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r010 (p/solve (nth m/models 3) @!b010))

(l/graph "L29-010" r010)

(l/calculation "L29-010" 3 r010)

(l/note "L29.03")

(l/nav "L29.03")
