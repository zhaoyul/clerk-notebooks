^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c01s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c01s04")

(v/overview "c01s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c01s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c01" :models 7]))))

(v/parameters #'!p7 "c01-008" (get-in m/units ["c01" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c01" :models 7]) @!p7))

(v/graph "c01-008" r7)

(v/calculation "c01-008" "foundations" "c01" 7 (get-in m/units ["c01" :models 7]) r7)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c01" :models 8]))))

(v/parameters #'!p8 "c01-009" (get-in m/units ["c01" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c01" :models 8]) @!p8))

(v/graph "c01-009" r8)

(v/calculation "c01-009" "foundations" "c01" 8 (get-in m/units ["c01" :models 8]) r8)

(v/note "c01s04")

(v/nav "c01s04")
