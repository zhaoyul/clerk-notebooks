^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.03")

;; # 1.3 信封背面的估算

(l/overview "L01.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b014 "L01-014" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 3) @!b014))

(l/graph "L01-014" r014)

(l/calculation "L01-014" 3 r014)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b018 "L01-018" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 4) @!b018))

(l/graph "L01-018" r018)

(l/calculation "L01-018" 4 r018)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b021 "L01-021" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 5) @!b021))

(l/graph "L01-021" r021)

(l/calculation "L01-021" 5 r021)

(l/note "L01.03")

(l/nav "L01.03")
