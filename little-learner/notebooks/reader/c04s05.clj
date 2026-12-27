^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c04s05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c04s05")

(v/overview "c04s05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c04s05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c04" :models 10]))))

(v/parameters #'!p10 "c04-011" (get-in m/units ["c04" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c04" :models 10]) @!p10))

(v/graph "c04-011" r10)

(v/calculation "c04-011" "foundations" "c04" 10 (get-in m/units ["c04" :models 10]) r10)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c04" :models 11]))))

(v/parameters #'!p11 "c04-012" (get-in m/units ["c04" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c04" :models 11]) @!p11))

(v/graph "c04-012" r11)

(v/calculation "c04-012" "foundations" "c04" 11 (get-in m/units ["c04" :models 11]) r11)

(v/note "c04s05")

(v/nav "c04s05")
