^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l09s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l09 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L09.05")

;; # 9.5 从高斯积分求球体积

(l/overview "L09.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L09.05"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b056 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b056 "L09-056" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r056 (p/solve (nth m/models 8) @!b056))

(l/graph "L09-056" r056)

(l/calculation "L09-056" 8 r056)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/equation material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(l/source material 14)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b064 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b064 "L09-064" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r064 (p/solve (nth m/models 9) @!b064))

(l/graph "L09-064" r064)

(l/calculation "L09-064" 9 r064)

(p/prose material 15)

(p/equation material 16)

(p/prose material 17)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b067 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b067 "L09-067" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r067 (p/solve (nth m/models 10) @!b067))

(l/graph "L09-067" r067)

(l/calculation "L09-067" 10 r067)

(l/note "L09.05")

(l/nav "L09.05")
