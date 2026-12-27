^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l25s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l25 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L25.03")

;; # 25.3 从准备到试错

(l/overview "L25.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L25.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b012 "L25-012" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 4) @!b012))

(l/graph "L25-012" r012)

(l/calculation "L25-012" 4 r012)

(p/prose material 4)

(p/prose material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b014 "L25-014" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 5) @!b014))

(l/graph "L25-014" r014)

(l/calculation "L25-014" 5 r014)

(l/note "L25.03")

(l/nav "L25.03")
