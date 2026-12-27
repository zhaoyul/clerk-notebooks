^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c00s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c00s01")

(v/overview "c00s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c00s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["c00" :models 0]))))

(v/parameters #'!p0 "c00-001" (get-in m/units ["c00" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["c00" :models 0]) @!p0))

(v/graph "c00-001" r0)

(v/calculation "c00-001" "foundations" "c00" 0 (get-in m/units ["c00" :models 0]) r0)

(v/fragment material 8)

(v/note "c00s01")

(v/nav "c00s01")
