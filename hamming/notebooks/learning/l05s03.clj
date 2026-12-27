^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.03")

;; # 5.3 批量生产不同的产品

(l/overview "L05.03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.03"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b013 (atom (p/initial (nth m/models 3))))

(l/parameters #'!b013 "L05-013" (nth m/models 3))

^{::clerk/visibility {:code :hide :result :hide}}
(def r013 (p/solve (nth m/models 3) @!b013))

(l/graph "L05-013" r013)

(l/calculation "L05-013" 3 r013)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b014 (atom (p/initial (nth m/models 4))))

(l/parameters #'!b014 "L05-014" (nth m/models 4))

^{::clerk/visibility {:code :hide :result :hide}}
(def r014 (p/solve (nth m/models 4) @!b014))

(l/graph "L05-014" r014)

(l/calculation "L05-014" 4 r014)

(p/prose material 2)

(l/note "L05.03")

(l/nav "L05.03")
