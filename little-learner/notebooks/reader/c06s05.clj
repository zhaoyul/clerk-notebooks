^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c06s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c06s05")

(v/overview "c06s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c06s05"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c06" :models 7]))))

(v/parameters #'!p7 "c06-008" (get-in m/units ["c06" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c06" :models 7]) @!p7))

(v/graph "c06-008" r7)

(v/calculation "c06-008" "optimizers" "c06" 7 (get-in m/units ["c06" :models 7]) r7)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c06" :models 8]))))

(v/parameters #'!p8 "c06-009" (get-in m/units ["c06" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c06" :models 8]) @!p8))

(v/graph "c06-009" r8)

(v/calculation "c06-009" "optimizers" "c06" 8 (get-in m/units ["c06" :models 8]) r8)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c06" :models 9]))))

(v/parameters #'!p9 "c06-010" (get-in m/units ["c06" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c06" :models 9]) @!p9))

(v/graph "c06-010" r9)

(v/calculation "c06-010" "optimizers" "c06" 9 (get-in m/units ["c06" :models 9]) r9)

(v/note "c06s05")

(v/nav "c06s05")
