^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i01s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i01s05")

(v/overview "i01s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i01s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["i01" :models 12]))))

(v/parameters #'!p12 "i01-013" (get-in m/units ["i01" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["i01" :models 12]) @!p12))

(v/graph "i01-013" r12)

(v/calculation "i01-013" "foundations" "i01" 12 (get-in m/units ["i01" :models 12]) r12)

(v/fragment material 4)

(v/fragment material 5)

(v/note "i01s05")

(v/nav "i01s05")
