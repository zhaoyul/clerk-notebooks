^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.05")

;; # 3.5 信号延迟与热约束

(l/overview "L03.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.05"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b027 "L03-027" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 9) @!b027))

(l/graph "L03-027" r027)

(l/calculation "L03-027" 9 r027)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b029 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b029 "L03-029" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r029 (p/solve (nth m/models 10) @!b029))

(l/graph "L03-029" r029)

(l/calculation "L03-029" 10 r029)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b030 "L03-030" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 11) @!b030))

(l/graph "L03-030" r030)

(l/calculation "L03-030" 11 r030)

(l/note "L03.05")

(l/nav "L03.05")
