^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s04")

(v/overview "c10s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c10" :models 6]))))

(v/parameters #'!p6 "c10-007" (get-in m/units ["c10" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c10" :models 6]) @!p6))

(v/graph "c10-007" r6)

(v/calculation "c10-007" "optimizers" "c10" 6 (get-in m/units ["c10" :models 6]) r6)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c10" :models 7]))))

(v/parameters #'!p7 "c10-008" (get-in m/units ["c10" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c10" :models 7]) @!p7))

(v/graph "c10-008" r7)

(v/calculation "c10-008" "optimizers" "c10" 7 (get-in m/units ["c10" :models 7]) r7)

(v/note "c10s04")

(v/nav "c10s04")
