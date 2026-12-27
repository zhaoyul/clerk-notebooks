^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s12
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s12")

(v/overview "c15s12")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s12"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p22 (atom (v/initial (get-in m/units ["c15" :models 22]))))

(v/parameters #'!p22 "c15-023" (get-in m/units ["c15" :models 22]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r22 (v/solve (get-in m/units ["c15" :models 22]) @!p22))

(v/graph "c15-023" r22)

(v/calculation "c15-023" "networks" "c15" 22 (get-in m/units ["c15" :models 22]) r22)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p23 (atom (v/initial (get-in m/units ["c15" :models 23]))))

(v/parameters #'!p23 "c15-024" (get-in m/units ["c15" :models 23]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r23 (v/solve (get-in m/units ["c15" :models 23]) @!p23))

(v/graph "c15-024" r23)

(v/calculation "c15-024" "networks" "c15" 23 (get-in m/units ["c15" :models 23]) r23)

(v/note "c15s12")

(v/nav "c15s12")
