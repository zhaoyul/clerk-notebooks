^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.03")

;; # 7.3 从采样到合成和剪辑

(l/overview "L07.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b013 "L07-013" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 3) @!b013))

(l/graph "L07-013" r013)

(l/calculation "L07-013" 3 r013)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b015 "L07-015" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 4) @!b015))

(l/graph "L07-015" r015)

(l/calculation "L07-015" 4 r015)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b017 "L07-017" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 5) @!b017))

(l/graph "L07-017" r017)

(l/calculation "L07-017" 5 r017)

(p/prose material 5)

(l/note "L07.03")

(l/nav "L07.03")
