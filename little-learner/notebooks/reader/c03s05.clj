^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c03s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c03s05")

(v/overview "c03s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c03s05"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c03" :models 8]))))

(v/parameters #'!p8 "c03-009" (get-in m/units ["c03" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c03" :models 8]) @!p8))

(v/graph "c03-009" r8)

(v/calculation "c03-009" "foundations" "c03" 8 (get-in m/units ["c03" :models 8]) r8)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c03" :models 9]))))

(v/parameters #'!p9 "c03-010" (get-in m/units ["c03" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c03" :models 9]) @!p9))

(v/graph "c03-010" r9)

(v/calculation "c03-010" "foundations" "c03" 9 (get-in m/units ["c03" :models 9]) r9)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c03" :models 10]))))

(v/parameters #'!p10 "c03-011" (get-in m/units ["c03" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c03" :models 10]) @!p10))

(v/graph "c03-011" r10)

(v/calculation "c03-011" "foundations" "c03" 10 (get-in m/units ["c03" :models 10]) r10)

(v/note "c03s05")

(v/nav "c03s05")
