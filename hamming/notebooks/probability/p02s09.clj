^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p02s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m02 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "2.9")

;; # 2.9 概率的统计赋值

(p/overview "2.9")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "2.9"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-9 (atom (p/initial (m/models "2.9"))))

(p/parameters #'!2-9 "2.9" (m/models "2.9"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-9 (p/solve (m/models "2.9") @!2-9))

(p/graph "2.9" r2-9)

(p/calculation "2.9" r2-9)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-9-1 (atom (p/initial (m/models "2.9-1"))))

(p/parameters #'!2-9-1 "2.9-1" (m/models "2.9-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-9-1 (p/solve (m/models "2.9-1") @!2-9-1))

(p/graph "2.9-1" r2-9-1)

(p/calculation "2.9-1" r2-9-1)

(p/prose material 2)

(p/equation material 3)

(p/prose material 4)

(p/equation material 5)

(p/prose material 6)

(p/equation material 7)

(p/prose material 8)

(p/equation material 9)

(p/prose material 10)

(p/equation material 11)

(p/prose material 12)

(p/prose material 13)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !2-9-2 (atom (p/initial (m/models "2.9-2"))))

(p/parameters #'!2-9-2 "2.9-2" (m/models "2.9-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2-9-2 (p/solve (m/models "2.9-2") @!2-9-2))

(p/graph "2.9-2" r2-9-2)

(p/calculation "2.9-2" r2-9-2)

(p/prose material 14)

(p/equation material 15)

(p/prose material 16)

(p/equation material 17)

(p/prose material 18)

(p/equation material 19)

(p/prose material 20)

(p/equation material 21)

(p/prose material 22)

(p/prose material 23)

(p/equation material 24)

(p/prose material 25)

(p/equation material 26)

(p/prose material 27)

(p/note "2.9")

(p/nav "2.9")
