^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l11s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l11 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L11.03")

;; # 11.3 八个频数和编码代价

(l/overview "L11.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L11.03"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b025 "L11-025" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 3) @!b025))

(l/graph "L11-025" r025)

(l/calculation "L11-025" 3 r025)

(p/prose material 4)

(l/source material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b027 "L11-027" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 4) @!b027))

(l/graph "L11-027" r027)

(l/calculation "L11-027" 4 r027)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b028 "L11-028" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 5) @!b028))

(l/graph "L11-028" r028)

(l/calculation "L11-028" 5 r028)

(p/prose material 7)

(l/note "L11.03")

(l/nav "L11.03")
