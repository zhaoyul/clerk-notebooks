^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns learning.l19s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.learn.l19 :as m]
            [hamming.learn.view :as l]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(l/nav "L19.07")

;; # 19.7 从公式到机器的录入检查

(l/overview "L19.07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (l/material "L19.07"))

(p/prose material 0)

(p/prose material 1)

(p/prose material 2)

(p/prose material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !b031 (atom (p/initial (nth m/models 13))))

(l/parameters #'!b031 "L19-031" (nth m/models 13))

^{::clerk/visibility {:code :hide :result :hide}}
(def r031 (p/solve (nth m/models 13) @!b031))

(l/graph "L19-031" r031)

(l/calculation "L19-031" 13 r031)

(p/prose material 4)

(l/note "L19.07")

(l/nav "L19.07")
