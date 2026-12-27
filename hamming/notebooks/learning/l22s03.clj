^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l22s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l22 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L22.03")

;; # 22.3 程序化教材和反馈训练

(l/overview "L22.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L22.03"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b014 "L22-014" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 5) @!b014))

(l/graph "L22-014" r014)

(l/calculation "L22-014" 5 r014)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b015 "L22-015" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 6) @!b015))

(l/graph "L22-015" r015)

(l/calculation "L22-015" 6 r015)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b017 "L22-017" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 7) @!b017))

(l/graph "L22-017" r017)

(l/calculation "L22-017" 7 r017)

(l/note "L22.03")

(l/nav "L22.03")
