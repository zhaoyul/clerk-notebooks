^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs03")

(v/overview "appbs03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["appb" :models 4]))))

(v/parameters #'!p4 "appb-005" (get-in m/units ["appb" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["appb" :models 4]) @!p4))

(v/graph "appb-005" r4)

(v/calculation "appb-005" "appendix" "appb" 4 (get-in m/units ["appb" :models 4]) r4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["appb" :models 5]))))

(v/parameters #'!p5 "appb-006" (get-in m/units ["appb" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["appb" :models 5]) @!p5))

(v/graph "appb-006" r5)

(v/calculation "appb-006" "appendix" "appb" 5 (get-in m/units ["appb" :models 5]) r5)

(v/note "appbs03")

(v/nav "appbs03")
