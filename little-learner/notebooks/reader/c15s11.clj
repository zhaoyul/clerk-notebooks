^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s11")

(v/overview "c15s11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s11"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p19 (atom (v/initial (get-in m/units ["c15" :models 19]))))

(v/parameters #'!p19 "c15-020" (get-in m/units ["c15" :models 19]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r19 (v/solve (get-in m/units ["c15" :models 19]) @!p19))

(v/graph "c15-020" r19)

(v/calculation "c15-020" "networks" "c15" 19 (get-in m/units ["c15" :models 19]) r19)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p20 (atom (v/initial (get-in m/units ["c15" :models 20]))))

(v/parameters #'!p20 "c15-021" (get-in m/units ["c15" :models 20]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r20 (v/solve (get-in m/units ["c15" :models 20]) @!p20))

(v/graph "c15-021" r20)

(v/calculation "c15-021" "networks" "c15" 20 (get-in m/units ["c15" :models 20]) r20)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p21 (atom (v/initial (get-in m/units ["c15" :models 21]))))

(v/parameters #'!p21 "c15-022" (get-in m/units ["c15" :models 21]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r21 (v/solve (get-in m/units ["c15" :models 21]) @!p21))

(v/graph "c15-022" r21)

(v/calculation "c15-022" "networks" "c15" 21 (get-in m/units ["c15" :models 21]) r21)

(v/fragment material 5)

(v/note "c15s11")

(v/nav "c15s11")
