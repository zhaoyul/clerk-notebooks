^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c14s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c14s03")

(v/overview "c14s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c14s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c14" :models 3]))))

(v/parameters #'!p3 "c14-004" (get-in m/units ["c14" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c14" :models 3]) @!p3))

(v/graph "c14-004" r3)

(v/calculation "c14-004" "networks" "c14" 3 (get-in m/units ["c14" :models 3]) r3)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c14" :models 4]))))

(v/parameters #'!p4 "c14-005" (get-in m/units ["c14" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c14" :models 4]) @!p4))

(v/graph "c14-005" r4)

(v/calculation "c14-005" "networks" "c14" 4 (get-in m/units ["c14" :models 4]) r4)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/note "c14s03")

(v/nav "c14s03")
