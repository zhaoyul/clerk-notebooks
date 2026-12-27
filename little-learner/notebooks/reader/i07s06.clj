^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s06")

(v/overview "i07s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["i07" :models 7]))))

(v/parameters #'!p7 "i07-008" (get-in m/units ["i07" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["i07" :models 7]) @!p7))

(v/graph "i07-008" r7)

(v/calculation "i07-008" "networks" "i07" 7 (get-in m/units ["i07" :models 7]) r7)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["i07" :models 8]))))

(v/parameters #'!p8 "i07-009" (get-in m/units ["i07" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["i07" :models 8]) @!p8))

(v/graph "i07-009" r8)

(v/calculation "i07-009" "networks" "i07" 8 (get-in m/units ["i07" :models 8]) r8)

(v/note "i07s06")

(v/nav "i07s06")
