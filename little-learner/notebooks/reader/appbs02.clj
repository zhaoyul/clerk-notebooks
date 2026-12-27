^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs02")

(v/overview "appbs02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["appb" :models 2]))))

(v/parameters #'!p2 "appb-003" (get-in m/units ["appb" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["appb" :models 2]) @!p2))

(v/graph "appb-003" r2)

(v/calculation "appb-003" "appendix" "appb" 2 (get-in m/units ["appb" :models 2]) r2)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["appb" :models 3]))))

(v/parameters #'!p3 "appb-004" (get-in m/units ["appb" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["appb" :models 3]) @!p3))

(v/graph "appb-004" r3)

(v/calculation "appb-004" "appendix" "appb" 3 (get-in m/units ["appb" :models 3]) r3)

(v/note "appbs02")

(v/nav "appbs02")
