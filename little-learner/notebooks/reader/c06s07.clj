^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c06s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c06s07")

(v/overview "c06s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c06s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c06" :models 11]))))

(v/parameters #'!p11 "c06-012" (get-in m/units ["c06" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c06" :models 11]) @!p11))

(v/graph "c06-012" r11)

(v/calculation "c06-012" "optimizers" "c06" 11 (get-in m/units ["c06" :models 11]) r11)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c06" :models 12]))))

(v/parameters #'!p12 "c06-013" (get-in m/units ["c06" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c06" :models 12]) @!p12))

(v/graph "c06-013" r12)

(v/calculation "c06-013" "optimizers" "c06" 12 (get-in m/units ["c06" :models 12]) r12)

(v/fragment material 7)

(v/fragment material 8)

(v/note "c06s07")

(v/nav "c06s07")
