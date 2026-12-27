^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c00s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c00s08")

(v/overview "c00s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c00s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c00" :models 11]))))

(v/parameters #'!p11 "c00-012" (get-in m/units ["c00" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c00" :models 11]) @!p11))

(v/graph "c00-012" r11)

(v/calculation "c00-012" "foundations" "c00" 11 (get-in m/units ["c00" :models 11]) r11)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c00" :models 12]))))

(v/parameters #'!p12 "c00-013" (get-in m/units ["c00" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c00" :models 12]) @!p12))

(v/graph "c00-013" r12)

(v/calculation "c00-013" "foundations" "c00" 12 (get-in m/units ["c00" :models 12]) r12)

(v/fragment material 6)

(v/fragment material 7)

(v/note "c00s08")

(v/nav "c00s08")
