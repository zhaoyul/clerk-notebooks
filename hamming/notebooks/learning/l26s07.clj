^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.07")

;; # 26.7 成功经验的保质期

(l/overview "L26.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b031 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b031 "L26-031" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r031 (p/solve (nth m/models 10) @!b031))

(l/graph "L26-031" r031)

(l/calculation "L26-031" 10 r031)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b032 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b032 "L26-032" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r032 (p/solve (nth m/models 11) @!b032))

(l/graph "L26-032" r032)

(l/calculation "L26-032" 11 r032)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(l/note "L26.07")

(l/nav "L26.07")
