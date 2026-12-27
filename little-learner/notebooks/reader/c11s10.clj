^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c11s10
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c11s10")

(v/overview "c11s10")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c11s10"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p16 (atom (v/initial (get-in m/units ["c11" :models 16]))))

(v/parameters #'!p16 "c11-017" (get-in m/units ["c11" :models 16]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r16 (v/solve (get-in m/units ["c11" :models 16]) @!p16))

(v/graph "c11-017" r16)

(v/calculation "c11-017" "optimizers" "c11" 16 (get-in m/units ["c11" :models 16]) r16)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p17 (atom (v/initial (get-in m/units ["c11" :models 17]))))

(v/parameters #'!p17 "c11-018" (get-in m/units ["c11" :models 17]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r17 (v/solve (get-in m/units ["c11" :models 17]) @!p17))

(v/graph "c11-018" r17)

(v/calculation "c11-018" "optimizers" "c11" 17 (get-in m/units ["c11" :models 17]) r17)

(v/note "c11s10")

(v/nav "c11s10")
