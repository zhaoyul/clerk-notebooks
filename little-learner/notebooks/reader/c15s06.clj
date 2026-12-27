^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s06")

(v/overview "c15s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c15" :models 10]))))

(v/parameters #'!p10 "c15-011" (get-in m/units ["c15" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c15" :models 10]) @!p10))

(v/graph "c15-011" r10)

(v/calculation "c15-011" "networks" "c15" 10 (get-in m/units ["c15" :models 10]) r10)

(v/fragment material 3)

(v/fragment material 4)

(v/note "c15s06")

(v/nav "c15s06")
