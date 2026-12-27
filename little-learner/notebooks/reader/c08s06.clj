^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c08s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c08s06")

(v/overview "c08s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c08s06"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c08" :models 7]))))

(v/parameters #'!p7 "c08-008" (get-in m/units ["c08" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c08" :models 7]) @!p7))

(v/graph "c08-008" r7)

(v/calculation "c08-008" "optimizers" "c08" 7 (get-in m/units ["c08" :models 7]) r7)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c08" :models 8]))))

(v/parameters #'!p8 "c08-009" (get-in m/units ["c08" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c08" :models 8]) @!p8))

(v/graph "c08-009" r8)

(v/calculation "c08-009" "optimizers" "c08" 8 (get-in m/units ["c08" :models 8]) r8)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/note "c08s06")

(v/nav "c08s06")
