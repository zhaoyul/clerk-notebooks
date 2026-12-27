^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs11
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs11")

(v/overview "appbs11")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs11"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["appb" :models 17]))))

(v/parameters #'!p17 "appb-018" (get-in m/units ["appb" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["appb" :models 17]) @!p17))

(v/graph "appb-018" r17)

(v/calculation "appb-018" "appendix" "appb" 17 (get-in m/units ["appb" :models 17]) r17)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p18 (atom (v/initial (get-in m/units ["appb" :models 18]))))

(v/parameters #'!p18 "appb-019" (get-in m/units ["appb" :models 18]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r18 (v/solve (get-in m/units ["appb" :models 18]) @!p18))

(v/graph "appb-019" r18)

(v/calculation "appb-019" "appendix" "appb" 18 (get-in m/units ["appb" :models 18]) r18)

(v/note "appbs11")

(v/nav "appbs11")
