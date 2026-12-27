^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s05")

(v/overview "c13s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c13" :models 8]))))

(v/parameters #'!p8 "c13-009" (get-in m/units ["c13" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c13" :models 8]) @!p8))

(v/graph "c13-009" r8)

(v/calculation "c13-009" "networks" "c13" 8 (get-in m/units ["c13" :models 8]) r8)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c13" :models 9]))))

(v/parameters #'!p9 "c13-010" (get-in m/units ["c13" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c13" :models 9]) @!p9))

(v/graph "c13-010" r9)

(v/calculation "c13-010" "networks" "c13" 9 (get-in m/units ["c13" :models 9]) r9)

(v/note "c13s05")

(v/nav "c13s05")
