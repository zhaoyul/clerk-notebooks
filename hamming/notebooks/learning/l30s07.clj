^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.07")

;; # 30.7 星期五下午的思考时间

(l/overview "L30.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.07"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b023 "L30-023" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 9) @!b023))

(l/graph "L30-023" r023)

(l/calculation "L30-023" 9 r023)

(p/prose material 1)

(l/note "L30.07")

(l/nav "L30.07")
