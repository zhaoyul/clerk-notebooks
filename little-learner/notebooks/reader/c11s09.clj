^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s09")

(v/overview "c11s09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s09"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c11" :models 14]))))

(v/parameters #'!p14 "c11-015" (get-in m/units ["c11" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c11" :models 14]) @!p14))

(v/graph "c11-015" r14)

(v/calculation "c11-015" "optimizers" "c11" 14 (get-in m/units ["c11" :models 14]) r14)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c11" :models 15]))))

(v/parameters #'!p15 "c11-016" (get-in m/units ["c11" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c11" :models 15]) @!p15))

(v/graph "c11-016" r15)

(v/calculation "c11-016" "optimizers" "c11" 15 (get-in m/units ["c11" :models 15]) r15)

(v/note "c11s09")

(v/nav "c11s09")
