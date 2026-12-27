^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.03")

;; # 16.3 从带通系数到 Bessel 递推

(l/overview "L16.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.03"))

(p/prose material 0)

(p/equation material 1)

(p/equation material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b018 "L16-018" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 3) @!b018))

(l/graph "L16-018" r018)

(l/calculation "L16-018" 3 r018)

(l/source material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/prose material 9)

(p/equation material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b026 "L16-026" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 4) @!b026))

(l/graph "L16-026" r026)

(l/calculation "L16-026" 4 r026)

(p/prose material 11)

(l/note "L16.03")

(l/nav "L16.03")
