^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s13
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s13")

(v/overview "c15s13")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s13"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p24 (atom (v/initial (get-in m/units ["c15" :models 24]))))

(v/parameters #'!p24 "c15-025" (get-in m/units ["c15" :models 24]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r24 (v/solve (get-in m/units ["c15" :models 24]) @!p24))

(v/graph "c15-025" r24)

(v/calculation "c15-025" "networks" "c15" 24 (get-in m/units ["c15" :models 24]) r24)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p25 (atom (v/initial (get-in m/units ["c15" :models 25]))))

(v/parameters #'!p25 "c15-026" (get-in m/units ["c15" :models 25]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r25 (v/solve (get-in m/units ["c15" :models 25]) @!p25))

(v/graph "c15-026" r25)

(v/calculation "c15-026" "networks" "c15" 25 (get-in m/units ["c15" :models 25]) r25)

(v/note "c15s13")

(v/nav "c15s13")
