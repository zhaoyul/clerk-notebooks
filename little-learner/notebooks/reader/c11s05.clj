^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s05")

(v/overview "c11s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c11" :models 7]))))

(v/parameters #'!p7 "c11-008" (get-in m/units ["c11" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c11" :models 7]) @!p7))

(v/graph "c11-008" r7)

(v/calculation "c11-008" "optimizers" "c11" 7 (get-in m/units ["c11" :models 7]) r7)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c11" :models 8]))))

(v/parameters #'!p8 "c11-009" (get-in m/units ["c11" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c11" :models 8]) @!p8))

(v/graph "c11-009" r8)

(v/calculation "c11-009" "optimizers" "c11" 8 (get-in m/units ["c11" :models 8]) r8)

(v/note "c11s05")

(v/nav "c11s05")
