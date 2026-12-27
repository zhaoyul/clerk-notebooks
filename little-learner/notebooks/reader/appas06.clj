^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas06")

(v/overview "appas06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["appa" :models 12]))))

(v/parameters #'!p12 "appa-013" (get-in m/units ["appa" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["appa" :models 12]) @!p12))

(v/graph "appa-013" r12)

(v/calculation "appa-013" "appendix" "appa" 12 (get-in m/units ["appa" :models 12]) r12)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["appa" :models 13]))))

(v/parameters #'!p13 "appa-014" (get-in m/units ["appa" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["appa" :models 13]) @!p13))

(v/graph "appa-014" r13)

(v/calculation "appa-014" "appendix" "appa" 13 (get-in m/units ["appa" :models 13]) r13)

(v/note "appas06")

(v/nav "appas06")
