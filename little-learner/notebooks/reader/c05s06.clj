^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c05s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c05s06")

(v/overview "c05s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c05s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c05" :models 12]))))

(v/parameters #'!p12 "c05-013" (get-in m/units ["c05" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c05" :models 12]) @!p12))

(v/graph "c05-013" r12)

(v/calculation "c05-013" "foundations" "c05" 12 (get-in m/units ["c05" :models 12]) r12)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c05" :models 13]))))

(v/parameters #'!p13 "c05-014" (get-in m/units ["c05" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c05" :models 13]) @!p13))

(v/graph "c05-014" r13)

(v/calculation "c05-014" "foundations" "c05" 13 (get-in m/units ["c05" :models 13]) r13)

(v/fragment material 7)

(v/fragment material 8)

(v/note "c05s06")

(v/nav "c05s06")
