^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s04")

(v/overview "c14s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c14" :models 5]))))

(v/parameters #'!p5 "c14-006" (get-in m/units ["c14" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c14" :models 5]) @!p5))

(v/graph "c14-006" r5)

(v/calculation "c14-006" "networks" "c14" 5 (get-in m/units ["c14" :models 5]) r5)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c14" :models 6]))))

(v/parameters #'!p6 "c14-007" (get-in m/units ["c14" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c14" :models 6]) @!p6))

(v/graph "c14-007" r6)

(v/calculation "c14-007" "networks" "c14" 6 (get-in m/units ["c14" :models 6]) r6)

(v/fragment material 4)

(v/fragment material 5)

(v/note "c14s04")

(v/nav "c14s04")
