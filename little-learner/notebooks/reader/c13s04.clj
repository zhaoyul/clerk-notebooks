^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s04")

(v/overview "c13s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c13" :models 6]))))

(v/parameters #'!p6 "c13-007" (get-in m/units ["c13" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c13" :models 6]) @!p6))

(v/graph "c13-007" r6)

(v/calculation "c13-007" "networks" "c13" 6 (get-in m/units ["c13" :models 6]) r6)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c13" :models 7]))))

(v/parameters #'!p7 "c13-008" (get-in m/units ["c13" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c13" :models 7]) @!p7))

(v/graph "c13-008" r7)

(v/calculation "c13-008" "networks" "c13" 7 (get-in m/units ["c13" :models 7]) r7)

(v/note "c13s04")

(v/nav "c13s04")
