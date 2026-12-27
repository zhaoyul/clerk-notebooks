^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l12s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l12 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L12.03")

;; # 12.3 把错误位置写成二进制

(l/overview "L12.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L12.03"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b014 "L12-014" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 5) @!b014))

(l/graph "L12-014" r014)

(l/calculation "L12-014" 5 r014)

(p/prose material 2)

(l/source material 3)

(p/prose material 4)

(l/source material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b019 "L12-019" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 6) @!b019))

(l/graph "L12-019" r019)

(l/calculation "L12-019" 6 r019)

(l/note "L12.03")

(l/nav "L12.03")
