^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.06")

;; # 27.6 金流、持股与重复计算

(l/overview "L27.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b023 "L27-023" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 11) @!b023))

(l/graph "L27-023" r023)

(l/calculation "L27-023" 11 r023)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b024 "L27-024" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 12) @!b024))

(l/graph "L27-024" r024)

(l/calculation "L27-024" 12 r024)

(l/note "L27.06")

(l/nav "L27.06")
