^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s01")

(v/overview "i07s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["i07" :models 0]))))

(v/parameters #'!p0 "i07-001" (get-in m/units ["i07" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["i07" :models 0]) @!p0))

(v/graph "i07-001" r0)

(v/calculation "i07-001" "networks" "i07" 0 (get-in m/units ["i07" :models 0]) r0)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i07" :models 1]))))

(v/parameters #'!p1 "i07-002" (get-in m/units ["i07" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i07" :models 1]) @!p1))

(v/graph "i07-002" r1)

(v/calculation "i07-002" "networks" "i07" 1 (get-in m/units ["i07" :models 1]) r1)

(v/note "i07s01")

(v/nav "i07s01")
