^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l21s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l21 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L21.06")

;; # 21.6 从楼宇到芯片互连

(l/overview "L21.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L21.06"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b021 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b021 "L21-021" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r021 (p/solve (nth m/models 10) @!b021))

(l/graph "L21-021" r021)

(l/calculation "L21-021" 10 r021)

(p/prose material 1)

(p/prose material 2)

(l/source material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b024 "L21-024" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 11) @!b024))

(l/graph "L21-024" r024)

(l/calculation "L21-024" 11 r024)

(l/source material 4)

(p/prose material 5)

(p/prose material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b027 "L21-027" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 12) @!b027))

(l/graph "L21-027" r027)

(l/calculation "L21-027" 12 r027)

(l/note "L21.06")

(l/nav "L21.06")
