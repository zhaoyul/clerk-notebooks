^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.10")

;; # 2.10 信息的表示

(p/overview "2.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.10"))

(p/prose material 0)

(p/equation material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-10 (atom (p/initial (m/models "2.10"))))

(p/parameters #'!2-10 "2.10" (m/models "2.10"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-10 (p/solve (m/models "2.10") @!2-10))

(p/graph "2.10" r2-10)

(p/calculation "2.10" r2-10)

(p/prose material 3)

(p/equation material 4)

(p/prose material 5)

(p/equation material 6)

(p/prose material 7)

(p/equation material 8)

(p/prose material 9)

(p/prose material 10)

(p/note "2.10")

(p/nav "2.10")
