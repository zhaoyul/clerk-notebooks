^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s05")

(v/overview "i07s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s05"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["i07" :models 6]))))

(v/parameters #'!p6 "i07-007" (get-in m/units ["i07" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["i07" :models 6]) @!p6))

(v/graph "i07-007" r6)

(v/calculation "i07-007" "networks" "i07" 6 (get-in m/units ["i07" :models 6]) r6)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/note "i07s05")

(v/nav "i07s05")
