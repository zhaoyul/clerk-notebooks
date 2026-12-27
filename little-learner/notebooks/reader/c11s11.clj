^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s11")

(v/overview "c11s11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s11"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p18 (atom (v/initial (get-in m/units ["c11" :models 18]))))

(v/parameters #'!p18 "c11-019" (get-in m/units ["c11" :models 18]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r18 (v/solve (get-in m/units ["c11" :models 18]) @!p18))

(v/graph "c11-019" r18)

(v/calculation "c11-019" "optimizers" "c11" 18 (get-in m/units ["c11" :models 18]) r18)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p19 (atom (v/initial (get-in m/units ["c11" :models 19]))))

(v/parameters #'!p19 "c11-020" (get-in m/units ["c11" :models 19]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r19 (v/solve (get-in m/units ["c11" :models 19]) @!p19))

(v/graph "c11-020" r19)

(v/calculation "c11-020" "optimizers" "c11" 19 (get-in m/units ["c11" :models 19]) r19)

(v/fragment material 7)

(v/fragment material 8)

(v/fragment material 9)

(v/fragment material 10)

(v/fragment material 11)

(v/note "c11s11")

(v/nav "c11s11")
