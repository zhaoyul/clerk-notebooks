^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i01s04
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "i01s04")

(v/overview "i01s04")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i01s04"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["i01" :models 9]))))

(v/parameters #'!p9 "i01-010" (get-in m/units ["i01" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["i01" :models 9]) @!p9))

(v/graph "i01-010" r9)

(v/calculation "i01-010" "foundations" "i01" 9 (get-in m/units ["i01" :models 9]) r9)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["i01" :models 10]))))

(v/parameters #'!p10 "i01-011" (get-in m/units ["i01" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["i01" :models 10]) @!p10))

(v/graph "i01-011" r10)

(v/calculation "i01-011" "foundations" "i01" 10 (get-in m/units ["i01" :models 10]) r10)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["i01" :models 11]))))

(v/parameters #'!p11 "i01-012" (get-in m/units ["i01" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["i01" :models 11]) @!p11))

(v/graph "i01-012" r11)

(v/calculation "i01-012" "foundations" "i01" 11 (get-in m/units ["i01" :models 11]) r11)

(v/fragment material 5)

(v/fragment material 6)

(v/note "i01s04")

(v/nav "i01s04")
