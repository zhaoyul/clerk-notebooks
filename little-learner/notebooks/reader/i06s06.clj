^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s06")

(v/overview "i06s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p7 (atom (v/initial (get-in m/units ["i06" :models 7]))))

(v/parameters #'!p7 "i06-008" (get-in m/units ["i06" :models 7]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r7 (v/solve (get-in m/units ["i06" :models 7]) @!p7))

(v/graph "i06-008" r7)

(v/calculation "i06-008" "networks" "i06" 7 (get-in m/units ["i06" :models 7]) r7)

(v/note "i06s06")

(v/nav "i06s06")
