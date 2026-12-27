^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s12
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s12")

(v/overview "c14s12")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s12"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p19 (atom (v/initial (get-in m/units ["c14" :models 19]))))

(v/parameters #'!p19 "c14-020" (get-in m/units ["c14" :models 19]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r19 (v/solve (get-in m/units ["c14" :models 19]) @!p19))

(v/graph "c14-020" r19)

(v/calculation "c14-020" "networks" "c14" 19 (get-in m/units ["c14" :models 19]) r19)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p20 (atom (v/initial (get-in m/units ["c14" :models 20]))))

(v/parameters #'!p20 "c14-021" (get-in m/units ["c14" :models 20]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r20 (v/solve (get-in m/units ["c14" :models 20]) @!p20))

(v/graph "c14-021" r20)

(v/calculation "c14-021" "networks" "c14" 20 (get-in m/units ["c14" :models 20]) r20)

(v/fragment material 8)

(v/fragment material 9)

(v/note "c14s12")

(v/nav "c14s12")
