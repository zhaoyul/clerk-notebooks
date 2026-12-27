^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c05s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c05s05")

(v/overview "c05s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c05s05"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p8 (atom (v/initial (get-in m/units ["c05" :models 8]))))

(v/parameters #'!p8 "c05-009" (get-in m/units ["c05" :models 8]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r8 (v/solve (get-in m/units ["c05" :models 8]) @!p8))

(v/graph "c05-009" r8)

(v/calculation "c05-009" "foundations" "c05" 8 (get-in m/units ["c05" :models 8]) r8)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c05" :models 9]))))

(v/parameters #'!p9 "c05-010" (get-in m/units ["c05" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c05" :models 9]) @!p9))

(v/graph "c05-010" r9)

(v/calculation "c05-010" "foundations" "c05" 9 (get-in m/units ["c05" :models 9]) r9)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c05" :models 10]))))

(v/parameters #'!p10 "c05-011" (get-in m/units ["c05" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c05" :models 10]) @!p10))

(v/graph "c05-011" r10)

(v/calculation "c05-011" "foundations" "c05" 10 (get-in m/units ["c05" :models 10]) r10)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c05" :models 11]))))

(v/parameters #'!p11 "c05-012" (get-in m/units ["c05" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c05" :models 11]) @!p11))

(v/graph "c05-012" r11)

(v/calculation "c05-012" "foundations" "c05" 11 (get-in m/units ["c05" :models 11]) r11)

(v/fragment material 7)

(v/note "c05s05")

(v/nav "c05s05")
