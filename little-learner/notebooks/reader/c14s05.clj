^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s05")

(v/overview "c14s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s05"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c14" :models 7]))))

(v/parameters #'!p7 "c14-008" (get-in m/units ["c14" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c14" :models 7]) @!p7))

(v/graph "c14-008" r7)

(v/calculation "c14-008" "networks" "c14" 7 (get-in m/units ["c14" :models 7]) r7)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c14" :models 8]))))

(v/parameters #'!p8 "c14-009" (get-in m/units ["c14" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c14" :models 8]) @!p8))

(v/graph "c14-009" r8)

(v/calculation "c14-009" "networks" "c14" 8 (get-in m/units ["c14" :models 8]) r8)

(v/fragment material 4)

(v/note "c14s05")

(v/nav "c14s05")
