^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c09s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c09s07")

(v/overview "c09s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c09s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c09" :models 13]))))

(v/parameters #'!p13 "c09-014" (get-in m/units ["c09" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c09" :models 13]) @!p13))

(v/graph "c09-014" r13)

(v/calculation "c09-014" "optimizers" "c09" 13 (get-in m/units ["c09" :models 13]) r13)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c09" :models 14]))))

(v/parameters #'!p14 "c09-015" (get-in m/units ["c09" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c09" :models 14]) @!p14))

(v/graph "c09-015" r14)

(v/calculation "c09-015" "optimizers" "c09" 14 (get-in m/units ["c09" :models 14]) r14)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/note "c09s07")

(v/nav "c09s07")
