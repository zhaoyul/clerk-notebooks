^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs13
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs13")

(v/overview "appbs13")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs13"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p20 (atom (v/initial (get-in m/units ["appb" :models 20]))))

(v/parameters #'!p20 "appb-021" (get-in m/units ["appb" :models 20]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r20 (v/solve (get-in m/units ["appb" :models 20]) @!p20))

(v/graph "appb-021" r20)

(v/calculation "appb-021" "appendix" "appb" 20 (get-in m/units ["appb" :models 20]) r20)

(v/fragment material 5)

(v/note "appbs13")

(v/nav "appbs13")
