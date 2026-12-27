^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.02")

;; # 28.2 放大器改好之后, 系统为什么失真

(l/overview "L28.02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.02"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 2))))

(l/parameters #'!b011 "L28-011" (nth m/models 2))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 2) @!b011))

(l/graph "L28-011" r011)

(l/calculation "L28-011" 2 r011)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b012 "L28-012" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 3) @!b012))

(l/graph "L28-012" r012)

(l/calculation "L28-012" 3 r012)

(l/note "L28.02")

(l/nav "L28.02")
