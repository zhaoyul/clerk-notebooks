^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c01s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c01s01")

(v/overview "c01s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c01s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["c01" :models 0]))))

(v/parameters #'!p0 "c01-001" (get-in m/units ["c01" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["c01" :models 0]) @!p0))

(v/graph "c01-001" r0)

(v/calculation "c01-001" "foundations" "c01" 0 (get-in m/units ["c01" :models 0]) r0)

(v/fragment material 7)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c01" :models 1]))))

(v/parameters #'!p1 "c01-002" (get-in m/units ["c01" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c01" :models 1]) @!p1))

(v/graph "c01-002" r1)

(v/calculation "c01-002" "foundations" "c01" 1 (get-in m/units ["c01" :models 1]) r1)

(v/note "c01s01")

(v/nav "c01s01")
