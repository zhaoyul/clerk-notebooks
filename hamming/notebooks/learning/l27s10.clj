^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l27s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l27 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L27.10")

;; # 27.10 观察者、匿名回答与抽样框

(l/overview "L27.10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L27.10"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b042 (atom (p/initial (nth m/models 18))))

(l/parameters #'!b042 "L27-042" (nth m/models 18))

^{::clerk/visibility {:code :hide :result :hide}}
(def r042 (p/solve (nth m/models 18) @!b042))

(l/graph "L27-042" r042)

(l/calculation "L27-042" 18 r042)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b043 (atom (p/initial (nth m/models 19))))

(l/parameters #'!b043 "L27-043" (nth m/models 19))

^{::clerk/visibility {:code :hide :result :hide}}
(def r043 (p/solve (nth m/models 19) @!b043))

(l/graph "L27-043" r043)

(l/calculation "L27-043" 19 r043)

(p/prose material 4)

(p/prose material 5)

(l/note "L27.10")

(l/nav "L27.10")
