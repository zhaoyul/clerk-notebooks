^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c12s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c12s04")

(v/overview "c12s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c12s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c12" :models 5]))))

(v/parameters #'!p5 "c12-006" (get-in m/units ["c12" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c12" :models 5]) @!p5))

(v/graph "c12-006" r5)

(v/calculation "c12-006" "optimizers" "c12" 5 (get-in m/units ["c12" :models 5]) r5)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c12" :models 6]))))

(v/parameters #'!p6 "c12-007" (get-in m/units ["c12" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c12" :models 6]) @!p6))

(v/graph "c12-007" r6)

(v/calculation "c12-007" "optimizers" "c12" 6 (get-in m/units ["c12" :models 6]) r6)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c12" :models 7]))))

(v/parameters #'!p7 "c12-008" (get-in m/units ["c12" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c12" :models 7]) @!p7))

(v/graph "c12-008" r7)

(v/calculation "c12-008" "optimizers" "c12" 7 (get-in m/units ["c12" :models 7]) r7)

(v/note "c12s04")

(v/nav "c12s04")
