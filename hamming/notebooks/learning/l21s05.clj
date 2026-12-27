^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l21s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l21 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L21.05")

;; # 21.5 卫星与跨洋链路

(l/overview "L21.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L21.05"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b019 "L21-019" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 9) @!b019))

(l/graph "L21-019" r019)

(l/calculation "L21-019" 9 r019)

(p/prose material 2)

(l/note "L21.05")

(l/nav "L21.05")
