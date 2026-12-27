^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l24s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l24 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L24.05")

;; # 24.5 波包、傅里叶变换与测不准关系

(l/overview "L24.05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L24.05"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b016 (atom (p/initial (nth m/models 7))))

(l/parameters #'!b016 "L24-016" (nth m/models 7))

^{::clerk/visibility {:code :hide :result :hide}}
(def r016 (p/solve (nth m/models 7) @!b016))

(l/graph "L24-016" r016)

(l/calculation "L24-016" 7 r016)

(l/note "L24.05")

(l/nav "L24.05")
