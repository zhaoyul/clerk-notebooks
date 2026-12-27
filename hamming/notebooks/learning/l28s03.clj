^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l28s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l28 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L28.03")

;; # 28.3 一门好课与一套好课程

(l/overview "L28.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L28.03"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b014 "L28-014" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 4) @!b014))

(l/graph "L28-014" r014)

(l/calculation "L28-014" 4 r014)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b016 "L28-016" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 5) @!b016))

(l/graph "L28-016" r016)

(l/calculation "L28-016" 5 r016)

(p/prose material 4)

(p/prose material 5)

(l/note "L28.03")

(l/nav "L28.03")
