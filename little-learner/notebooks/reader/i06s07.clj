^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s07")

(v/overview "i06s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["i06" :models 8]))))

(v/parameters #'!p8 "i06-009" (get-in m/units ["i06" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["i06" :models 8]) @!p8))

(v/graph "i06-009" r8)

(v/calculation "i06-009" "networks" "i06" 8 (get-in m/units ["i06" :models 8]) r8)

(v/fragment material 3)

(v/note "i06s07")

(v/nav "i06s07")
