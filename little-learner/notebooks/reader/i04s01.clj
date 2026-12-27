^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i04s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i04s01")

(v/overview "i04s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i04s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["i04" :models 0]))))

(v/parameters #'!p0 "i04-001" (get-in m/units ["i04" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["i04" :models 0]) @!p0))

(v/graph "i04-001" r0)

(v/calculation "i04-001" "optimizers" "i04" 0 (get-in m/units ["i04" :models 0]) r0)

(v/fragment material 4)

(v/note "i04s01")

(v/nav "i04s01")
