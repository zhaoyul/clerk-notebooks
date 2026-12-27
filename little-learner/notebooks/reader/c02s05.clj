^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c02s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c02s05")

(v/overview "c02s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c02s05"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c02" :models 8]))))

(v/parameters #'!p8 "c02-009" (get-in m/units ["c02" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c02" :models 8]) @!p8))

(v/graph "c02-009" r8)

(v/calculation "c02-009" "foundations" "c02" 8 (get-in m/units ["c02" :models 8]) r8)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c02" :models 9]))))

(v/parameters #'!p9 "c02-010" (get-in m/units ["c02" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c02" :models 9]) @!p9))

(v/graph "c02-010" r9)

(v/calculation "c02-010" "foundations" "c02" 9 (get-in m/units ["c02" :models 9]) r9)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c02" :models 10]))))

(v/parameters #'!p10 "c02-011" (get-in m/units ["c02" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c02" :models 10]) @!p10))

(v/graph "c02-011" r10)

(v/calculation "c02-011" "foundations" "c02" 10 (get-in m/units ["c02" :models 10]) r10)

(v/fragment material 6)

(v/note "c02s05")

(v/nav "c02s05")
