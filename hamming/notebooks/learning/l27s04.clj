^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.04")

;; # 27.4 独立测量能否复现置信区间

(l/overview "L27.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.04"))

(p/prose material 0)

(l/source material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b016 "L27-016" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 7) @!b016))

(l/graph "L27-016" r016)

(l/calculation "L27-016" 7 r016)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b019 "L27-019" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 8) @!b019))

(l/graph "L27-019" r019)

(l/calculation "L27-019" 8 r019)

(l/note "L27.04")

(l/nav "L27.04")
