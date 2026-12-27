^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i07s07
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i07s07")

(v/overview "i07s07")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i07s07"))

(v/fragment material 0)

(v/fragment material 1)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["i07" :models 9]))))

(v/parameters #'!p9 "i07-010" (get-in m/units ["i07" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["i07" :models 9]) @!p9))

(v/graph "i07-010" r9)

(v/calculation "i07-010" "networks" "i07" 9 (get-in m/units ["i07" :models 9]) r9)

(v/fragment material 2)

(v/note "i07s07")

(v/nav "i07s07")
