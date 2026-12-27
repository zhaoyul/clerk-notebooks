^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s08")

(v/overview "i07s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["i07" :models 10]))))

(v/parameters #'!p10 "i07-011" (get-in m/units ["i07" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["i07" :models 10]) @!p10))

(v/graph "i07-011" r10)

(v/calculation "i07-011" "networks" "i07" 10 (get-in m/units ["i07" :models 10]) r10)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["i07" :models 11]))))

(v/parameters #'!p11 "i07-012" (get-in m/units ["i07" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["i07" :models 11]) @!p11))

(v/graph "i07-012" r11)

(v/calculation "i07-012" "networks" "i07" 11 (get-in m/units ["i07" :models 11]) r11)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["i07" :models 12]))))

(v/parameters #'!p12 "i07-013" (get-in m/units ["i07" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["i07" :models 12]) @!p12))

(v/graph "i07-013" r12)

(v/calculation "i07-013" "networks" "i07" 12 (get-in m/units ["i07" :models 12]) r12)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/note "i07s08")

(v/nav "i07s08")
