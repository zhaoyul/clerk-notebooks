^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l02s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l02 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L02.06")

;; # 2.6 从指数增长到饱和

(l/overview "L02.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L02.06"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(p/equation material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b016 "L02-016" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 9) @!b016))

(l/graph "L02-016" r016)

(l/calculation "L02-016" 9 r016)

(p/prose material 5)

(p/equation material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b018 "L02-018" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 10) @!b018))

(l/graph "L02-018" r018)

(l/calculation "L02-018" 10 r018)

(l/note "L02.06")

(l/nav "L02.06")
