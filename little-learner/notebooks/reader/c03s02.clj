^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c03s02
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c03s02")

(v/overview "c03s02")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c03s02"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p1 (atom (v/initial (get-in m/units ["c03" :models 1]))))

(v/parameters #'!p1 "c03-002" (get-in m/units ["c03" :models 1]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r1 (v/solve (get-in m/units ["c03" :models 1]) @!p1))

(v/graph "c03-002" r1)

(v/calculation "c03-002" "foundations" "c03" 1 (get-in m/units ["c03" :models 1]) r1)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["c03" :models 2]))))

(v/parameters #'!p2 "c03-003" (get-in m/units ["c03" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["c03" :models 2]) @!p2))

(v/graph "c03-003" r2)

(v/calculation "c03-003" "foundations" "c03" 2 (get-in m/units ["c03" :models 2]) r2)

(v/fragment material 6)

(v/note "c03s02")

(v/nav "c03s02")
