^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs05")

(v/overview "appbs05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["appb" :models 8]))))

(v/parameters #'!p8 "appb-009" (get-in m/units ["appb" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["appb" :models 8]) @!p8))

(v/graph "appb-009" r8)

(v/calculation "appb-009" "appendix" "appb" 8 (get-in m/units ["appb" :models 8]) r8)

(v/note "appbs05")

(v/nav "appbs05")
