^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s11")

(v/overview "c14s11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s11"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["c14" :models 17]))))

(v/parameters #'!p17 "c14-018" (get-in m/units ["c14" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["c14" :models 17]) @!p17))

(v/graph "c14-018" r17)

(v/calculation "c14-018" "networks" "c14" 17 (get-in m/units ["c14" :models 17]) r17)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p18 (atom (v/initial (get-in m/units ["c14" :models 18]))))

(v/parameters #'!p18 "c14-019" (get-in m/units ["c14" :models 18]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r18 (v/solve (get-in m/units ["c14" :models 18]) @!p18))

(v/graph "c14-019" r18)

(v/calculation "c14-019" "networks" "c14" 18 (get-in m/units ["c14" :models 18]) r18)

(v/note "c14s11")

(v/nav "c14s11")
