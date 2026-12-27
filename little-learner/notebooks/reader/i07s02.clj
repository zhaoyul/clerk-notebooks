^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s02")

(v/overview "i07s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i07" :models 2]))))

(v/parameters #'!p2 "i07-003" (get-in m/units ["i07" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i07" :models 2]) @!p2))

(v/graph "i07-003" r2)

(v/calculation "i07-003" "networks" "i07" 2 (get-in m/units ["i07" :models 2]) r2)

(v/note "i07s02")

(v/nav "i07s02")
