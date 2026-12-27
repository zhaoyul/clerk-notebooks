^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c04s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c04s03")

(v/overview "c04s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c04s03"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c04" :models 4]))))

(v/parameters #'!p4 "c04-005" (get-in m/units ["c04" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c04" :models 4]) @!p4))

(v/graph "c04-005" r4)

(v/calculation "c04-005" "foundations" "c04" 4 (get-in m/units ["c04" :models 4]) r4)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c04" :models 5]))))

(v/parameters #'!p5 "c04-006" (get-in m/units ["c04" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c04" :models 5]) @!p5))

(v/graph "c04-006" r5)

(v/calculation "c04-006" "foundations" "c04" 5 (get-in m/units ["c04" :models 5]) r5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c04" :models 6]))))

(v/parameters #'!p6 "c04-007" (get-in m/units ["c04" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c04" :models 6]) @!p6))

(v/graph "c04-007" r6)

(v/calculation "c04-007" "foundations" "c04" 6 (get-in m/units ["c04" :models 6]) r6)

(v/note "c04s03")

(v/nav "c04s03")
