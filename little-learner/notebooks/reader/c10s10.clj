^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s10")

(v/overview "c10s10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s10"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["c10" :models 17]))))

(v/parameters #'!p17 "c10-018" (get-in m/units ["c10" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["c10" :models 17]) @!p17))

(v/graph "c10-018" r17)

(v/calculation "c10-018" "optimizers" "c10" 17 (get-in m/units ["c10" :models 17]) r17)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

(v/note "c10s10")

(v/nav "c10s10")
