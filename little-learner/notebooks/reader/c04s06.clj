^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c04s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c04s06")

(v/overview "c04s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c04s06"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c04" :models 12]))))

(v/parameters #'!p12 "c04-013" (get-in m/units ["c04" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c04" :models 12]) @!p12))

(v/graph "c04-013" r12)

(v/calculation "c04-013" "foundations" "c04" 12 (get-in m/units ["c04" :models 12]) r12)

(v/fragment material 2)

(v/note "c04s06")

(v/nav "c04s06")
