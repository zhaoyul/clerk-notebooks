^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l05s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l05 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L05.06")

;; # 5.6 该冻结数据还是实时更新

(l/overview "L05.06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L05.06"))

(p/prose material 0)

(p/prose material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b023 (atom (p/initial (nth m/models 8))))

(l/parameters #'!b023 "L05-023" (nth m/models 8))

^{::clerk/visibility {:code :hide :result :hide}}
(def r023 (p/solve (nth m/models 8) @!b023))

(l/graph "L05-023" r023)

(l/calculation "L05-023" 8 r023)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b025 (atom (p/initial (nth m/models 9))))

(l/parameters #'!b025 "L05-025" (nth m/models 9))

^{::clerk/visibility {:code :hide :result :hide}}
(def r025 (p/solve (nth m/models 9) @!b025))

(l/graph "L05-025" r025)

(l/calculation "L05-025" 9 r025)

(p/prose material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b026 (atom (p/initial (nth m/models 10))))

(l/parameters #'!b026 "L05-026" (nth m/models 10))

^{::clerk/visibility {:code :hide :result :hide}}
(def r026 (p/solve (nth m/models 10) @!b026))

(l/graph "L05-026" r026)

(l/calculation "L05-026" 10 r026)

(l/note "L05.06")

(l/nav "L05.06")
