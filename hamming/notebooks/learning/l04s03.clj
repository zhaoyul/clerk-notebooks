^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l04s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l04 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L04.03")

;; # 4.3 FORTRAN 和监督程序

(l/overview "L04.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L04.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b016 "L04-016" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 6) @!b016))

(l/graph "L04-016" r016)

(l/calculation "L04-016" 6 r016)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b017 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b017 "L04-017" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r017 (p/solve (nth m/models 7) @!b017))

(l/graph "L04-017" r017)

(l/calculation "L04-017" 7 r017)

(p/prose material 4)

(l/note "L04.03")

(l/nav "L04.03")
