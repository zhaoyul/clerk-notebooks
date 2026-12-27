^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l20s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l20 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L20.04")

;; # 20.4 耦合, 反馈与灵敏度

(l/overview "L20.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L20.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b027 "L20-027" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 5) @!b027))

(l/graph "L20-027" r027)

(l/calculation "L20-027" 5 r027)

(p/prose material 3)

(l/source material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b030 "L20-030" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 6) @!b030))

(l/graph "L20-030" r030)

(l/calculation "L20-030" 6 r030)

(l/source material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b034 "L20-034" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 7) @!b034))

(l/graph "L20-034" r034)

(l/calculation "L20-034" 7 r034)

(p/prose material 10)

(p/prose material 11)

(l/note "L20.04")

(l/nav "L20.04")
