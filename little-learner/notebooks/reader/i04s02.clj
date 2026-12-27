^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i04s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i04s02")

(v/overview "i04s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i04s02"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i04" :models 1]))))

(v/parameters #'!p1 "i04-002" (get-in m/units ["i04" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i04" :models 1]) @!p1))

(v/graph "i04-002" r1)

(v/calculation "i04-002" "optimizers" "i04" 1 (get-in m/units ["i04" :models 1]) r1)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i04" :models 2]))))

(v/parameters #'!p2 "i04-003" (get-in m/units ["i04" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i04" :models 2]) @!p2))

(v/graph "i04-003" r2)

(v/calculation "i04-003" "optimizers" "i04" 2 (get-in m/units ["i04" :models 2]) r2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i04" :models 3]))))

(v/parameters #'!p3 "i04-004" (get-in m/units ["i04" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i04" :models 3]) @!p3))

(v/graph "i04-004" r3)

(v/calculation "i04-004" "optimizers" "i04" 3 (get-in m/units ["i04" :models 3]) r3)

(v/note "i04s02")

(v/nav "i04s02")
