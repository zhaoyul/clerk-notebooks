^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas07")

(v/overview "appas07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["appa" :models 14]))))

(v/parameters #'!p14 "appa-015" (get-in m/units ["appa" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["appa" :models 14]) @!p14))

(v/graph "appa-015" r14)

(v/calculation "appa-015" "appendix" "appa" 14 (get-in m/units ["appa" :models 14]) r14)

(v/note "appas07")

(v/nav "appas07")
