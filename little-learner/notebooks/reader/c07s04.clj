^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c07s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c07s04")

(v/overview "c07s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c07s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c07" :models 5]))))

(v/parameters #'!p5 "c07-006" (get-in m/units ["c07" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c07" :models 5]) @!p5))

(v/graph "c07-006" r5)

(v/calculation "c07-006" "optimizers" "c07" 5 (get-in m/units ["c07" :models 5]) r5)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c07" :models 6]))))

(v/parameters #'!p6 "c07-007" (get-in m/units ["c07" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c07" :models 6]) @!p6))

(v/graph "c07-007" r6)

(v/calculation "c07-007" "optimizers" "c07" 6 (get-in m/units ["c07" :models 6]) r6)

(v/note "c07s04")

(v/nav "c07s04")
