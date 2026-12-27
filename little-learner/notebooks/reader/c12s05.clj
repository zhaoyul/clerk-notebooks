^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c12s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c12s05")

(v/overview "c12s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c12s05"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c12" :models 8]))))

(v/parameters #'!p8 "c12-009" (get-in m/units ["c12" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c12" :models 8]) @!p8))

(v/graph "c12-009" r8)

(v/calculation "c12-009" "optimizers" "c12" 8 (get-in m/units ["c12" :models 8]) r8)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c12" :models 9]))))

(v/parameters #'!p9 "c12-010" (get-in m/units ["c12" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c12" :models 9]) @!p9))

(v/graph "c12-010" r9)

(v/calculation "c12-010" "optimizers" "c12" 9 (get-in m/units ["c12" :models 9]) r9)

(v/fragment material 6)

(v/note "c12s05")

(v/nav "c12s05")
