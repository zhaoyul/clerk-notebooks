^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas05
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas05")

(v/overview "appas05")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas05"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["appa" :models 9]))))

(v/parameters #'!p9 "appa-010" (get-in m/units ["appa" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["appa" :models 9]) @!p9))

(v/graph "appa-010" r9)

(v/calculation "appa-010" "appendix" "appa" 9 (get-in m/units ["appa" :models 9]) r9)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p10 (atom (v/initial (get-in m/units ["appa" :models 10]))))

(v/parameters #'!p10 "appa-011" (get-in m/units ["appa" :models 10]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r10 (v/solve (get-in m/units ["appa" :models 10]) @!p10))

(v/graph "appa-011" r10)

(v/calculation "appa-011" "appendix" "appa" 10 (get-in m/units ["appa" :models 10]) r10)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["appa" :models 11]))))

(v/parameters #'!p11 "appa-012" (get-in m/units ["appa" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["appa" :models 11]) @!p11))

(v/graph "appa-012" r11)

(v/calculation "appa-012" "appendix" "appa" 11 (get-in m/units ["appa" :models 11]) r11)

(v/note "appas05")

(v/nav "appas05")
