^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i01s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i01s03")

(v/overview "i01s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i01s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["i01" :models 6]))))

(v/parameters #'!p6 "i01-007" (get-in m/units ["i01" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["i01" :models 6]) @!p6))

(v/graph "i01-007" r6)

(v/calculation "i01-007" "foundations" "i01" 6 (get-in m/units ["i01" :models 6]) r6)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["i01" :models 7]))))

(v/parameters #'!p7 "i01-008" (get-in m/units ["i01" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["i01" :models 7]) @!p7))

(v/graph "i01-008" r7)

(v/calculation "i01-008" "foundations" "i01" 7 (get-in m/units ["i01" :models 7]) r7)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["i01" :models 8]))))

(v/parameters #'!p8 "i01-009" (get-in m/units ["i01" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["i01" :models 8]) @!p8))

(v/graph "i01-009" r8)

(v/calculation "i01-009" "foundations" "i01" 8 (get-in m/units ["i01" :models 8]) r8)

(v/note "i01s03")

(v/nav "i01s03")
