^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c10s09
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c10s09")

(v/overview "c10s09")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c10s09"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p15 (atom (v/initial (get-in m/units ["c10" :models 15]))))

(v/parameters #'!p15 "c10-016" (get-in m/units ["c10" :models 15]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r15 (v/solve (get-in m/units ["c10" :models 15]) @!p15))

(v/graph "c10-016" r15)

(v/calculation "c10-016" "optimizers" "c10" 15 (get-in m/units ["c10" :models 15]) r15)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c10" :models 16]))))

(v/parameters #'!p16 "c10-017" (get-in m/units ["c10" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c10" :models 16]) @!p16))

(v/graph "c10-017" r16)

(v/calculation "c10-017" "optimizers" "c10" 16 (get-in m/units ["c10" :models 16]) r16)

(v/fragment material 3)

(v/note "c10s09")

(v/nav "c10s09")
