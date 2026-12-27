^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s10")

(v/overview "c15s10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s10"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["c15" :models 17]))))

(v/parameters #'!p17 "c15-018" (get-in m/units ["c15" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["c15" :models 17]) @!p17))

(v/graph "c15-018" r17)

(v/calculation "c15-018" "networks" "c15" 17 (get-in m/units ["c15" :models 17]) r17)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p18 (atom (v/initial (get-in m/units ["c15" :models 18]))))

(v/parameters #'!p18 "c15-019" (get-in m/units ["c15" :models 18]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r18 (v/solve (get-in m/units ["c15" :models 18]) @!p18))

(v/graph "c15-019" r18)

(v/calculation "c15-019" "networks" "c15" 18 (get-in m/units ["c15" :models 18]) r18)

(v/fragment material 5)

(v/note "c15s10")

(v/nav "c15s10")
