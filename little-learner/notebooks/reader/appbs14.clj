^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs14
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs14")

(v/overview "appbs14")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs14"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p21 (atom (v/initial (get-in m/units ["appb" :models 21]))))

(v/parameters #'!p21 "appb-022" (get-in m/units ["appb" :models 21]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r21 (v/solve (get-in m/units ["appb" :models 21]) @!p21))

(v/graph "appb-022" r21)

(v/calculation "appb-022" "appendix" "appb" 21 (get-in m/units ["appb" :models 21]) r21)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p22 (atom (v/initial (get-in m/units ["appb" :models 22]))))

(v/parameters #'!p22 "appb-023" (get-in m/units ["appb" :models 22]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r22 (v/solve (get-in m/units ["appb" :models 22]) @!p22))

(v/graph "appb-023" r22)

(v/calculation "appb-023" "appendix" "appb" 22 (get-in m/units ["appb" :models 22]) r22)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p23 (atom (v/initial (get-in m/units ["appb" :models 23]))))

(v/parameters #'!p23 "appb-024" (get-in m/units ["appb" :models 23]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r23 (v/solve (get-in m/units ["appb" :models 23]) @!p23))

(v/graph "appb-024" r23)

(v/calculation "appb-024" "appendix" "appb" 23 (get-in m/units ["appb" :models 23]) r23)

(v/note "appbs14")

(v/nav "appbs14")
