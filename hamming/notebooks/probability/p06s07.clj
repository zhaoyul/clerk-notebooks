^{:nextjournal.clerk/visibility {:code :hide :result :show}
  :nextjournal.clerk/toc true}
(ns probability.p06s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc true}
  (:require [nextjournal.clerk :as clerk]
            [hamming.prob.m06 :as m]
            [hamming.prob.view :as p]
            [hamming.viewer :as v]))

(v/setup)

(p/nav "6.7")

;; # 6.7 总结

(p/overview "6.7")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (p/material "6.7"))

(p/prose material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !6-7 (atom (p/initial (m/models "6.7"))))

(p/parameters #'!6-7 "6.7" (m/models "6.7"))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6-7 (p/solve (m/models "6.7") @!6-7))

(p/graph "6.7" r6-7)

(p/calculation "6.7" r6-7)

(p/note "6.7")

(p/nav "6.7")
