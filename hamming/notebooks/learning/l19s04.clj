^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.04")

;; # 19.4 合并数据改变了什么

(l/overview "L19.04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.04"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b019 (atom (p/initial (nth m/models 6))))

(l/parameters #'!b019 "L19-019" (nth m/models 6))

^{::clerk/visibility {:code :hide :result :hide}}
(def r019 (p/solve (nth m/models 6) @!b019))

(l/graph "L19-019" r019)

(l/calculation "L19-019" 6 r019)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b021 "L19-021" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 7) @!b021))

(l/graph "L19-021" r021)

(l/calculation "L19-021" 7 r021)

(l/note "L19.04")

(l/nav "L19.04")
