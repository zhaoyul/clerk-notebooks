^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s04")

(v/overview "i07s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["i07" :models 4]))))

(v/parameters #'!p4 "i07-005" (get-in m/units ["i07" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["i07" :models 4]) @!p4))

(v/graph "i07-005" r4)

(v/calculation "i07-005" "networks" "i07" 4 (get-in m/units ["i07" :models 4]) r4)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["i07" :models 5]))))

(v/parameters #'!p5 "i07-006" (get-in m/units ["i07" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["i07" :models 5]) @!p5))

(v/graph "i07-006" r5)

(v/calculation "i07-006" "networks" "i07" 5 (get-in m/units ["i07" :models 5]) r5)

(v/note "i07s04")

(v/nav "i07s04")
