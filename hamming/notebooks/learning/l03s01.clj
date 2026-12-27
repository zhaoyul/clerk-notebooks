^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l03s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l03 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L03.01")

;; # 3.1 计数器, 对数尺与模拟积分

(l/overview "L03.01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L03.01"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b003 (atom (p/initial (nth m/models 0))))

(l/parameters #'!b003 "L03-003" (nth m/models 0))

^{::clerk/visibility {:code :hide :result :hide}}
(def r003 (p/solve (nth m/models 0) @!b003))

(l/graph "L03-003" r003)

(l/calculation "L03-003" 0 r003)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b006 (atom (p/initial (nth m/models 1))))

(l/parameters #'!b006 "L03-006" (nth m/models 1))

^{::clerk/visibility {:code :hide :result :hide}}
(def r006 (p/solve (nth m/models 1) @!b006))

(l/graph "L03-006" r006)

(l/calculation "L03-006" 1 r006)

(l/note "L03.01")

(l/nav "L03.01")
