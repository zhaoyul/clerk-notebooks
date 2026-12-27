^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l30s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l30 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L30.08")

;; # 30.8 保留怀疑和一张待解题单

(l/overview "L30.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L30.08"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b025 "L30-025" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 10) @!b025))

(l/graph "L30-025" r025)

(l/calculation "L30-025" 10 r025)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b026 "L30-026" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 11) @!b026))

(l/graph "L30-026" r026)

(l/calculation "L30-026" 11 r026)

(l/note "L30.08")

(l/nav "L30.08")
