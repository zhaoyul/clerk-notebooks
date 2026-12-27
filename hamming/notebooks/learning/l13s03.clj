^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.03")

;; # 13.3 Gibbs 不等式和最大熵

(l/overview "L13.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.03"))

(p/prose material 0)

(p/equation material 1)

(l/source material 2)

(p/prose material 3)

(p/equation material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b026 "L13-026" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 4) @!b026))

(l/graph "L13-026" r026)

(l/calculation "L13-026" 4 r026)

(p/prose material 5)

(p/equation material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b028 "L13-028" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 5) @!b028))

(l/graph "L13-028" r028)

(l/calculation "L13-028" 5 r028)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b031 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b031 "L13-031" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r031 (p/solve (nth m/models 6) @!b031))

(l/graph "L13-031" r031)

(l/calculation "L13-031" 6 r031)

(l/note "L13.03")

(l/nav "L13.03")
