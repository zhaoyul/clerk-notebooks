^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs04")

(v/overview "appbs04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["appb" :models 6]))))

(v/parameters #'!p6 "appb-007" (get-in m/units ["appb" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["appb" :models 6]) @!p6))

(v/graph "appb-007" r6)

(v/calculation "appb-007" "appendix" "appb" 6 (get-in m/units ["appb" :models 6]) r6)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["appb" :models 7]))))

(v/parameters #'!p7 "appb-008" (get-in m/units ["appb" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["appb" :models 7]) @!p7))

(v/graph "appb-008" r7)

(v/calculation "appb-008" "appendix" "appb" 7 (get-in m/units ["appb" :models 7]) r7)

(v/note "appbs04")

(v/nav "appbs04")
