^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas11")

(v/overview "appas11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas11"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p22 (atom (v/initial (get-in m/units ["appa" :models 22]))))

(v/parameters #'!p22 "appa-023" (get-in m/units ["appa" :models 22]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r22 (v/solve (get-in m/units ["appa" :models 22]) @!p22))

(v/graph "appa-023" r22)

(v/calculation "appa-023" "appendix" "appa" 22 (get-in m/units ["appa" :models 22]) r22)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p23 (atom (v/initial (get-in m/units ["appa" :models 23]))))

(v/parameters #'!p23 "appa-024" (get-in m/units ["appa" :models 23]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r23 (v/solve (get-in m/units ["appa" :models 23]) @!p23))

(v/graph "appa-024" r23)

(v/calculation "appa-024" "appendix" "appa" 23 (get-in m/units ["appa" :models 23]) r23)

(v/note "appas11")

(v/nav "appas11")
