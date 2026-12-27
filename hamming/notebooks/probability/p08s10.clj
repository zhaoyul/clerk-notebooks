^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.10")

;; # 8.10 主观概率

(p/overview "8.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.10"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-10 (atom (p/initial (m/models "8.10"))))

(p/parameters #'!8-10 "8.10" (m/models "8.10"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-10 (p/solve (m/models "8.10") @!8-10))

(p/graph "8.10" r8-10)

(p/calculation "8.10" r8-10)

(p/prose material 1)

(p/note "8.10")

(p/nav "8.10")
