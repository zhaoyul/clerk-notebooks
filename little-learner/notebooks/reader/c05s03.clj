^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c05s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c05s03")

(v/overview "c05s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c05s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c05" :models 3]))))

(v/parameters #'!p3 "c05-004" (get-in m/units ["c05" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c05" :models 3]) @!p3))

(v/graph "c05-004" r3)

(v/calculation "c05-004" "foundations" "c05" 3 (get-in m/units ["c05" :models 3]) r3)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c05" :models 4]))))

(v/parameters #'!p4 "c05-005" (get-in m/units ["c05" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c05" :models 4]) @!p4))

(v/graph "c05-005" r4)

(v/calculation "c05-005" "foundations" "c05" 4 (get-in m/units ["c05" :models 4]) r4)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c05" :models 5]))))

(v/parameters #'!p5 "c05-006" (get-in m/units ["c05" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c05" :models 5]) @!p5))

(v/graph "c05-006" r5)

(v/calculation "c05-006" "foundations" "c05" 5 (get-in m/units ["c05" :models 5]) r5)

(v/note "c05s03")

(v/nav "c05s03")
