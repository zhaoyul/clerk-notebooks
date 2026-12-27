^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c09s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c09s05")

(v/overview "c09s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c09s05"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c09" :models 7]))))

(v/parameters #'!p7 "c09-008" (get-in m/units ["c09" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c09" :models 7]) @!p7))

(v/graph "c09-008" r7)

(v/calculation "c09-008" "optimizers" "c09" 7 (get-in m/units ["c09" :models 7]) r7)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c09" :models 8]))))

(v/parameters #'!p8 "c09-009" (get-in m/units ["c09" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c09" :models 8]) @!p8))

(v/graph "c09-009" r8)

(v/calculation "c09-009" "optimizers" "c09" 8 (get-in m/units ["c09" :models 8]) r8)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c09" :models 9]))))

(v/parameters #'!p9 "c09-010" (get-in m/units ["c09" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c09" :models 9]) @!p9))

(v/graph "c09-010" r9)

(v/calculation "c09-010" "optimizers" "c09" 9 (get-in m/units ["c09" :models 9]) r9)

(v/fragment material 7)

(v/note "c09s05")

(v/nav "c09s05")
