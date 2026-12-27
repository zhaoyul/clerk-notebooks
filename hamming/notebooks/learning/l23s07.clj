^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l23s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l23 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L23.07")

;; # 23.7 符号的使用规则

(l/overview "L23.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L23.07"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b041 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b041 "L23-041" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r041 (p/solve (nth m/models 10) @!b041))

(l/graph "L23-041" r041)

(l/calculation "L23-041" 10 r041)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b046 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b046 "L23-046" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r046 (p/solve (nth m/models 11) @!b046))

(l/graph "L23-046" r046)

(l/calculation "L23-046" 11 r046)

(p/prose material 7)

(l/note "L23.07")

(l/nav "L23.07")
