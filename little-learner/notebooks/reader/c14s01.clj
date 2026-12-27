^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s01")

(v/overview "c14s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["c14" :models 0]))))

(v/parameters #'!p0 "c14-001" (get-in m/units ["c14" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["c14" :models 0]) @!p0))

(v/graph "c14-001" r0)

(v/calculation "c14-001" "networks" "c14" 0 (get-in m/units ["c14" :models 0]) r0)

(v/fragment material 8)

(v/note "c14s01")

(v/nav "c14s01")
