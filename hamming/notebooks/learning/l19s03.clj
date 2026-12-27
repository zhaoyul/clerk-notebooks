^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.03")

;; # 19.3 网球演示需要多少验证

(l/overview "L19.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.03"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b015 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b015 "L19-015" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r015 (p/solve (nth m/models 3) @!b015))

(l/graph "L19-015" r015)

(l/calculation "L19-015" 3 r015)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b016 "L19-016" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 4) @!b016))

(l/graph "L19-016" r016)

(l/calculation "L19-016" 4 r016)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b018 (atom (p/initial (nth m/models 5))))

(l/parameters #'!b018 "L19-018" (nth m/models 5))

^{::clerk/visibility {:code :hide :result :hide}}
(def r018 (p/solve (nth m/models 5) @!b018))

(l/graph "L19-018" r018)

(l/calculation "L19-018" 5 r018)

(l/note "L19.03")

(l/nav "L19.03")
