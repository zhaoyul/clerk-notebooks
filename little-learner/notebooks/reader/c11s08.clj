^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s08")

(v/overview "c11s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c11" :models 12]))))

(v/parameters #'!p12 "c11-013" (get-in m/units ["c11" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c11" :models 12]) @!p12))

(v/graph "c11-013" r12)

(v/calculation "c11-013" "optimizers" "c11" 12 (get-in m/units ["c11" :models 12]) r12)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c11" :models 13]))))

(v/parameters #'!p13 "c11-014" (get-in m/units ["c11" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c11" :models 13]) @!p13))

(v/graph "c11-014" r13)

(v/calculation "c11-014" "optimizers" "c11" 13 (get-in m/units ["c11" :models 13]) r13)

(v/fragment material 6)

(v/note "c11s08")

(v/nav "c11s08")
