^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s02")

(v/overview "c15s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s02"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c15" :models 2]))))

(v/parameters #'!p2 "c15-003" (get-in m/units ["c15" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c15" :models 2]) @!p2))

(v/graph "c15-003" r2)

(v/calculation "c15-003" "networks" "c15" 2 (get-in m/units ["c15" :models 2]) r2)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c15" :models 3]))))

(v/parameters #'!p3 "c15-004" (get-in m/units ["c15" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c15" :models 3]) @!p3))

(v/graph "c15-004" r3)

(v/calculation "c15-004" "networks" "c15" 3 (get-in m/units ["c15" :models 3]) r3)

(v/fragment material 5)

(v/note "c15s02")

(v/nav "c15s02")
