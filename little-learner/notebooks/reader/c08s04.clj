^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c08s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c08s04")

(v/overview "c08s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c08s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c08" :models 4]))))

(v/parameters #'!p4 "c08-005" (get-in m/units ["c08" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c08" :models 4]) @!p4))

(v/graph "c08-005" r4)

(v/calculation "c08-005" "optimizers" "c08" 4 (get-in m/units ["c08" :models 4]) r4)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c08" :models 5]))))

(v/parameters #'!p5 "c08-006" (get-in m/units ["c08" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c08" :models 5]) @!p5))

(v/graph "c08-006" r5)

(v/calculation "c08-006" "optimizers" "c08" 5 (get-in m/units ["c08" :models 5]) r5)

(v/fragment material 5)

(v/note "c08s04")

(v/nav "c08s04")
