^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s07")

(v/overview "c13s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c13" :models 12]))))

(v/parameters #'!p12 "c13-013" (get-in m/units ["c13" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c13" :models 12]) @!p12))

(v/graph "c13-013" r12)

(v/calculation "c13-013" "networks" "c13" 12 (get-in m/units ["c13" :models 12]) r12)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c13" :models 13]))))

(v/parameters #'!p13 "c13-014" (get-in m/units ["c13" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c13" :models 13]) @!p13))

(v/graph "c13-014" r13)

(v/calculation "c13-014" "networks" "c13" 13 (get-in m/units ["c13" :models 13]) r13)

(v/fragment material 7)

(v/note "c13s07")

(v/nav "c13s07")
