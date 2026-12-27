^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s03")

(v/overview "c15s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s03"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c15" :models 4]))))

(v/parameters #'!p4 "c15-005" (get-in m/units ["c15" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c15" :models 4]) @!p4))

(v/graph "c15-005" r4)

(v/calculation "c15-005" "networks" "c15" 4 (get-in m/units ["c15" :models 4]) r4)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c15" :models 5]))))

(v/parameters #'!p5 "c15-006" (get-in m/units ["c15" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c15" :models 5]) @!p5))

(v/graph "c15-006" r5)

(v/calculation "c15-006" "networks" "c15" 5 (get-in m/units ["c15" :models 5]) r5)

(v/note "c15s03")

(v/nav "c15s03")
