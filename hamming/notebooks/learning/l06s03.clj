^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.03")

;; # 6.3 把判断放到离问题近的地方

(l/overview "L06.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.03"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b012 "L06-012" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 3) @!b012))

(l/graph "L06-012" r012)

(l/calculation "L06-012" 3 r012)

(p/prose material 3)

(l/note "L06.03")

(l/nav "L06.03")
