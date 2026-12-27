^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s04")

(v/overview "i06s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s04"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["i06" :models 4]))))

(v/parameters #'!p4 "i06-005" (get-in m/units ["i06" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["i06" :models 4]) @!p4))

(v/graph "i06-005" r4)

(v/calculation "i06-005" "networks" "i06" 4 (get-in m/units ["i06" :models 4]) r4)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["i06" :models 5]))))

(v/parameters #'!p5 "i06-006" (get-in m/units ["i06" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["i06" :models 5]) @!p5))

(v/graph "i06-006" r5)

(v/calculation "i06-006" "networks" "i06" 5 (get-in m/units ["i06" :models 5]) r5)

(v/note "i06s04")

(v/nav "i06s04")
