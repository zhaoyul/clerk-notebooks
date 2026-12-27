^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.11")

;; # 13.11 测量工具怎样影响结论

(l/overview "L13.11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.11"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b096 (atom (p/initial (nth m/models 18))))

(l/parameters #'!b096 "L13-096" (nth m/models 18))

^{::clerk/visibility {:code :hide :result :hide}}
(def r096 (p/solve (nth m/models 18) @!b096))

(l/graph "L13-096" r096)

(l/calculation "L13-096" 18 r096)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b098 (atom (p/initial (nth m/models 19))))

(l/parameters #'!b098 "L13-098" (nth m/models 19))

^{::clerk/visibility {:code :hide :result :hide}}
(def r098 (p/solve (nth m/models 19) @!b098))

(l/graph "L13-098" r098)

(l/calculation "L13-098" 19 r098)

(l/note "L13.11")

(l/nav "L13.11")
