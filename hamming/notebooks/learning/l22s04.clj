^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l22s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l22 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L22.04")

;; # 22.4 减轻难度是否改变了目标

(l/overview "L22.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L22.04"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b019 "L22-019" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 8) @!b019))

(l/graph "L22-019" r019)

(l/calculation "L22-019" 8 r019)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b023 "L22-023" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 9) @!b023))

(l/graph "L22-023" r023)

(l/calculation "L22-023" 9 r023)

(l/note "L22.04")

(l/nav "L22.04")
