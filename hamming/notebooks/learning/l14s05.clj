^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l14s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l14 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L14.05")

;; # 14.5 电话复用与非递归滤波

(l/overview "L14.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L14.05"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b034 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b034 "L14-034" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r034 (p/solve (nth m/models 9) @!b034))

(l/graph "L14-034" r034)

(l/calculation "L14-034" 9 r034)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(l/note "L14.05")

(l/nav "L14.05")
