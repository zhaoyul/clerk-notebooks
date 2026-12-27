^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas04")

(v/overview "appas04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["appa" :models 7]))))

(v/parameters #'!p7 "appa-008" (get-in m/units ["appa" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["appa" :models 7]) @!p7))

(v/graph "appa-008" r7)

(v/calculation "appa-008" "appendix" "appa" 7 (get-in m/units ["appa" :models 7]) r7)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["appa" :models 8]))))

(v/parameters #'!p8 "appa-009" (get-in m/units ["appa" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["appa" :models 8]) @!p8))

(v/graph "appa-009" r8)

(v/calculation "appa-009" "appendix" "appa" 8 (get-in m/units ["appa" :models 8]) r8)

(v/note "appas04")

(v/nav "appas04")
