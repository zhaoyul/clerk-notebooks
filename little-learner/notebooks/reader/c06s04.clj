^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c06s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c06s04")

(v/overview "c06s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c06s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c06" :models 5]))))

(v/parameters #'!p5 "c06-006" (get-in m/units ["c06" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c06" :models 5]) @!p5))

(v/graph "c06-006" r5)

(v/calculation "c06-006" "optimizers" "c06" 5 (get-in m/units ["c06" :models 5]) r5)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c06" :models 6]))))

(v/parameters #'!p6 "c06-007" (get-in m/units ["c06" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c06" :models 6]) @!p6))

(v/graph "c06-007" r6)

(v/calculation "c06-007" "optimizers" "c06" 6 (get-in m/units ["c06" :models 6]) r6)

(v/note "c06s04")

(v/nav "c06s04")
