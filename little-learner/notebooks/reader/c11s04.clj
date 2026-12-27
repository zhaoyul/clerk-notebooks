^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s04")

(v/overview "c11s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c11" :models 4]))))

(v/parameters #'!p4 "c11-005" (get-in m/units ["c11" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c11" :models 4]) @!p4))

(v/graph "c11-005" r4)

(v/calculation "c11-005" "optimizers" "c11" 4 (get-in m/units ["c11" :models 4]) r4)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c11" :models 5]))))

(v/parameters #'!p5 "c11-006" (get-in m/units ["c11" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c11" :models 5]) @!p5))

(v/graph "c11-006" r5)

(v/calculation "c11-006" "optimizers" "c11" 5 (get-in m/units ["c11" :models 5]) r5)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c11" :models 6]))))

(v/parameters #'!p6 "c11-007" (get-in m/units ["c11" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c11" :models 6]) @!p6))

(v/graph "c11-007" r6)

(v/calculation "c11-007" "optimizers" "c11" 6 (get-in m/units ["c11" :models 6]) r6)

(v/note "c11s04")

(v/nav "c11s04")
