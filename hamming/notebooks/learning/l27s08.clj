^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.08")

;; # 27.8 标价与成交价

(l/overview "L27.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.08"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 14))))

(l/parameters #'!b030 "L27-030" (nth m/models 14))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 14) @!b030))

(l/graph "L27-030" r030)

(l/calculation "L27-030" 14 r030)

(p/prose material 2)

(p/prose material 3)

(p/prose material 4)

(p/prose material 5)

(l/note "L27.08")

(l/nav "L27.08")
