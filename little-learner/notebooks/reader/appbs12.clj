^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs12
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs12")

(v/overview "appbs12")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs12"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p19 (atom (v/initial (get-in m/units ["appb" :models 19]))))

(v/parameters #'!p19 "appb-020" (get-in m/units ["appb" :models 19]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r19 (v/solve (get-in m/units ["appb" :models 19]) @!p19))

(v/graph "appb-020" r19)

(v/calculation "appb-020" "appendix" "appb" 19 (get-in m/units ["appb" :models 19]) r19)

(v/fragment material 4)

(v/note "appbs12")

(v/nav "appbs12")
