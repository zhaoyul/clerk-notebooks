^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c12s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c12s01")

(v/overview "c12s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c12s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["c12" :models 0]))))

(v/parameters #'!p0 "c12-001" (get-in m/units ["c12" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["c12" :models 0]) @!p0))

(v/graph "c12-001" r0)

(v/calculation "c12-001" "optimizers" "c12" 0 (get-in m/units ["c12" :models 0]) r0)

(v/fragment material 5)

(v/note "c12s01")

(v/nav "c12s01")
