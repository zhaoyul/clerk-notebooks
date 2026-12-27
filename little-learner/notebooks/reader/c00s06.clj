^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c00s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c00s06")

(v/overview "c00s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c00s06"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c00" :models 8]))))

(v/parameters #'!p8 "c00-009" (get-in m/units ["c00" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c00" :models 8]) @!p8))

(v/graph "c00-009" r8)

(v/calculation "c00-009" "foundations" "c00" 8 (get-in m/units ["c00" :models 8]) r8)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c00" :models 9]))))

(v/parameters #'!p9 "c00-010" (get-in m/units ["c00" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c00" :models 9]) @!p9))

(v/graph "c00-010" r9)

(v/calculation "c00-010" "foundations" "c00" 9 (get-in m/units ["c00" :models 9]) r9)

(v/fragment material 5)

(v/note "c00s06")

(v/nav "c00s06")
