^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.03")

;; # 3.3 从打孔卡到存储程序

(l/overview "L03.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b013 "L03-013" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 4) @!b013))

(l/graph "L03-013" r013)

(l/calculation "L03-013" 4 r013)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b017 "L03-017" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 5) @!b017))

(l/graph "L03-017" r017)

(l/calculation "L03-017" 5 r017)

(p/prose material 5)

(p/prose material 6)

(p/prose material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b020 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b020 "L03-020" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r020 (p/solve (nth m/models 6) @!b020))

(l/graph "L03-020" r020)

(l/calculation "L03-020" 6 r020)

(l/note "L03.03")

(l/nav "L03.03")
