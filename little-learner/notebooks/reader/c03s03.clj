^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c03s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c03s03")

(v/overview "c03s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c03s03"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["c03" :models 3]))))

(v/parameters #'!p3 "c03-004" (get-in m/units ["c03" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["c03" :models 3]) @!p3))

(v/graph "c03-004" r3)

(v/calculation "c03-004" "foundations" "c03" 3 (get-in m/units ["c03" :models 3]) r3)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p4 (atom (v/initial (get-in m/units ["c03" :models 4]))))

(v/parameters #'!p4 "c03-005" (get-in m/units ["c03" :models 4]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r4 (v/solve (get-in m/units ["c03" :models 4]) @!p4))

(v/graph "c03-005" r4)

(v/calculation "c03-005" "foundations" "c03" 4 (get-in m/units ["c03" :models 4]) r4)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p5 (atom (v/initial (get-in m/units ["c03" :models 5]))))

(v/parameters #'!p5 "c03-006" (get-in m/units ["c03" :models 5]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r5 (v/solve (get-in m/units ["c03" :models 5]) @!p5))

(v/graph "c03-006" r5)

(v/calculation "c03-006" "foundations" "c03" 5 (get-in m/units ["c03" :models 5]) r5)

(v/note "c03s03")

(v/nav "c03s03")
