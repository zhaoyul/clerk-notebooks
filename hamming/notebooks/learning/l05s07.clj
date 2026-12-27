^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.07")

;; # 5.7 通用器件承担专门任务

(l/overview "L05.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b030 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b030 "L05-030" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r030 (p/solve (nth m/models 11) @!b030))

(l/graph "L05-030" r030)

(l/calculation "L05-030" 11 r030)

(l/note "L05.07")

(l/nav "L05.07")
