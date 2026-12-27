^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.03")

;; # 17.3 校正公式与有限回声

(l/overview "L17.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.03"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b017 "L17-017" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 3) @!b017))

(l/graph "L17-017" r017)

(l/calculation "L17-017" 3 r017)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b018 "L17-018" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 4) @!b018))

(l/graph "L17-018" r018)

(l/calculation "L17-018" 4 r018)

(p/prose material 4)

(l/note "L17.03")

(l/nav "L17.03")
