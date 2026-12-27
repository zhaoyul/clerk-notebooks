^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s03
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s03")

(v/overview "i07s03")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s03"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p3 (atom (v/initial (get-in m/units ["i07" :models 3]))))

(v/parameters #'!p3 "i07-004" (get-in m/units ["i07" :models 3]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r3 (v/solve (get-in m/units ["i07" :models 3]) @!p3))

(v/graph "i07-004" r3)

(v/calculation "i07-004" "networks" "i07" 3 (get-in m/units ["i07" :models 3]) r3)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/note "i07s03")

(v/nav "i07s03")
