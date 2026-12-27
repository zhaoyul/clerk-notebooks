^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l10s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l10 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L10.06")

;; # 10.6 可行码长、逗号码与构造

(l/overview "L10.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L10.06"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b073 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b073 "L10-073" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r073 (p/solve (nth m/models 9) @!b073))

(l/graph "L10-073" r073)

(l/calculation "L10-073" 9 r073)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b078 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b078 "L10-078" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r078 (p/solve (nth m/models 10) @!b078))

(l/graph "L10-078" r078)

(l/calculation "L10-078" 10 r078)

(p/prose material 10)

(p/prose material 11)

(p/equation material 12)

(p/prose material 13)

(p/equation material 14)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b083 (atom (p/initial (nth m/models 11))))

(l/parameters #'!b083 "L10-083" (nth m/models 11))

^{::clerk/visibility {:code :hide :result :hide}}
(def r083 (p/solve (nth m/models 11) @!b083))

(l/graph "L10-083" r083)

(l/calculation "L10-083" 11 r083)

(l/note "L10.06")

(l/nav "L10.06")
