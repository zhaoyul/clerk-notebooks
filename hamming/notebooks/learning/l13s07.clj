^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.07")

;; # 13.7 用事件并集控制解码错误

(l/overview "L13.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.07"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b070 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b070 "L13-070" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r070 (p/solve (nth m/models 12) @!b070))

(l/graph "L13-070" r070)

(l/calculation "L13-070" 12 r070)

(p/prose material 10)

(p/equation material 11)

(l/note "L13.07")

(l/nav "L13.07")
