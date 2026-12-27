^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c12s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c12s03")

(v/overview "c12s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c12s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c12" :models 3]))))

(v/parameters #'!p3 "c12-004" (get-in m/units ["c12" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c12" :models 3]) @!p3))

(v/graph "c12-004" r3)

(v/calculation "c12-004" "optimizers" "c12" 3 (get-in m/units ["c12" :models 3]) r3)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c12" :models 4]))))

(v/parameters #'!p4 "c12-005" (get-in m/units ["c12" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c12" :models 4]) @!p4))

(v/graph "c12-005" r4)

(v/calculation "c12-005" "optimizers" "c12" 4 (get-in m/units ["c12" :models 4]) r4)

(v/note "c12s03")

(v/nav "c12s03")
