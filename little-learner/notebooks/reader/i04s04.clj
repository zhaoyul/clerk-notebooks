^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i04s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "i04s04")

(v/overview "i04s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i04s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["i04" :models 6]))))

(v/parameters #'!p6 "i04-007" (get-in m/units ["i04" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["i04" :models 6]) @!p6))

(v/graph "i04-007" r6)

(v/calculation "i04-007" "optimizers" "i04" 6 (get-in m/units ["i04" :models 6]) r6)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["i04" :models 7]))))

(v/parameters #'!p7 "i04-008" (get-in m/units ["i04" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["i04" :models 7]) @!p7))

(v/graph "i04-008" r7)

(v/calculation "i04-008" "optimizers" "i04" 7 (get-in m/units ["i04" :models 7]) r7)

(v/fragment material 4)

(v/fragment material 5)

(v/note "i04s04")

(v/nav "i04s04")
