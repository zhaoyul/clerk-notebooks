^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s02")

(v/overview "c10s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s02"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c10" :models 1]))))

(v/parameters #'!p1 "c10-002" (get-in m/units ["c10" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c10" :models 1]) @!p1))

(v/graph "c10-002" r1)

(v/calculation "c10-002" "optimizers" "c10" 1 (get-in m/units ["c10" :models 1]) r1)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c10" :models 2]))))

(v/parameters #'!p2 "c10-003" (get-in m/units ["c10" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c10" :models 2]) @!p2))

(v/graph "c10-003" r2)

(v/calculation "c10-003" "optimizers" "c10" 2 (get-in m/units ["c10" :models 2]) r2)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c10" :models 3]))))

(v/parameters #'!p3 "c10-004" (get-in m/units ["c10" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c10" :models 3]) @!p3))

(v/graph "c10-004" r3)

(v/calculation "c10-004" "optimizers" "c10" 3 (get-in m/units ["c10" :models 3]) r3)

(v/fragment material 4)

(v/note "c10s02")

(v/nav "c10s02")
