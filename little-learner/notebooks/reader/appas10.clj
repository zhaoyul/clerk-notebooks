^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas10")

(v/overview "appas10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas10"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p21 (atom (v/initial (get-in m/units ["appa" :models 21]))))

(v/parameters #'!p21 "appa-022" (get-in m/units ["appa" :models 21]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r21 (v/solve (get-in m/units ["appa" :models 21]) @!p21))

(v/graph "appa-022" r21)

(v/calculation "appa-022" "appendix" "appa" 21 (get-in m/units ["appa" :models 21]) r21)

(v/fragment material 7)

(v/note "appas10")

(v/nav "appas10")
