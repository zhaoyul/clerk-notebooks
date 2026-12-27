^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.08")

;; # 1.8 历史给了我们多少选择

(l/overview "L01.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.08"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b048 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b048 "L01-048" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r048 (p/solve (nth m/models 12) @!b048))

(l/graph "L01-048" r048)

(l/calculation "L01-048" 12 r048)

(p/prose material 5)

(p/prose material 6)

(l/note "L01.08")

(l/nav "L01.08")
