^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s02")

(v/overview "c14s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c14" :models 1]))))

(v/parameters #'!p1 "c14-002" (get-in m/units ["c14" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c14" :models 1]) @!p1))

(v/graph "c14-002" r1)

(v/calculation "c14-002" "networks" "c14" 1 (get-in m/units ["c14" :models 1]) r1)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c14" :models 2]))))

(v/parameters #'!p2 "c14-003" (get-in m/units ["c14" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c14" :models 2]) @!p2))

(v/graph "c14-003" r2)

(v/calculation "c14-003" "networks" "c14" 2 (get-in m/units ["c14" :models 2]) r2)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

(v/note "c14s02")

(v/nav "c14s02")
