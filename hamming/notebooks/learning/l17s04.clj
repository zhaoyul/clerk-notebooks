^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l17s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l17 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L17.04")

;; # 17.4 256 道计数谱的求导

(l/overview "L17.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L17.04"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b023 "L17-023" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 5) @!b023))

(l/graph "L17-023" r023)

(l/calculation "L17-023" 5 r023)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b024 "L17-024" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 6) @!b024))

(l/graph "L17-024" r024)

(l/calculation "L17-024" 6 r024)

(l/note "L17.04")

(l/nav "L17.04")
