^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s04")

(v/overview "c15s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c15" :models 6]))))

(v/parameters #'!p6 "c15-007" (get-in m/units ["c15" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c15" :models 6]) @!p6))

(v/graph "c15-007" r6)

(v/calculation "c15-007" "networks" "c15" 6 (get-in m/units ["c15" :models 6]) r6)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c15" :models 7]))))

(v/parameters #'!p7 "c15-008" (get-in m/units ["c15" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c15" :models 7]) @!p7))

(v/graph "c15-008" r7)

(v/calculation "c15-008" "networks" "c15" 7 (get-in m/units ["c15" :models 7]) r7)

(v/note "c15s04")

(v/nav "c15s04")
