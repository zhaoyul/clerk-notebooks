^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s09")

(v/overview "c13s09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s09"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c13" :models 16]))))

(v/parameters #'!p16 "c13-017" (get-in m/units ["c13" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c13" :models 16]) @!p16))

(v/graph "c13-017" r16)

(v/calculation "c13-017" "networks" "c13" 16 (get-in m/units ["c13" :models 16]) r16)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["c13" :models 17]))))

(v/parameters #'!p17 "c13-018" (get-in m/units ["c13" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["c13" :models 17]) @!p17))

(v/graph "c13-018" r17)

(v/calculation "c13-018" "networks" "c13" 17 (get-in m/units ["c13" :models 17]) r17)

(v/note "c13s09")

(v/nav "c13s09")
