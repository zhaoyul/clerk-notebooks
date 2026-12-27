^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s03")

(v/overview "c13s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c13" :models 4]))))

(v/parameters #'!p4 "c13-005" (get-in m/units ["c13" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c13" :models 4]) @!p4))

(v/graph "c13-005" r4)

(v/calculation "c13-005" "networks" "c13" 4 (get-in m/units ["c13" :models 4]) r4)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c13" :models 5]))))

(v/parameters #'!p5 "c13-006" (get-in m/units ["c13" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c13" :models 5]) @!p5))

(v/graph "c13-006" r5)

(v/calculation "c13-006" "networks" "c13" 5 (get-in m/units ["c13" :models 5]) r5)

(v/note "c13s03")

(v/nav "c13s03")
