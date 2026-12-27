^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p08s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m08 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "8.3")

;; # 8.3 最大似然

(p/overview "8.3")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "8.3"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-3 (atom (p/initial (m/models "8.3"))))

(p/parameters #'!8-3 "8.3" (m/models "8.3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-3 (p/solve (m/models "8.3") @!8-3))

(p/graph "8.3" r8-3)

(p/calculation "8.3" r8-3)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-3-1 (atom (p/initial (m/models "8.3-1"))))

(p/parameters #'!8-3-1 "8.3-1" (m/models "8.3-1"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-3-1 (p/solve (m/models "8.3-1") @!8-3-1))

(p/graph "8.3-1" r8-3-1)

(p/calculation "8.3-1" r8-3-1)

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
(defonce !8-3-2 (atom (p/initial (m/models "8.3-2"))))

(p/parameters #'!8-3-2 "8.3-2" (m/models "8.3-2"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-3-2 (p/solve (m/models "8.3-2") @!8-3-2))

(p/graph "8.3-2" r8-3-2)

(p/calculation "8.3-2" r8-3-2)

(p/equation material 14)

(p/prose material 15)

(p/equation material 16)

(p/prose material 17)

(p/equation material 18)

(p/prose material 19)

(p/equation material 20)

(p/prose material 21)

(p/prose material 22)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !8-3-3 (atom (p/initial (m/models "8.3-3"))))

(p/parameters #'!8-3-3 "8.3-3" (m/models "8.3-3"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8-3-3 (p/solve (m/models "8.3-3") @!8-3-3))

(p/graph "8.3-3" r8-3-3)

(p/calculation "8.3-3" r8-3-3)

(p/prose material 23)

(p/equation material 24)

(p/prose material 25)

(p/note "8.3")

(p/nav "8.3")
