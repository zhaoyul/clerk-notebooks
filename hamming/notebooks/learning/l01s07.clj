^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l01s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l01 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L01.07")

;; # 1.7 长期预测与复利

(l/overview "L01.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L01.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b043 "L01-043" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 11) @!b043))

(l/graph "L01-043" r043)

(l/calculation "L01-043" 11 r043)

(l/note "L01.07")

(l/nav "L01.07")
