^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s02")

(v/overview "c13s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c13" :models 2]))))

(v/parameters #'!p2 "c13-003" (get-in m/units ["c13" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c13" :models 2]) @!p2))

(v/graph "c13-003" r2)

(v/calculation "c13-003" "networks" "c13" 2 (get-in m/units ["c13" :models 2]) r2)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c13" :models 3]))))

(v/parameters #'!p3 "c13-004" (get-in m/units ["c13" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c13" :models 3]) @!p3))

(v/graph "c13-004" r3)

(v/calculation "c13-004" "networks" "c13" 3 (get-in m/units ["c13" :models 3]) r3)

(v/fragment material 8)

(v/note "c13s02")

(v/nav "c13s02")
