^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs09")

(v/overview "appbs09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs09"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["appb" :models 14]))))

(v/parameters #'!p14 "appb-015" (get-in m/units ["appb" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["appb" :models 14]) @!p14))

(v/graph "appb-015" r14)

(v/calculation "appb-015" "appendix" "appb" 14 (get-in m/units ["appb" :models 14]) r14)

(v/fragment material 5)

(v/note "appbs09")

(v/nav "appbs09")
