^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c13s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "c13s06")

(v/overview "c13s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c13s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["c13" :models 10]))))

(v/parameters #'!p10 "c13-011" (get-in m/units ["c13" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["c13" :models 10]) @!p10))

(v/graph "c13-011" r10)

(v/calculation "c13-011" "networks" "c13" 10 (get-in m/units ["c13" :models 10]) r10)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["c13" :models 11]))))

(v/parameters #'!p11 "c13-012" (get-in m/units ["c13" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["c13" :models 11]) @!p11))

(v/graph "c13-012" r11)

(v/calculation "c13-012" "networks" "c13" 11 (get-in m/units ["c13" :models 11]) r11)

(v/note "c13s06")

(v/nav "c13s06")
