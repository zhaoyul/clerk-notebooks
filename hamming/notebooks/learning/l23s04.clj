^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.04")

;; # 23.4 所有三角形都等腰吗

(l/overview "L23.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.04"))

(l/source material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b023 "L23-023" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 5) @!b023))

(l/graph "L23-023" r023)

(l/calculation "L23-023" 5 r023)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b026 "L23-026" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 6) @!b026))

(l/graph "L23-026" r026)

(l/calculation "L23-026" 6 r026)

(l/note "L23.04")

(l/nav "L23.04")
