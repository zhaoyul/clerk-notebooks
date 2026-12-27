^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.i06s08
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.networks :as m]))

(v/setup)

(v/nav "i06s08")

(v/overview "i06s08")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "i06s08"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["i06" :models 9]))))

(v/parameters #'!p9 "i06-010" (get-in m/units ["i06" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["i06" :models 9]) @!p9))

(v/graph "i06-010" r9)

(v/calculation "i06-010" "networks" "i06" 9 (get-in m/units ["i06" :models 9]) r9)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

(v/note "i06s08")

(v/nav "i06s08")
