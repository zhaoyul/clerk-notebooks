^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l26s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l26 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L26.03")

;; # 26.3 不可能证明藏了哪些条件

(l/overview "L26.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L26.03"))

(p/prose material 0)

(l/source material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b009 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b009 "L26-009" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r009 (p/solve (nth m/models 3) @!b009))

(l/graph "L26-009" r009)

(l/calculation "L26-009" 3 r009)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b012 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b012 "L26-012" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r012 (p/solve (nth m/models 4) @!b012))

(l/graph "L26-012" r012)

(l/calculation "L26-012" 4 r012)

(p/prose material 5)

(l/note "L26.03")

(l/nav "L26.03")
