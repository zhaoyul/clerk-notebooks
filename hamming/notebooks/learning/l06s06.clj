^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l06s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l06 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L06.06")

;; # 6.6 为什么用棋局检验程序

(l/overview "L06.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L06.06"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b026 "L06-026" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 7) @!b026))

(l/graph "L06-026" r026)

(l/calculation "L06-026" 7 r026)

(l/note "L06.06")

(l/nav "L06.06")
