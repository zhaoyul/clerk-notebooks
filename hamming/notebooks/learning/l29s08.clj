^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l29s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l29 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L29.08")

;; # 29.8 层层上报与跨季挪用

(l/overview "L29.08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L29.08"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b029 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b029 "L29-029" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r029 (p/solve (nth m/models 11) @!b029))

(l/graph "L29-029" r029)

(l/calculation "L29-029" 11 r029)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b030 "L29-030" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 12) @!b030))

(l/graph "L29-030" r030)

(l/calculation "L29-030" 12 r030)

(l/note "L29.08")

(l/nav "L29.08")
