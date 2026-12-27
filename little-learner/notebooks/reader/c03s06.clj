^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c03s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.foundations :as m]))

(v/setup)

(v/nav "c03s06")

(v/overview "c03s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c03s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c03" :models 11]))))

(v/parameters #'!p11 "c03-012" (get-in m/units ["c03" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c03" :models 11]) @!p11))

(v/graph "c03-012" r11)

(v/calculation "c03-012" "foundations" "c03" 11 (get-in m/units ["c03" :models 11]) r11)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["c03" :models 12]))))

(v/parameters #'!p12 "c03-013" (get-in m/units ["c03" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["c03" :models 12]) @!p12))

(v/graph "c03-013" r12)

(v/calculation "c03-013" "foundations" "c03" 12 (get-in m/units ["c03" :models 12]) r12)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p13 (atom (v/initial (get-in m/units ["c03" :models 13]))))

(v/parameters #'!p13 "c03-014" (get-in m/units ["c03" :models 13]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r13 (v/solve (get-in m/units ["c03" :models 13]) @!p13))

(v/graph "c03-014" r13)

(v/calculation "c03-014" "foundations" "c03" 13 (get-in m/units ["c03" :models 13]) r13)

(v/fragment material 7)

(v/note "c03s06")

(v/nav "c03s06")
