^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s02")

(v/overview "c11s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c11" :models 1]))))

(v/parameters #'!p1 "c11-002" (get-in m/units ["c11" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c11" :models 1]) @!p1))

(v/graph "c11-002" r1)

(v/calculation "c11-002" "optimizers" "c11" 1 (get-in m/units ["c11" :models 1]) r1)

(v/fragment material 6)

(v/note "c11s02")

(v/nav "c11s02")
