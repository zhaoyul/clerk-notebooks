^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i01s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i01s01")

(v/overview "i01s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i01s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["i01" :models 0]))))

(v/parameters #'!p0 "i01-001" (get-in m/units ["i01" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["i01" :models 0]) @!p0))

(v/graph "i01-001" r0)

(v/calculation "i01-001" "foundations" "i01" 0 (get-in m/units ["i01" :models 0]) r0)

(v/fragment material 8)

(v/fragment material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i01" :models 1]))))

(v/parameters #'!p1 "i01-002" (get-in m/units ["i01" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i01" :models 1]) @!p1))

(v/graph "i01-002" r1)

(v/calculation "i01-002" "foundations" "i01" 1 (get-in m/units ["i01" :models 1]) r1)

(v/fragment material 10)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i01" :models 2]))))

(v/parameters #'!p2 "i01-003" (get-in m/units ["i01" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i01" :models 2]) @!p2))

(v/graph "i01-003" r2)

(v/calculation "i01-003" "foundations" "i01" 2 (get-in m/units ["i01" :models 2]) r2)

(v/note "i01s01")

(v/nav "i01s01")
