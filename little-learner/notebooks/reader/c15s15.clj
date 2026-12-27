^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s15
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s15")

(v/overview "c15s15")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s15"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p28 (atom (v/initial (get-in m/units ["c15" :models 28]))))

(v/parameters #'!p28 "c15-029" (get-in m/units ["c15" :models 28]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r28 (v/solve (get-in m/units ["c15" :models 28]) @!p28))

(v/graph "c15-029" r28)

(v/calculation "c15-029" "networks" "c15" 28 (get-in m/units ["c15" :models 28]) r28)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p29 (atom (v/initial (get-in m/units ["c15" :models 29]))))

(v/parameters #'!p29 "c15-030" (get-in m/units ["c15" :models 29]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r29 (v/solve (get-in m/units ["c15" :models 29]) @!p29))

(v/graph "c15-030" r29)

(v/calculation "c15-030" "networks" "c15" 29 (get-in m/units ["c15" :models 29]) r29)

(v/fragment material 4)

(v/note "c15s15")

(v/nav "c15s15")
