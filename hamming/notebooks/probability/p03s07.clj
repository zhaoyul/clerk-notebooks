^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p03s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m03 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "3.7")

;; # 3.7 对"公平游戏"概念的批判

(p/overview "3.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "3.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !3-7 (atom (p/initial (m/models "3.7"))))

(p/parameters #'!3-7 "3.7" (m/models "3.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3-7 (p/solve (m/models "3.7") @!3-7))

(p/graph "3.7" r3-7)

(p/calculation "3.7" r3-7)

(p/prose material 1)

(p/note "3.7")

(p/nav "3.7")
