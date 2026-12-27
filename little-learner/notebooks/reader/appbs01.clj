^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs01
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs01")

(v/overview "appbs01")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs01"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p0 (atom (v/initial (get-in m/units ["appb" :models 0]))))

(v/parameters #'!p0 "appb-001" (get-in m/units ["appb" :models 0]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r0 (v/solve (get-in m/units ["appb" :models 0]) @!p0))

(v/graph "appb-001" r0)

(v/calculation "appb-001" "appendix" "appb" 0 (get-in m/units ["appb" :models 0]) r0)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["appb" :models 1]))))

(v/parameters #'!p1 "appb-002" (get-in m/units ["appb" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["appb" :models 1]) @!p1))

(v/graph "appb-002" r1)

(v/calculation "appb-002" "appendix" "appb" 1 (get-in m/units ["appb" :models 1]) r1)

(v/note "appbs01")

(v/nav "appbs01")
