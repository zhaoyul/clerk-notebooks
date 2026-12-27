^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c04s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c04s04")

(v/overview "c04s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c04s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c04" :models 7]))))

(v/parameters #'!p7 "c04-008" (get-in m/units ["c04" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c04" :models 7]) @!p7))

(v/graph "c04-008" r7)

(v/calculation "c04-008" "foundations" "c04" 7 (get-in m/units ["c04" :models 7]) r7)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c04" :models 8]))))

(v/parameters #'!p8 "c04-009" (get-in m/units ["c04" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c04" :models 8]) @!p8))

(v/graph "c04-009" r8)

(v/calculation "c04-009" "foundations" "c04" 8 (get-in m/units ["c04" :models 8]) r8)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c04" :models 9]))))

(v/parameters #'!p9 "c04-010" (get-in m/units ["c04" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c04" :models 9]) @!p9))

(v/graph "c04-010" r9)

(v/calculation "c04-010" "foundations" "c04" 9 (get-in m/units ["c04" :models 9]) r9)

(v/note "c04s04")

(v/nav "c04s04")
