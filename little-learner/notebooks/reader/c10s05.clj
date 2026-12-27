^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s05")

(v/overview "c10s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c10" :models 8]))))

(v/parameters #'!p8 "c10-009" (get-in m/units ["c10" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c10" :models 8]) @!p8))

(v/graph "c10-009" r8)

(v/calculation "c10-009" "optimizers" "c10" 8 (get-in m/units ["c10" :models 8]) r8)

(v/fragment material 5)

(v/fragment material 6)

(v/note "c10s05")

(v/nav "c10s05")
