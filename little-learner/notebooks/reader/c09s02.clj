^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c09s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c09s02")

(v/overview "c09s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c09s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c09" :models 1]))))

(v/parameters #'!p1 "c09-002" (get-in m/units ["c09" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c09" :models 1]) @!p1))

(v/graph "c09-002" r1)

(v/calculation "c09-002" "optimizers" "c09" 1 (get-in m/units ["c09" :models 1]) r1)

(v/fragment material 5)

(v/note "c09s02")

(v/nav "c09s02")
