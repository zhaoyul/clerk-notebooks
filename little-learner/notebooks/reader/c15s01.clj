^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s01")

(v/overview "c15s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["c15" :models 0]))))

(v/parameters #'!p0 "c15-001" (get-in m/units ["c15" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["c15" :models 0]) @!p0))

(v/graph "c15-001" r0)

(v/calculation "c15-001" "networks" "c15" 0 (get-in m/units ["c15" :models 0]) r0)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c15" :models 1]))))

(v/parameters #'!p1 "c15-002" (get-in m/units ["c15" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c15" :models 1]) @!p1))

(v/graph "c15-002" r1)

(v/calculation "c15-002" "networks" "c15" 1 (get-in m/units ["c15" :models 1]) r1)

(v/note "c15s01")

(v/nav "c15s01")
