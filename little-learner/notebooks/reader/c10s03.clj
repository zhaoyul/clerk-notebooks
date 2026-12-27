^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s03")

(v/overview "c10s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c10" :models 4]))))

(v/parameters #'!p4 "c10-005" (get-in m/units ["c10" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c10" :models 4]) @!p4))

(v/graph "c10-005" r4)

(v/calculation "c10-005" "optimizers" "c10" 4 (get-in m/units ["c10" :models 4]) r4)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c10" :models 5]))))

(v/parameters #'!p5 "c10-006" (get-in m/units ["c10" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c10" :models 5]) @!p5))

(v/graph "c10-006" r5)

(v/calculation "c10-006" "optimizers" "c10" 5 (get-in m/units ["c10" :models 5]) r5)

(v/fragment material 6)

(v/note "c10s03")

(v/nav "c10s03")
