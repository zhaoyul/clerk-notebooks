^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c01s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c01s02")

(v/overview "c01s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c01s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c01" :models 2]))))

(v/parameters #'!p2 "c01-003" (get-in m/units ["c01" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c01" :models 2]) @!p2))

(v/graph "c01-003" r2)

(v/calculation "c01-003" "foundations" "c01" 2 (get-in m/units ["c01" :models 2]) r2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c01" :models 3]))))

(v/parameters #'!p3 "c01-004" (get-in m/units ["c01" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c01" :models 3]) @!p3))

(v/graph "c01-004" r3)

(v/calculation "c01-004" "foundations" "c01" 3 (get-in m/units ["c01" :models 3]) r3)

(v/fragment material 6)

(v/fragment material 7)

(v/note "c01s02")

(v/nav "c01s02")
