^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s03")

(v/overview "i06s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s03"))

(v/fragment material 0)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p2 (atom (v/initial (get-in m/units ["i06" :models 2]))))

(v/parameters #'!p2 "i06-003" (get-in m/units ["i06" :models 2]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r2 (v/solve (get-in m/units ["i06" :models 2]) @!p2))

(v/graph "i06-003" r2)

(v/calculation "i06-003" "networks" "i06" 2 (get-in m/units ["i06" :models 2]) r2)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i06" :models 3]))))

(v/parameters #'!p3 "i06-004" (get-in m/units ["i06" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i06" :models 3]) @!p3))

(v/graph "i06-004" r3)

(v/calculation "i06-004" "networks" "i06" 3 (get-in m/units ["i06" :models 3]) r3)

(v/note "i06s03")

(v/nav "i06s03")
