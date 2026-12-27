^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s07")

(v/overview "c14s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c14" :models 11]))))

(v/parameters #'!p11 "c14-012" (get-in m/units ["c14" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c14" :models 11]) @!p11))

(v/graph "c14-012" r11)

(v/calculation "c14-012" "networks" "c14" 11 (get-in m/units ["c14" :models 11]) r11)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c14" :models 12]))))

(v/parameters #'!p12 "c14-013" (get-in m/units ["c14" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c14" :models 12]) @!p12))

(v/graph "c14-013" r12)

(v/calculation "c14-013" "networks" "c14" 12 (get-in m/units ["c14" :models 12]) r12)

(v/note "c14s07")

(v/nav "c14s07")
