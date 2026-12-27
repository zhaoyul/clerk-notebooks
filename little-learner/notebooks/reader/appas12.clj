^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appas12
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appas12")

(v/overview "appas12")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appas12"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p24 (atom (v/initial (get-in m/units ["appa" :models 24]))))

(v/parameters #'!p24 "appa-025" (get-in m/units ["appa" :models 24]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r24 (v/solve (get-in m/units ["appa" :models 24]) @!p24))

(v/graph "appa-025" r24)

(v/calculation "appa-025" "appendix" "appa" 24 (get-in m/units ["appa" :models 24]) r24)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p25 (atom (v/initial (get-in m/units ["appa" :models 25]))))

(v/parameters #'!p25 "appa-026" (get-in m/units ["appa" :models 25]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r25 (v/solve (get-in m/units ["appa" :models 25]) @!p25))

(v/graph "appa-026" r25)

(v/calculation "appa-026" "appendix" "appa" 25 (get-in m/units ["appa" :models 25]) r25)

(v/fragment material 7)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p26 (atom (v/initial (get-in m/units ["appa" :models 26]))))

(v/parameters #'!p26 "appa-027" (get-in m/units ["appa" :models 26]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r26 (v/solve (get-in m/units ["appa" :models 26]) @!p26))

(v/graph "appa-027" r26)

(v/calculation "appa-027" "appendix" "appa" 26 (get-in m/units ["appa" :models 26]) r26)

(v/note "appas12")

(v/nav "appas12")
