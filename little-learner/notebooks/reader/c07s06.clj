^{:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
(ns reader.c07s06
  {:nextjournal.clerk/visibility {:code :hide :result :show} :nextjournal.clerk/toc false}
  (:require [nextjournal.clerk :as clerk]
            [learner.view :as v]
            [learner.optimizers :as m]))

(v/setup)

(v/nav "c07s06")

(v/overview "c07s06")

^{::clerk/visibility {:code :hide :result :hide}}
(def material (v/material "c07s06"))

(v/fragment material 0)

(v/fragment material 1)

(v/fragment material 2)

(v/fragment material 3)

(v/fragment material 4)

(v/fragment material 5)

(v/fragment material 6)

^{::clerk/sync true ::clerk/visibility {:code :hide :result :hide}}
(defonce !p9 (atom (v/initial (get-in m/units ["c07" :models 9]))))

(v/parameters #'!p9 "c07-010" (get-in m/units ["c07" :models 9]))

^{::clerk/visibility {:code :hide :result :hide}}
(def r9 (v/solve (get-in m/units ["c07" :models 9]) @!p9))

(v/graph "c07-010" r9)

(v/calculation "c07-010" "optimizers" "c07" 9 (get-in m/units ["c07" :models 9]) r9)

(v/note "c07s06")

(v/nav "c07s06")
