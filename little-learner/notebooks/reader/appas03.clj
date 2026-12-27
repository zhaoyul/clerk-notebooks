^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas03")

(v/overview "appas03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["appa" :models 5]))))

(v/parameters #'!p5 "appa-006" (get-in m/units ["appa" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["appa" :models 5]) @!p5))

(v/graph "appa-006" r5)

(v/calculation "appa-006" "appendix" "appa" 5 (get-in m/units ["appa" :models 5]) r5)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["appa" :models 6]))))

(v/parameters #'!p6 "appa-007" (get-in m/units ["appa" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["appa" :models 6]) @!p6))

(v/graph "appa-007" r6)

(v/calculation "appa-007" "appendix" "appa" 6 (get-in m/units ["appa" :models 6]) r6)

(v/note "appas03")

(v/nav "appas03")
