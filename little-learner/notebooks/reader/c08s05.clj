^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c08s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c08s05")

(v/overview "c08s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c08s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c08" :models 6]))))

(v/parameters #'!p6 "c08-007" (get-in m/units ["c08" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c08" :models 6]) @!p6))

(v/graph "c08-007" r6)

(v/calculation "c08-007" "optimizers" "c08" 6 (get-in m/units ["c08" :models 6]) r6)

(v/note "c08s05")

(v/nav "c08s05")
