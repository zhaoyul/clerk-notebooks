^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i01s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i01s02")

(v/overview "i01s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i01s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i01" :models 3]))))

(v/parameters #'!p3 "i01-004" (get-in m/units ["i01" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i01" :models 3]) @!p3))

(v/graph "i01-004" r3)

(v/calculation "i01-004" "foundations" "i01" 3 (get-in m/units ["i01" :models 3]) r3)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["i01" :models 4]))))

(v/parameters #'!p4 "i01-005" (get-in m/units ["i01" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["i01" :models 4]) @!p4))

(v/graph "i01-005" r4)

(v/calculation "i01-005" "foundations" "i01" 4 (get-in m/units ["i01" :models 4]) r4)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["i01" :models 5]))))

(v/parameters #'!p5 "i01-006" (get-in m/units ["i01" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["i01" :models 5]) @!p5))

(v/graph "i01-006" r5)

(v/calculation "i01-006" "foundations" "i01" 5 (get-in m/units ["i01" :models 5]) r5)

(v/note "i01s02")

(v/nav "i01s02")
