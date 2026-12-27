^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas01")

(v/overview "appas01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["appa" :models 0]))))

(v/parameters #'!p0 "appa-001" (get-in m/units ["appa" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["appa" :models 0]) @!p0))

(v/graph "appa-001" r0)

(v/calculation "appa-001" "appendix" "appa" 0 (get-in m/units ["appa" :models 0]) r0)

(v/note "appas01")

(v/nav "appas01")
