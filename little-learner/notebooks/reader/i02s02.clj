^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i02s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i02s02")

(v/overview "i02s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i02s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i02" :models 1]))))

(v/parameters #'!p1 "i02-002" (get-in m/units ["i02" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i02" :models 1]) @!p1))

(v/graph "i02-002" r1)

(v/calculation "i02-002" "foundations" "i02" 1 (get-in m/units ["i02" :models 1]) r1)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i02" :models 2]))))

(v/parameters #'!p2 "i02-003" (get-in m/units ["i02" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i02" :models 2]) @!p2))

(v/graph "i02-003" r2)

(v/calculation "i02-003" "foundations" "i02" 2 (get-in m/units ["i02" :models 2]) r2)

(v/fragment material 5)

(v/note "i02s02")

(v/nav "i02s02")
