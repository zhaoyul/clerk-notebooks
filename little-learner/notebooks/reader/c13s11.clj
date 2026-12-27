^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s11")

(v/overview "c13s11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s11"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p20 (atom (v/initial (get-in m/units ["c13" :models 20]))))

(v/parameters #'!p20 "c13-021" (get-in m/units ["c13" :models 20]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r20 (v/solve (get-in m/units ["c13" :models 20]) @!p20))

(v/graph "c13-021" r20)

(v/calculation "c13-021" "networks" "c13" 20 (get-in m/units ["c13" :models 20]) r20)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p21 (atom (v/initial (get-in m/units ["c13" :models 21]))))

(v/parameters #'!p21 "c13-022" (get-in m/units ["c13" :models 21]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r21 (v/solve (get-in m/units ["c13" :models 21]) @!p21))

(v/graph "c13-022" r21)

(v/calculation "c13-022" "networks" "c13" 21 (get-in m/units ["c13" :models 21]) r21)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/note "c13s11")

(v/nav "c13s11")
