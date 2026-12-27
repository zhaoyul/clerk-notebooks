^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.06")

;; # 19.6 反馈行为和多种情景

(l/overview "L19.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.06"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b024 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b024 "L19-024" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r024 (p/solve (nth m/models 10) @!b024))

(l/graph "L19-024" r024)

(l/calculation "L19-024" 10 r024)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b026 "L19-026" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 11) @!b026))

(l/graph "L19-026" r026)

(l/calculation "L19-026" 11 r026)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b027 (atom (p/initial (nth m/models 12))))

(l/parameters #'!b027 "L19-027" (nth m/models 12))

^{::clerk/visibility {:code :hide :result :hide}}
(def r027 (p/solve (nth m/models 12) @!b027))

(l/graph "L19-027" r027)

(l/calculation "L19-027" 12 r027)

(l/note "L19.06")

(l/nav "L19.06")
