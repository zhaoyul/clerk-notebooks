^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c15s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c15s07")

(v/overview "c15s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c15s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c15" :models 11]))))

(v/parameters #'!p11 "c15-012" (get-in m/units ["c15" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c15" :models 11]) @!p11))

(v/graph "c15-012" r11)

(v/calculation "c15-012" "networks" "c15" 11 (get-in m/units ["c15" :models 11]) r11)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c15" :models 12]))))

(v/parameters #'!p12 "c15-013" (get-in m/units ["c15" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c15" :models 12]) @!p12))

(v/graph "c15-013" r12)

(v/calculation "c15-013" "networks" "c15" 12 (get-in m/units ["c15" :models 12]) r12)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c15" :models 13]))))

(v/parameters #'!p13 "c15-014" (get-in m/units ["c15" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c15" :models 13]) @!p13))

(v/graph "c15-014" r13)

(v/calculation "c15-014" "networks" "c15" 13 (get-in m/units ["c15" :models 13]) r13)

(v/note "c15s07")

(v/nav "c15s07")
