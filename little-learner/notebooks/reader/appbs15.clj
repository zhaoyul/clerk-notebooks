^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.appbs15
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.appendix :as m]))

(v/setup)

(v/nav "appbs15")

(v/overview "appbs15")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "appbs15"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p24 (atom (v/initial (get-in m/units ["appb" :models 24]))))

(v/parameters #'!p24 "appb-025" (get-in m/units ["appb" :models 24]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r24 (v/solve (get-in m/units ["appb" :models 24]) @!p24))

(v/graph "appb-025" r24)

(v/calculation "appb-025" "appendix" "appb" 24 (get-in m/units ["appb" :models 24]) r24)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p25 (atom (v/initial (get-in m/units ["appb" :models 25]))))

(v/parameters #'!p25 "appb-026" (get-in m/units ["appb" :models 25]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r25 (v/solve (get-in m/units ["appb" :models 25]) @!p25))

(v/graph "appb-026" r25)

(v/calculation "appb-026" "appendix" "appb" 25 (get-in m/units ["appb" :models 25]) r25)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p26 (atom (v/initial (get-in m/units ["appb" :models 26]))))

(v/parameters #'!p26 "appb-027" (get-in m/units ["appb" :models 26]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r26 (v/solve (get-in m/units ["appb" :models 26]) @!p26))

(v/graph "appb-027" r26)

(v/calculation "appb-027" "appendix" "appb" 26 (get-in m/units ["appb" :models 26]) r26)

(v/note "appbs15")

(v/nav "appbs15")
