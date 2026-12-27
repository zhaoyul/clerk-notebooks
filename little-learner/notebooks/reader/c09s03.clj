^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c09s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c09s03")

(v/overview "c09s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c09s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c09" :models 2]))))

(v/parameters #'!p2 "c09-003" (get-in m/units ["c09" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c09" :models 2]) @!p2))

(v/graph "c09-003" r2)

(v/calculation "c09-003" "optimizers" "c09" 2 (get-in m/units ["c09" :models 2]) r2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c09" :models 3]))))

(v/parameters #'!p3 "c09-004" (get-in m/units ["c09" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c09" :models 3]) @!p3))

(v/graph "c09-004" r3)

(v/calculation "c09-004" "optimizers" "c09" 3 (get-in m/units ["c09" :models 3]) r3)

(v/fragment material 6)

(v/note "c09s03")

(v/nav "c09s03")
