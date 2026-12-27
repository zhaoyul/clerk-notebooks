^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.10")

;; # 13.10 存在性和实现成本

(l/overview "L13.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.10"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b091 (atom (p/initial (nth m/models 16))))

(l/parameters #'!b091 "L13-091" (nth m/models 16))

^{::clerk/visibility {:code :hide :result :hide}}
(def r091 (p/solve (nth m/models 16) @!b091))

(l/graph "L13-091" r091)

(l/calculation "L13-091" 16 r091)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b093 (atom (p/initial (nth m/models 17))))

(l/parameters #'!b093 "L13-093" (nth m/models 17))

^{::clerk/visibility {:code :hide :result :hide}}
(def r093 (p/solve (nth m/models 17) @!b093))

(l/graph "L13-093" r093)

(l/calculation "L13-093" 17 r093)

(p/prose material 4)

(l/note "L13.10")

(l/nav "L13.10")
