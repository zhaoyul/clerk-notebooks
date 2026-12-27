^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c02s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c02s06")

(v/overview "c02s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c02s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c02" :models 11]))))

(v/parameters #'!p11 "c02-012" (get-in m/units ["c02" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c02" :models 11]) @!p11))

(v/graph "c02-012" r11)

(v/calculation "c02-012" "foundations" "c02" 11 (get-in m/units ["c02" :models 11]) r11)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c02" :models 12]))))

(v/parameters #'!p12 "c02-013" (get-in m/units ["c02" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c02" :models 12]) @!p12))

(v/graph "c02-013" r12)

(v/calculation "c02-013" "foundations" "c02" 12 (get-in m/units ["c02" :models 12]) r12)

(v/fragment material 8)

(v/note "c02s06")

(v/nav "c02s06")
