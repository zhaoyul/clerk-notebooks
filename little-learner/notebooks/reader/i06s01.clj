^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s01")

(v/overview "i06s01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["i06" :models 0]))))

(v/parameters #'!p0 "i06-001" (get-in m/units ["i06" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["i06" :models 0]) @!p0))

(v/graph "i06-001" r0)

(v/calculation "i06-001" "networks" "i06" 0 (get-in m/units ["i06" :models 0]) r0)

(v/fragment material 6)

(v/fragment material 7)

(v/note "i06s01")

(v/nav "i06s01")
