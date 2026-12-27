^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l16s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l16 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L16.06")

;; # 16.6 有限记录的功率谱

(l/overview "L16.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L16.06"))

(p/prose material 0)

(p/prose material 1)

(l/source material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b043 "L16-043" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 10) @!b043))

(l/graph "L16-043" r043)

(l/calculation "L16-043" 10 r043)

(l/note "L16.06")

(l/nav "L16.06")
