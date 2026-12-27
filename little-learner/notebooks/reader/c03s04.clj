^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c03s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c03s04")

(v/overview "c03s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c03s04"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p6 (atom (v/initial (get-in m/units ["c03" :models 6]))))

(v/parameters #'!p6 "c03-007" (get-in m/units ["c03" :models 6]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r6 (v/solve (get-in m/units ["c03" :models 6]) @!p6))

(v/graph "c03-007" r6)

(v/calculation "c03-007" "foundations" "c03" 6 (get-in m/units ["c03" :models 6]) r6)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["c03" :models 7]))))

(v/parameters #'!p7 "c03-008" (get-in m/units ["c03" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["c03" :models 7]) @!p7))

(v/graph "c03-008" r7)

(v/calculation "c03-008" "foundations" "c03" 7 (get-in m/units ["c03" :models 7]) r7)

(v/note "c03s04")

(v/nav "c03s04")
