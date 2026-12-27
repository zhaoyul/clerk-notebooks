^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs07")

(v/overview "appbs07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs07"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p11 (atom (v/initial (get-in m/units ["appb" :models 11]))))

(v/parameters #'!p11 "appb-012" (get-in m/units ["appb" :models 11]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r11 (v/solve (get-in m/units ["appb" :models 11]) @!p11))

(v/graph "appb-012" r11)

(v/calculation "appb-012" "appendix" "appb" 11 (get-in m/units ["appb" :models 11]) r11)

(v/fragment material 5)

(v/fragment material 6)

(v/fragment material 7)

(v/fragment material 8)

(v/fragment material 9)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p12 (atom (v/initial (get-in m/units ["appb" :models 12]))))

(v/parameters #'!p12 "appb-013" (get-in m/units ["appb" :models 12]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r12 (v/solve (get-in m/units ["appb" :models 12]) @!p12))

(v/graph "appb-013" r12)

(v/calculation "appb-013" "appendix" "appb" 12 (get-in m/units ["appb" :models 12]) r12)

(v/note "appbs07")

(v/nav "appbs07")
