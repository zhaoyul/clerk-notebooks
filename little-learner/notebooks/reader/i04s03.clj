^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i04s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i04s03")

(v/overview "i04s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i04s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["i04" :models 4]))))

(v/parameters #'!p4 "i04-005" (get-in m/units ["i04" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["i04" :models 4]) @!p4))

(v/graph "i04-005" r4)

(v/calculation "i04-005" "optimizers" "i04" 4 (get-in m/units ["i04" :models 4]) r4)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["i04" :models 5]))))

(v/parameters #'!p5 "i04-006" (get-in m/units ["i04" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["i04" :models 5]) @!p5))

(v/graph "i04-006" r5)

(v/calculation "i04-006" "optimizers" "i04" 5 (get-in m/units ["i04" :models 5]) r5)

(v/fragment material 3)

(v/note "i04s03")

(v/nav "i04s03")
