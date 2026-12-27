^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.06")

;; # 26.6 局部进步会把团队带到哪里

(l/overview "L26.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.06"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b028 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b028 "L26-028" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r028 (p/solve (nth m/models 9) @!b028))

(l/graph "L26-028" r028)

(l/calculation "L26-028" 9 r028)

(p/prose material 3)

(p/prose material 4)

(l/note "L26.06")

(l/nav "L26.06")
