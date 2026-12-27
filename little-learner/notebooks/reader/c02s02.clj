^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c02s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c02s02")

(v/overview "c02s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c02s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c02" :models 1]))))

(v/parameters #'!p1 "c02-002" (get-in m/units ["c02" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c02" :models 1]) @!p1))

(v/graph "c02-002" r1)

(v/calculation "c02-002" "foundations" "c02" 1 (get-in m/units ["c02" :models 1]) r1)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c02" :models 2]))))

(v/parameters #'!p2 "c02-003" (get-in m/units ["c02" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c02" :models 2]) @!p2))

(v/graph "c02-003" r2)

(v/calculation "c02-003" "foundations" "c02" 2 (get-in m/units ["c02" :models 2]) r2)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c02" :models 3]))))

(v/parameters #'!p3 "c02-004" (get-in m/units ["c02" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c02" :models 3]) @!p3))

(v/graph "c02-004" r3)

(v/calculation "c02-004" "foundations" "c02" 3 (get-in m/units ["c02" :models 3]) r3)

(v/fragment material 7)

(v/note "c02s02")

(v/nav "c02s02")
