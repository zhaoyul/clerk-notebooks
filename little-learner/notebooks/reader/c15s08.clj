^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s08")

(v/overview "c15s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p14 (atom (v/initial (get-in m/units ["c15" :models 14]))))

(v/parameters #'!p14 "c15-015" (get-in m/units ["c15" :models 14]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r14 (v/solve (get-in m/units ["c15" :models 14]) @!p14))

(v/graph "c15-015" r14)

(v/calculation "c15-015" "networks" "c15" 14 (get-in m/units ["c15" :models 14]) r14)

(v/fragment material 5)

(v/note "c15s08")

(v/nav "c15s08")
