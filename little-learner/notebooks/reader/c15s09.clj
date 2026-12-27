^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s09")

(v/overview "c15s09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s09"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c15" :models 15]))))

(v/parameters #'!p15 "c15-016" (get-in m/units ["c15" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c15" :models 15]) @!p15))

(v/graph "c15-016" r15)

(v/calculation "c15-016" "networks" "c15" 15 (get-in m/units ["c15" :models 15]) r15)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c15" :models 16]))))

(v/parameters #'!p16 "c15-017" (get-in m/units ["c15" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c15" :models 16]) @!p16))

(v/graph "c15-017" r16)

(v/calculation "c15-017" "networks" "c15" 16 (get-in m/units ["c15" :models 16]) r16)

(v/note "c15s09")

(v/nav "c15s09")
