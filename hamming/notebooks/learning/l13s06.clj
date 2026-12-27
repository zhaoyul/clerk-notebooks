^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l13s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l13 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L13.06")

;; # 13.6 发送球和接收球

(l/overview "L13.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L13.06"))

(p/prose material 0)

(p/prose material 1)

(p/equation material 2)

(p/prose material 3)

(l/source material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b055 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b055 "L13-055" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r055 (p/solve (nth m/models 10) @!b055))

(l/graph "L13-055" r055)

(l/calculation "L13-055" 10 r055)

(l/source material 5)

(p/prose material 6)

(p/prose material 7)

(l/source material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b060 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b060 "L13-060" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r060 (p/solve (nth m/models 11) @!b060))

(l/graph "L13-060" r060)

(l/calculation "L13-060" 11 r060)

(l/note "L13.06")

(l/nav "L13.06")
