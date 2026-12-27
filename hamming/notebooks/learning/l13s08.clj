^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.08")

;; # 13.8 随机码本与球体积

(l/overview "L13.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.08"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b079 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b079 "L13-079" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r079 (p/solve (nth m/models 13) @!b079))

(l/graph "L13-079" r079)

(l/calculation "L13-079" 13 r079)

(p/prose material 7)

(p/prose material 8)

(p/equation material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b082 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b082 "L13-082" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r082 (p/solve (nth m/models 14) @!b082))

(l/graph "L13-082" r082)

(l/calculation "L13-082" 14 r082)

(p/prose material 10)

(l/note "L13.08")

(l/nav "L13.08")
