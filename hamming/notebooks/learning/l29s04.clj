^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.04")

;; # 29.4 量表的动态范围与信息量

(l/overview "L29.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.04"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b011 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b011 "L29-011" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r011 (p/solve (nth m/models 4) @!b011))

(l/graph "L29-011" r011)

(l/calculation "L29-011" 4 r011)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b012 "L29-012" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 5) @!b012))

(l/graph "L29-012" r012)

(l/calculation "L29-012" 5 r012)

(l/note "L29.04")

(l/nav "L29.04")
