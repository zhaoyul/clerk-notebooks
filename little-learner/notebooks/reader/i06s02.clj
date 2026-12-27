^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s02")

(v/overview "i06s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s02"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["i06" :models 1]))))

(v/parameters #'!p1 "i06-002" (get-in m/units ["i06" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["i06" :models 1]) @!p1))

(v/graph "i06-002" r1)

(v/calculation "i06-002" "networks" "i06" 1 (get-in m/units ["i06" :models 1]) r1)

(v/fragment material 2)

(v/fragment material 3)

(v/note "i06s02")

(v/nav "i06s02")
