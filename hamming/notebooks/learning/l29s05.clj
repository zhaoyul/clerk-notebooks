^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.05")

;; # 29.5 早期筛选留下了谁

(l/overview "L29.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.05"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b014 "L29-014" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 6) @!b014))

(l/graph "L29-014" r014)

(l/calculation "L29-014" 6 r014)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b018 "L29-018" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 7) @!b018))

(l/graph "L29-018" r018)

(l/calculation "L29-018" 7 r018)

(l/note "L29.05")

(l/nav "L29.05")
