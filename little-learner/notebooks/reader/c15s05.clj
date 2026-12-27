^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s05")

(v/overview "c15s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s05"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c15" :models 8]))))

(v/parameters #'!p8 "c15-009" (get-in m/units ["c15" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c15" :models 8]) @!p8))

(v/graph "c15-009" r8)

(v/calculation "c15-009" "networks" "c15" 8 (get-in m/units ["c15" :models 8]) r8)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c15" :models 9]))))

(v/parameters #'!p9 "c15-010" (get-in m/units ["c15" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c15" :models 9]) @!p9))

(v/graph "c15-010" r9)

(v/calculation "c15-010" "networks" "c15" 9 (get-in m/units ["c15" :models 9]) r9)

(v/fragment material 3)

(v/fragment material 4)

(v/note "c15s05")

(v/nav "c15s05")
