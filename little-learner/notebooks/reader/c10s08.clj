^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s08")

(v/overview "c10s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s08"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c10" :models 12]))))

(v/parameters #'!p12 "c10-013" (get-in m/units ["c10" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c10" :models 12]) @!p12))

(v/graph "c10-013" r12)

(v/calculation "c10-013" "optimizers" "c10" 12 (get-in m/units ["c10" :models 12]) r12)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c10" :models 13]))))

(v/parameters #'!p13 "c10-014" (get-in m/units ["c10" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c10" :models 13]) @!p13))

(v/graph "c10-014" r13)

(v/calculation "c10-014" "optimizers" "c10" 13 (get-in m/units ["c10" :models 13]) r13)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c10" :models 14]))))

(v/parameters #'!p14 "c10-015" (get-in m/units ["c10" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c10" :models 14]) @!p14))

(v/graph "c10-015" r14)

(v/calculation "c10-015" "optimizers" "c10" 14 (get-in m/units ["c10" :models 14]) r14)

(v/fragment material 4)

(v/note "c10s08")

(v/nav "c10s08")
