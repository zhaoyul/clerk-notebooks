^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l07s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l07 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L07.07")

;; # 7.7 现场机器人与棋局搜索

(l/overview "L07.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L07.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b037 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b037 "L07-037" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r037 (p/solve (nth m/models 13) @!b037))

(l/graph "L07-037" r037)

(l/calculation "L07-037" 13 r037)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b040 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b040 "L07-040" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r040 (p/solve (nth m/models 14) @!b040))

(l/graph "L07-040" r040)

(l/calculation "L07-040" 14 r040)

(p/prose material 6)

(l/note "L07.07")

(l/nav "L07.07")
