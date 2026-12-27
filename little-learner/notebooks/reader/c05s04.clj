^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c05s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c05s04")

(v/overview "c05s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c05s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c05" :models 6]))))

(v/parameters #'!p6 "c05-007" (get-in m/units ["c05" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c05" :models 6]) @!p6))

(v/graph "c05-007" r6)

(v/calculation "c05-007" "foundations" "c05" 6 (get-in m/units ["c05" :models 6]) r6)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c05" :models 7]))))

(v/parameters #'!p7 "c05-008" (get-in m/units ["c05" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c05" :models 7]) @!p7))

(v/graph "c05-008" r7)

(v/calculation "c05-008" "foundations" "c05" 7 (get-in m/units ["c05" :models 7]) r7)

(v/note "c05s04")

(v/nav "c05s04")
