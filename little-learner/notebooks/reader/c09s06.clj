^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c09s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c09s06")

(v/overview "c09s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c09s06"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c09" :models 10]))))

(v/parameters #'!p10 "c09-011" (get-in m/units ["c09" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c09" :models 10]) @!p10))

(v/graph "c09-011" r10)

(v/calculation "c09-011" "optimizers" "c09" 10 (get-in m/units ["c09" :models 10]) r10)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c09" :models 11]))))

(v/parameters #'!p11 "c09-012" (get-in m/units ["c09" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c09" :models 11]) @!p11))

(v/graph "c09-012" r11)

(v/calculation "c09-012" "optimizers" "c09" 11 (get-in m/units ["c09" :models 11]) r11)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c09" :models 12]))))

(v/parameters #'!p12 "c09-013" (get-in m/units ["c09" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c09" :models 12]) @!p12))

(v/graph "c09-013" r12)

(v/calculation "c09-013" "optimizers" "c09" 12 (get-in m/units ["c09" :models 12]) r12)

(v/fragment material 6)

(v/note "c09s06")

(v/nav "c09s06")
